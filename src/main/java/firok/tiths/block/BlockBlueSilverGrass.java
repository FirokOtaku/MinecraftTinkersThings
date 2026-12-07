package firok.tiths.block;

import firok.tiths.common.Items;
import firok.tiths.util.InnerActions;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 蓝银草: 可生长的短草植物; 成熟外观同原版高草并固定浅蓝色染色;
 * 徒手掉落种子, 剪刀掉落方块物品; 瞬间破坏;
 * 成熟时有极低概率长成蓝银皇.
 */
public class BlockBlueSilverGrass extends BlockBush implements IGrowable, IShearable
{
    public static final int MAX_AGE = 3;
    /** 成熟时转化为蓝银皇的概率分子 (分母见 EMPEROR_CHANCE_DENOMINATOR). */
    public static final int EMPEROR_CHANCE_NUMERATOR = 5;
    /** 成熟时转化为蓝银皇的概率分母: 万分之五. */
    public static final int EMPEROR_CHANCE_DENOMINATOR = 10000;
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, MAX_AGE);

    private static final AxisAlignedBB[] AABB = new AxisAlignedBB[]{
            new AxisAlignedBB(0.3D, 0.0D, 0.3D, 0.7D, 0.25D, 0.7D),
            new AxisAlignedBB(0.2D, 0.0D, 0.2D, 0.8D, 0.4D, 0.8D),
            new AxisAlignedBB(0.1D, 0.0D, 0.1D, 0.9D, 0.6D, 0.9D),
            new AxisAlignedBB(0.1D, 0.0D, 0.1D, 0.9D, 0.8D, 0.9D),
    };

    public BlockBlueSilverGrass()
    {
        this(true);
    }

    /** 允许无生长阶段的变种复用植物行为, 而不添加 AGE 状态或随机生长. */
    protected BlockBlueSilverGrass(boolean growing)
    {
        super(Material.VINE);
        this.setHardness(0.0F);
        this.setSoundType(SoundType.PLANT);
        this.setTickRandomly(growing);
        if (growing)
        {
            this.setDefaultState(this.blockState.getBaseState().withProperty(AGE, 0));
        }
        this.disableStats();
    }

    public int getMaxAge()
    {
        return MAX_AGE;
    }

    public int getAge(IBlockState state)
    {
        return state.getValue(AGE);
    }

    public IBlockState withAge(int age)
    {
        return this.getDefaultState().withProperty(AGE, age);
    }

    public boolean isMaxAge(IBlockState state)
    {
        return getAge(state) >= MAX_AGE;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos)
    {
        return AABB[Math.min(getAge(state), AABB.length - 1)];
    }

    @Override
    protected boolean canSustainBush(IBlockState state)
    {
        return state.getBlock() == Blocks.GRASS
                || state.getBlock() == Blocks.DIRT
                || state.getBlock() == Blocks.FARMLAND
                || state.getBlock() == Blocks.MYCELIUM
                || state.getBlock() == Blocks.GRASS_PATH;
    }

    @Override
    public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand)
    {
        super.updateTick(worldIn, pos, state, rand);
        if (worldIn.isRemote || !worldIn.isAreaLoaded(pos, 1) || !canBlockStay(worldIn, pos, state))
        {
            return;
        }

        int age = getAge(state);
        if (age >= MAX_AGE)
        {
            return;
        }

        // 耕地上略快, 其它土壤稍慢
        IBlockState soil = worldIn.getBlockState(pos.down());
        float chance = soil.getBlock() == Blocks.FARMLAND ? 0.45F : 0.28F;
        if (worldIn.getLightFromNeighbors(pos.up()) >= 9 && rand.nextFloat() < chance)
        {
            applyGrowth(worldIn, pos, age + 1, rand);
        }
    }

    @Override
    public boolean canGrow(World worldIn, BlockPos pos, IBlockState state, boolean isClient)
    {
        return !isMaxAge(state);
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, IBlockState state)
    {
        return true;
    }

    @Override
    public void grow(World worldIn, Random rand, BlockPos pos, IBlockState state)
    {
        int age = Math.min(MAX_AGE, getAge(state) + 1 + rand.nextInt(2));
        applyGrowth(worldIn, pos, age, rand);
    }

    /**
     * 推进生长阶段; 若达到成熟, 以万分之五概率替换为蓝银皇.
     * 随机刻与骨粉共用此路径.
     */
    private void applyGrowth(World worldIn, BlockPos pos, int newAge, Random rand)
    {
        if (newAge >= MAX_AGE
                && rand.nextInt(EMPEROR_CHANCE_DENOMINATOR) < EMPEROR_CHANCE_NUMERATOR)
        {
            worldIn.setBlockState(pos, firok.tiths.common.Blocks.blockBlueSilverEmperor.getDefaultState(), 2);
        }
        else
        {
            worldIn.setBlockState(pos, withAge(newAge), 2);
        }
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)
    {
        Random rand = world instanceof World ? ((World) world).rand : RANDOM;
        if (isMaxAge(state))
        {
            drops.add(new ItemStack(Items.blueSilverGrassSeed, 1 + rand.nextInt(3)));
        }
        else
        {
            drops.add(new ItemStack(Items.blueSilverGrassSeed));
        }
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune)
    {
        return Items.blueSilverGrassSeed;
    }

    @Override
    public int quantityDropped(Random random)
    {
        return 0;
    }

    @Override
    public boolean isShearable(@Nonnull ItemStack item, IBlockAccess world, BlockPos pos)
    {
        return true;
    }

    @Nonnull
    @Override
    public List<ItemStack> onSheared(@Nonnull ItemStack item, IBlockAccess world, BlockPos pos, int fortune)
    {
        // 剪刀采集掉落一个蓝银草方块物品, 不掉种子
        return Collections.singletonList(new ItemStack(Item.getItemFromBlock(this)));
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer)
    {
        // 物品形态始终放置为成熟植株
        return withAge(MAX_AGE);
    }

    @Override
    public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player)
    {
        return new ItemStack(Item.getItemFromBlock(this));
    }

    @Override
    protected BlockStateContainer createBlockState()
    {
        return new BlockStateContainer(this, AGE);
    }

    @Override
    public IBlockState getStateFromMeta(int meta)
    {
        return withAge(Math.min(MAX_AGE, Math.max(0, meta)));
    }

    @Override
    public int getMetaFromState(IBlockState state)
    {
        return getAge(state);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer getRenderLayer()
    {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean isReplaceable(IBlockAccess worldIn, BlockPos pos)
    {
        return true;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag advanced)
    {
        InnerActions.addInformation(this, tooltip, advanced);
    }
}
