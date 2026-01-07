package io.github.chaosawakens.common.registry;

import com.google.common.collect.ImmutableList;
import com.mememan.nexus.asm.annotations.RegistrarEntry;
import com.mememan.nexus.platform.NexusServices;
import com.mojang.serialization.Codec;
import io.github.chaosawakens.CAConstants;
import io.github.chaosawakens.common.worldgen.config.CASurfaceRules;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.material.MaterialRuleList;

import java.nio.Buffer;
import java.util.function.Supplier;

@RegistrarEntry
public class CASurfaceRuleReg {
        private static final ObjectArrayList<Supplier<MaterialRuleList>> BLOCKS = new ObjectArrayList<>(); // Collection type can vary based on your use-case, but this is generally how you'd do it for a standard registry. This is totally optional

        public static final Supplier<Codec <? extends SurfaceRules.RuleSource>> EXAMPLE_MATERIAL_RULE = NexusServices.REGISTRAR.registerDatapackObject(CAConstants.prefix("dense_dirt_rule"), () -> CASurfaceRules.DenseDirtUnderSurface.KEY_CODEC, BuiltInRegistries.MATERIAL_RULE)

        public static ImmutableList<Supplier<MaterialRuleList>> getBlocks() {
            return ImmutableList.copyOf(BLOCKS);
        }
}
