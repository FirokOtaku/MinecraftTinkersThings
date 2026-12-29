package firok.tiths.modifiers;

import com.google.common.collect.ImmutableList;
import firok.tiths.traits.IHitBlockProjectile;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.events.ProjectileEvent;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import java.util.List;
import java.util.Random;

import static firok.tiths.common.Keys.colorTraitHoeing;
import static firok.tiths.common.Keys.nameTraitHoeing;

/**
 * 耕耘
 * <p>
 * 用铁锄头在匠魂工作台里强化弩箭 / 弓箭, 使其命中方块时尝试对该方块使用一次锄头.
 * <p>
 * 这个类同时是 modifier 和 trait:
 * <ul>
 *     <li>modifier 身份: 让 {@link TinkerRegistry#getAllModifiers()} 能通过铁锄头匹配到它, 从而在工具站里被应用;</li>
 *     <li>trait 身份: 应用后写进工具的 traits 列表, 让 {@code Events.onHitBlock} 里的
 *     {@code ToolHelper.getTraits} 能找到它并回调 {@link IHitBlockProjectile#hitBlock}.</li>
 * </ul>
 * 不消耗强化槽: {@link AbstractTrait} 默认只带 {@link ModifierAspect.SingleAspect},
 * 不像 {@code ModifierTrait} 那样额外带 {@link ModifierAspect#freeModifier}.
 */
@SuppressWarnings("JavadocReference")
public class ModHoeing extends AbstractTrait implements IHitBlockProjectile, IModifierDisplay
{
    public ModHoeing()
    {
        super(nameTraitHoeing, colorTraitHoeing);

        addAspects(
                // 只允许用在弹药上 (箭 / 弩箭 / 手里剑等带 PROJECTILE 分类的工具)
                // 颜色由 AbstractTrait.updateNBT 自己写进 modifier tag, 这里不用再加 DataAspect
                ModifierAspect.projectileOnly
        );

        // 强化材料: 铁锄头 (在工作台里会被消耗一个)
        addItem(net.minecraft.init.Items.IRON_HOE);

        // AbstractTrait 的构造方法只把自己注册成 modifier, 不会注册成 trait (只有 ModifierTrait 会)
        TinkerRegistry.addTrait(this);
    }

    public static ItemStack createHoeStack()
    {
        return new ItemStack(net.minecraft.init.Items.IRON_HOE);
    }

    /**
     * @see net.minecraft.init.Items#IRON_HOE
     * @see net.minecraft.item.Item#onItemUse
     * */
    public static EnumActionResult mockHoeUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float offsetX, float offsetY, float offsetZ)
    {
        ItemStack stackHoe = createHoeStack();
        if (!player.canPlayerEdit(pos.offset(facing), facing, stackHoe))
        {
            return EnumActionResult.FAIL;
        }
        else
        {
            int hook = ForgeEventFactory.onHoeUse(stackHoe, player, world, pos);
            if (hook != 0)
            {
                return hook > 0 ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
            }
            else // hook == 0
            {
                IBlockState iblockstate = world.getBlockState(pos);
                Block block = iblockstate.getBlock();
                if (facing != EnumFacing.DOWN && world.isAirBlock(pos.up())) {
                    if (block == Blocks.GRASS || block == Blocks.GRASS_PATH) {
                        mockSetBlock(stackHoe, player, world, pos, Blocks.FARMLAND.getDefaultState());
                        return EnumActionResult.SUCCESS;
                    }

                    if (block == Blocks.DIRT)
                    {
                        switch ((BlockDirt.DirtType) iblockstate.getValue(BlockDirt.VARIANT))
                        {
                            case DIRT:
                                mockSetBlock(stackHoe, player, world, pos, Blocks.FARMLAND.getDefaultState());
                                return EnumActionResult.SUCCESS;
                            case COARSE_DIRT:
                                mockSetBlock(stackHoe, player, world, pos, Blocks.DIRT.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.DIRT));
                                return EnumActionResult.SUCCESS;
                        }
                    }
                }

                return EnumActionResult.PASS;
            }
        }
    }

    /**
     * @see net.minecraft.init.Items#IRON_HOE
     * @see ItemHoe#setBlock
     * */
    public static void mockSetBlock(ItemStack stackHoe, EntityPlayer player, World world, BlockPos pos, IBlockState state)
    {
        world.playSound(player, pos, SoundEvents.ITEM_HOE_TILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
        if (!world.isRemote)
        {
            world.setBlockState(pos, state, 11);
            stackHoe.damageItem(1, player);
        }
    }

    /**
     * 反推投射物命中的是方块的哪一面.
     * 命中事件本身不提供命中面, 所以只能从投射物身上推断:
     * 匠魂在触发命中事件前会把 motion 改成 "投射物指向命中点" 的偏移向量,
     * 而命中点一定落在被命中的那个面上, 因此这个向量的反方向就是该面的外法线方向.
     * motion 不可用时退化为按 "投射物相对方块中心的位置" 取偏离最大的轴.
     */
    private static EnumFacing getFacingHit(Entity projectile, BlockPos pos)
    {
        if (projectile == null)
        {
            return EnumFacing.UP;
        }

        double x = -projectile.motionX, y = -projectile.motionY, z = -projectile.motionZ;
        if (x * x + y * y + z * z < 1e-6) // 几乎静止时改用位置判断
        {
            x = projectile.posX - (pos.getX() + 0.5);
            y = projectile.posY - (pos.getY() + 0.5);
            z = projectile.posZ - (pos.getZ() + 0.5);
            if (x * x + y * y + z * z < 1e-6) // 正好在方块中心, 没法判断, 保守地按顶面处理
            {
                return EnumFacing.UP;
            }
        }

        return EnumFacing.getFacingFromVector((float) x, (float) y, (float) z);
    }

    @Override
    public void hitBlock(ProjectileEvent.OnHitBlock event, BlockPos pos, World world, IBlockState state, Random rand, ItemStack stackAmmo, Entity shootingEntity) throws Exception
    {
        // 只在服务端执行: 方块修改由服务端进行, 声音也会由服务端同步给附近的玩家
        if (world.isRemote) return;

        // 模拟锄头需要玩家上下文 (权限检查 + 锄地事件), 所以只对玩家射出的投射物生效
        if (!(shootingEntity instanceof EntityPlayer)) return;

        final EntityPlayer player = (EntityPlayer) shootingEntity;
        final EnumFacing facing = getFacingHit(event.projectile, pos);

        // 这里用的是临时生成的锄头, 不会消耗投射物本身
        mockHoeUse(player, world, pos, EnumHand.MAIN_HAND, facing, 0.5f, 0.5f, 0.5f);
    }

    @Override
    public boolean canApplyTogether(IToolMod otherModifier)
    {
        return !(otherModifier instanceof ModHoeing); // 不能跟同类型的词条叠加
    }

    @Override
    public int getColor()
    {
        return this.color;
    }

    @Override
    public List<List<ItemStack>> getItems()
    {
        ImmutableList.Builder<List<ItemStack>> builder = ImmutableList.builder();

        for (RecipeMatch rm : items)
        {
            List<ItemStack> in = rm.getInputs();
            if (!in.isEmpty())
            {
                builder.add(in);
            }
        }

        return builder.build();
    }
}
