package io.github.chaosawakens.registry;

import io.github.chaosawakens.common.worldgen.config.CASurfaceRules.DenseDirtUnderSurface;
import io.github.chaosawakens.common.registry.CASurfaceRuleRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CASurfaceRuleRegistryImpl {
    @SubscribeEvent
    public static void registerDenseDirtRule(FMLCommonSetupEvent event) {
        event.register(Registries.MATERIAL_RULE, helper -> {
            helper.register(
                    CASurfaceRuleRegistry.DENSE_DIRT_RULE,
                    DenseDirtUnderSurface.KEY_CODEC.codec()
            );
        });
    }
}
