package firok.tiths.common.event;

import firok.tiths.TinkersThings;
import firok.tiths.entity.EntityActivatedClayGolem;
import firok.tiths.entity.EntityBloodyClayGolem;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockMaterialMatcher;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.state.pattern.BlockStateMatcher;
import net.minecraft.block.state.pattern.FactoryBlockPattern;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = TinkersThings.MOD_ID)
public final class ActivatedClayGolemSummoningLogic
{
    private ActivatedClayGolemSummoningLogic() {}

    private static class Patterns
    {
        private static BlockPattern build(Block pumpkin)
        {
            return FactoryBlockPattern.start()
                    .aisle("~^~", "###", "~#~")
                    .where('^', BlockWorldState.hasState(pumpkin != null ? BlockStateMatcher.forBlock(pumpkin)
                            : BlockMaterialMatcher.forMaterial(Material.AIR)))
                    .where('#', BlockWorldState.hasState(
                            BlockStateMatcher.forBlock(firok.tiths.common.Blocks.blockActivatedClay)))
                    .where('~', BlockWorldState.hasState(BlockMaterialMatcher.forMaterial(Material.AIR)))
                    .build();
        }

        private static final BlockPattern COMPLETE = build(firok.tiths.common.Blocks.blockActivatedPumpkin);
        private static final BlockPattern BLOODY = build(firok.tiths.common.Blocks.blockBloodyPumpkin);
        private static final BlockPattern BASE = build(null);
    }

    private static boolean isGolemPumpkin(IBlockState state)
    {
        return state != null && (state.getBlock() == firok.tiths.common.Blocks.blockActivatedPumpkin
                || state.getBlock() == firok.tiths.common.Blocks.blockBloodyPumpkin);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onPumpkinPlaced(BlockEvent.NeighborNotifyEvent event)
    {
        World world = event.getWorld();
        BlockPos head = event.getPos();
        // Placement notifications arrive after Forge has accepted the block placement.
        if (world.isRemote || !isGolemPumpkin(event.getState())) return;
        Block pumpkin = event.getState().getBlock();
        if (world.getBlockState(head).getBlock() != pumpkin) return;
        BlockPattern complete = pumpkin == firok.tiths.common.Blocks.blockBloodyPumpkin ? Patterns.BLOODY : Patterns.COMPLETE;
        BlockPattern.PatternHelper pattern = complete.match(world, head);
        if (pattern != null && pattern.translateOffset(1, 0, 0).getPos().equals(head))
            summon(world, pattern, true, pumpkin);
    }

    public static void registerDispenserBehavior()
    {
        registerDispenserBehavior(firok.tiths.common.Blocks.blockActivatedPumpkin);
        registerDispenserBehavior(firok.tiths.common.Blocks.blockBloodyPumpkin);
    }

    private static void registerDispenserBehavior(Block pumpkin)
    {
        Item item = Item.getItemFromBlock(pumpkin);
        IBehaviorDispenseItem previous = BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(item);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(item, (source, stack) -> {
            World world = source.getWorld();
            BlockPos head = source.getBlockPos().offset(source.getBlockState().getValue(BlockDispenser.FACING));
            if (!world.isRemote && world.isAirBlock(head))
            {
                BlockPattern.PatternHelper pattern = Patterns.BASE.match(world, head);
                if (pattern != null && pattern.translateOffset(1, 0, 0).getPos().equals(head)
                        && summon(world, pattern, false, pumpkin))
                {
                    stack.shrink(1);
                    world.playEvent(1000, source.getBlockPos(), 0);
                    return stack;
                }
            }
            return previous.dispense(source, stack);
        });
    }

    private static boolean summon(World world, BlockPattern.PatternHelper pattern, boolean withHead, Block pumpkin)
    {
        BlockPos foot = pattern.translateOffset(1, 2, 0).getPos();
        EntityActivatedClayGolem golem = pumpkin == firok.tiths.common.Blocks.blockBloodyPumpkin
                ? new EntityBloodyClayGolem(world) : new EntityActivatedClayGolem(world);
        golem.setPlayerCreated(true);
        golem.setLocationAndAngles(foot.getX() + 0.5, foot.getY() + 0.05, foot.getZ() + 0.5, 0, 0);
        if (!world.spawnEntity(golem)) return false;

        for (int y = 0; y < pattern.getHeight(); y++)
        {
            for (int x = 0; x < pattern.getWidth(); x++)
            {
                BlockPos pos = pattern.translateOffset(x, y, 0).getPos();
                IBlockState state = world.getBlockState(pos);
                if (state.getBlock() == Blocks.AIR)
                {
                    if (!withHead && x == 1 && y == 0)
                    {
                        world.playEvent(2001, pos, Block.getStateId(pumpkin.getDefaultState()));
                    }
                    continue;
                }
                world.setBlockState(pos, Blocks.AIR.getDefaultState(), 2);
                world.playEvent(2001, pos, Block.getStateId(state));
            }
        }

        for (EntityPlayerMP player : world.getEntitiesWithinAABB(EntityPlayerMP.class, golem.getEntityBoundingBox().grow(5)))
        {
            CriteriaTriggers.SUMMONED_ENTITY.trigger(player, golem);
        }
        for (int y = 0; y < pattern.getHeight(); y++)
        {
            for (int x = 0; x < pattern.getWidth(); x++)
            {
                world.notifyNeighborsRespectDebug(pattern.translateOffset(x, y, 0).getPos(), Blocks.AIR, false);
            }
        }
        return true;
    }
}
