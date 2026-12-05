package firok.tiths.intergration.orespawn;

import com.google.gson.JsonObject;
import com.mcmoddev.orespawn.api.FeatureBase;
import com.mcmoddev.orespawn.api.IFeature;
import com.mcmoddev.orespawn.api.os3.ISpawnEntry;
import firok.tiths.util.InnerActions;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;

import java.util.Random;

import static firok.tiths.util.Predicates.canTrigger;

/**
 * 树根生成器
 *
 * @since 0.3.30.0 第四次世界生成模块修改
 */
public class TreeRootFeatureGenerator extends FeatureBase implements IFeature
{
    public TreeRootFeatureGenerator()
    {
        this(new Random());
    }

    public TreeRootFeatureGenerator(Random rand)
    {
        super(rand);
    }

    @Override
    public void generate(World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider, ISpawnEntry spawn, ChunkPos pos)
    {
        final JsonObject params = spawn.getFeature().getFeatureParameters();

        mergeDefaults(params, getDefaultParameters());
        if (!canTrigger(random, params.get("frequency").getAsFloat())) return;
        boolean useDefaultBlock = spawn.getBlocks().count() == 0;

        int depthBase = InnerActions.range(params.get("depthBase").getAsInt(), 0, 5);
        int depthExtra = InnerActions.range(params.get("depthExtra").getAsInt(), 0, 5);
        int centerX = pos.getXStart() + 2 + random.nextInt(12);
        int centerZ = pos.getZStart() + 2 + random.nextInt(12);

        for (int x = centerX - 2; x <= centerX + 2; x++)
        {
            for (int z = centerZ - 2; z <= centerZ + 2; z++)
            {
                BlockPos root = world.getTopSolidOrLiquidBlock(new BlockPos(x, 0, z)).down();
                if (!isVanillaLog(world.getBlockState(root))) continue;

                Biome biome = world.getBiome(root);
                if (biome.getTempCategory() == Biome.TempCategory.OCEAN || !spawn.biomeAllowed(biome)) continue;

                // 树冠高度因树种而异, 深度从树干底部算起。
                do
                {
                    root = root.down();
                }
                while (root.getY() > 1 && isVanillaLog(world.getBlockState(root)));

                Block ground = world.getBlockState(root).getBlock();
                if (ground != Blocks.GRASS && ground != Blocks.DIRT && ground != Blocks.MYCELIUM) continue;

                int depth = depthBase + (depthExtra > 0 ? random.nextInt(depthExtra) : 0);
                for (int i = 0; i < depth && root.getY() > 1; i++, root = root.down())
                {
                    Block host = world.getBlockState(root).getBlock();
                    if (host != Blocks.GRASS && host != Blocks.DIRT && host != Blocks.MYCELIUM && host != Blocks.STONE) break;
                    IBlockState output = useDefaultBlock
                            ? firok.tiths.common.Blocks.oreTreeRoot.getDefaultState()
                            : spawn.getBlocks().getRandomBlock(random);
                    world.setBlockState(root, output, 2);
                }
                return;
            }
        }
    }

    private static boolean isVanillaLog(IBlockState state)
    {
        return state.getBlock() == Blocks.LOG || state.getBlock() == Blocks.LOG2;
    }

    @Override
    public void setRandom(Random rand)
    {
        this.random = rand;
    }

    @Override
    public JsonObject getDefaultParameters()
    {
        final JsonObject defParams = new JsonObject();
        defParams.addProperty("frequency", 0.08);
        defParams.addProperty("depthBase", 3);
        defParams.addProperty("depthExtra", 3);
        return defParams;
    }
}
