package firok.tiths.intergration.orespawn;

import com.google.gson.JsonObject;
import com.mcmoddev.orespawn.api.FeatureBase;
import com.mcmoddev.orespawn.api.IFeature;
import com.mcmoddev.orespawn.api.os3.ISpawnEntry;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.common.BiomeDictionary;

import java.util.Random;

import static firok.tiths.util.Predicates.canTrigger;
import static firok.tiths.util.Predicates.isWater;

/**
 * 海床生成器
 *
 * @since 0.3.30.0 第四次世界生成模块修改
 */
public class SeabedFeatureGenerator extends FeatureBase implements IFeature
{
    public SeabedFeatureGenerator()
    {
        this(new Random());
    }

    public SeabedFeatureGenerator(Random rand)
    {
        super(rand);
    }

    @Override
    public void generate(World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider, ISpawnEntry spawn, ChunkPos pos)
    {
        final JsonObject params = spawn.getFeature().getFeatureParameters();

        mergeDefaults(params, getDefaultParameters());
        // Retired sea-grass rules (including old external OS3 configs) must not
        // generate plants. The seabed feature now only replaces the ocean floor.
        if (!params.get("replaceFloor").getAsBoolean()) return;
        if (!canTrigger(random, params.get("frequency").getAsFloat())) return;

        int x = pos.getXStart() + random.nextInt(16);
        int z = pos.getZStart() + random.nextInt(16);
        // 该方法跳过水, 返回海床上方的第一格。
        BlockPos water = world.getTopSolidOrLiquidBlock(new BlockPos(x, 0, z));
        if (water.getY() <= 0 || !isWater(world.getBlockState(water))) return;
        Biome biome = world.getBiome(water);
        if (!BiomeDictionary.hasType(biome, BiomeDictionary.Type.OCEAN) || !spawn.biomeAllowed(biome)) return;

        boolean replaceFloor = params.get("replaceFloor").getAsBoolean();
        IBlockState output = spawn.getBlocks().count() == 0
                ? firok.tiths.common.Blocks.oreTorrentialCrystal.getDefaultState()
                : spawn.getBlocks().getRandomBlock(random);
        if (output.getBlock() == firok.tiths.common.Blocks.blockSeaGrass) return;
        if (replaceFloor)
        {
            BlockPos floor = water.down();
            Block host = world.getBlockState(floor).getBlock();
            if (host == Blocks.SAND || host == Blocks.GRAVEL || host == Blocks.STONE || host == Blocks.CLAY || host == Blocks.DIRT)
            {
                world.setBlockState(floor, output, 2);
            }
        }
        else if (output.getBlock().canPlaceBlockAt(world, water))
        {
            world.setBlockState(water, output, 2);
        }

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
        defParams.addProperty("replaceFloor", false);
        return defParams;
    }
}
