package io.github.chaosawakens.common.worldgen.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.chaosawakens.common.registry.CABlocks;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

import static net.minecraft.world.level.levelgen.SurfaceRules.abovePreliminarySurface;
import static net.minecraft.world.level.levelgen.SurfaceRules.hole;

public class CASurfaceRules {

    public static final SurfaceRules.RuleSource ADD_GLOOMSTONE_LAYER =
            SurfaceRules.ifTrue(
                    SurfaceRules.verticalGradient(
                            "gloomstone_layer",
                            VerticalAnchor.absolute(
                                    0),
                            VerticalAnchor.absolute(
                                    8)),
                    SurfaceRules.ifTrue(
                            SurfaceRules.not(
                                    SurfaceRules.hole()),
                            SurfaceRules.ifTrue(
                                    SurfaceRules.yBlockCheck(
                                            VerticalAnchor.aboveBottom(
                                                    1), 1),
                                    CAStateRules.GLOOMSTONE)));

    public static final SurfaceRules.RuleSource ADD_GRASS_BLOCK_TOP =
            SurfaceRules.sequence(
                    // Top layer: grass above water, dirt underwater
                    SurfaceRules.ifTrue(
                            abovePreliminarySurface(),
                            SurfaceRules.sequence(
                                    SurfaceRules.ifTrue(
                                            SurfaceRules.not(SurfaceRules.hole()),
                                            SurfaceRules.ifTrue(
                                                CAConditionSources.AT_ABOVE_WATER_LEVEL,
                                                    SurfaceRules.ifTrue(
                                                            SurfaceRules.stoneDepthCheck(0,false, CaveSurface.FLOOR),
                                                            CAStateRules.DENSE_GRASS_BLOCK
                                                    )
                                            )
                                    ),
                                    SurfaceRules.ifTrue(
                                            SurfaceRules.not(CAConditionSources.AT_ABOVE_WATER_LEVEL),
                                            CAStateRules.DENSE_DIRT
                                    )
                            )
                    )
            );

    public static class CAConditionSources {
        // General
        public static final SurfaceRules.ConditionSource AT_ABOVE_WATER_LEVEL = SurfaceRules.waterBlockCheck(0, 0);
        public static final SurfaceRules.ConditionSource GLOOMSTONE_LEVEL = SurfaceRules.DEEP_UNDER_FLOOR;
    }

    public static class CAStateRules {
        // General
        public static final SurfaceRules.RuleSource BEDROCK = SurfaceRules.state(Blocks.BEDROCK.defaultBlockState());

        // Mining Paradise
        public static final SurfaceRules.RuleSource DENSE_GRASS_BLOCK = SurfaceRules.state(CABlocks.DENSE_GRASS_BLOCK.get().defaultBlockState());
        public static final SurfaceRules.RuleSource DENSE_DIRT = SurfaceRules.state(CABlocks.DENSE_DIRT.get().defaultBlockState());
        public static final SurfaceRules.RuleSource GLOOMSTONE = SurfaceRules.state(CABlocks.GLOOMSTONE.get().defaultBlockState());
    }


    public record DenseDirtUnderSurface(BlockState current, BlockState blockToPlace, int layers) implements SurfaceRules.RuleSource {
        public static final Codec<DenseDirtUnderSurface> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockState.CODEC.fieldOf("current").forGetter(DenseDirtUnderSurface::current),
                BlockState.CODEC.fieldOf("block_to_place").forGetter(DenseDirtUnderSurface::blockToPlace),
                Codec.INT.fieldOf("layers").forGetter(DenseDirtUnderSurface::layers)
        ).apply(instance, DenseDirtUnderSurface::new));
        public static final KeyDispatchDataCodec<DenseDirtUnderSurface> KEY_CODEC = KeyDispatchDataCodec.of(CODEC);


        @Override
        public SurfaceRules.SurfaceRule apply(SurfaceRules.Context context) {
            return (x, y, z) -> {
                int surfaceY = context.chunk.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);

                // Skip air and liquids to avoid caves
                if (current.isAir()) return current;

                int offset = surfaceY - y;

                // Only replace blocks 1 to N under the surface
                if (offset >= 1 && offset <= layers) return blockToPlace;

                return current;
            };
        }

        @Override
        public KeyDispatchDataCodec<? extends SurfaceRules.RuleSource> codec() {
            return KEY_CODEC;
        }
    }
}