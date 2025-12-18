package io.github.chaosawakens;

import io.github.chaosawakens.registry.CASurfaceRuleRegistryImpl;
import net.fabricmc.api.ModInitializer;

public class ChaosAwakensFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        ChaosAwakens.setup();

        CASurfaceRuleRegistryImpl.registerDenseDirtRule();

        FabricServerHooks.handleServerLifecycleHooks();

        FabricVanillaIntegration.handleMiscellaneousRegistration();
        FabricVanillaIntegration.handleVanillaIntegration();
    }
}
