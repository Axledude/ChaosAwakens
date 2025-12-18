package io.github.chaosawakens.registry;

import io.github.chaosawakens.common.worldgen.config.CASurfaceRules.DenseDirtUnderSurface;
import io.github.chaosawakens.common.registry.CASurfaceRuleRegistry;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.registry.DynamicRegistrySetupCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.SurfaceRules;

public class CASurfaceRuleRegistryImpl {

    public static void registerDenseDirtRule() {
        DynamicRegistrySetupCallback.EVENT.register(registryManager -> {
            // Register using the registry's register method
            Registry.register(
                    registryManager.asDynamicRegistryManager().registry(Registries.MATERIAL_RULE).orElseThrow(),
                    CASurfaceRuleRegistry.DENSE_DIRT_RULE.location(),
                    DenseDirtUnderSurface.KEY_CODEC.codec()
            );
        });
    }
}
