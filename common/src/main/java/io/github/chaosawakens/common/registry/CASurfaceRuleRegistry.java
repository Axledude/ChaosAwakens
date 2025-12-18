package io.github.chaosawakens.common.registry;

import com.mojang.serialization.Codec;
import io.github.chaosawakens.CAConstants;
import io.github.chaosawakens.api.asm.annotations.RegistrarEntry;
import io.github.chaosawakens.api.platform.CAServices;
import io.github.chaosawakens.common.worldgen.config.CASurfaceRules;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;


import java.util.function.Function;
import java.util.function.Supplier;

public class CASurfaceRuleRegistry {

    public static final ResourceKey<Codec<? extends SurfaceRules.RuleSource>> DENSE_DIRT_RULE =
            ResourceKey.create(
                    Registries.MATERIAL_RULE,
                    CAConstants.prefix("dense_dirt_layer")
            );

    public static void register() {
        CASurfaceRuleRegistryImpl.registerDenseDirtRule();
    }
}
