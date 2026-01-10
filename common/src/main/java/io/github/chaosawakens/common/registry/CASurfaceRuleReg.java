package io.github.chaosawakens.common.registry;

import com.google.common.collect.ImmutableList;
import com.mememan.nexus.platform.NexusServices;
import com.mojang.serialization.Codec;
import io.github.chaosawakens.CAConstants;
import io.github.chaosawakens.api.asm.annotations.RegistrarEntry;
import io.github.chaosawakens.api.platform.CAServices;
import io.github.chaosawakens.common.worldgen.config.CASurfaceRules;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.material.MaterialRuleList;

import java.util.function.Supplier;

@RegistrarEntry
public class CASurfaceRuleReg {
    private static final ObjectArrayList<Supplier<MaterialRuleList>> BLOCKS = new ObjectArrayList<>(); // Collection type can vary based on your use-case, but this is generally how you'd do it for a standard registry. This is totally optional

    public static final Supplier<ResourceKey<Codec<? extends SurfaceRules.ConditionSource>>> EXAMPLE_MATERIAL_RULE = CAServices.REGISTRAR.registerDatapackObject(CAConstants.prefix("dense_dirt_rule"),
            (ctx) -> () -> CASurfaceRules.DenseDirtUnderSurface.codecp().codec(),
            Registries.MATERIAL_CONDITION);

    public static ImmutableList<Supplier<MaterialRuleList>> getBlocks() {
        return ImmutableList.copyOf(BLOCKS);
    }
}
