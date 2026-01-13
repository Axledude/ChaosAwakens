package io.github.chaosawakens.common.registry;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import io.github.chaosawakens.CAConstants;
import io.github.chaosawakens.api.asm.annotations.RegistrarEntry;
import io.github.chaosawakens.api.platform.CAServices;
import io.github.chaosawakens.common.worldgen.config.CASurfaceRules;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.material.MaterialRuleList;

import java.util.function.Supplier;

@RegistrarEntry
public class CASurfaceRuleReg {
    private static final ObjectArrayList<Supplier<MaterialRuleList>> BLOCKS = new ObjectArrayList<>(); // Collection type can vary based on your use-case, but this is generally how you'd do it for a standard registry. This is totally optional

    public static final Supplier<Codec<? extends SurfaceRules.ConditionSource>> EXAMPLE_MATERIAL_RULE = registerConditionRule("dense_dirt_rule", CASurfaceRules.DenseDirtUnderSurface.CODEC::codec);

    private static Supplier<Codec<? extends SurfaceRules.ConditionSource>> registerConditionRule(ResourceLocation id, Supplier<Codec<? extends SurfaceRules.ConditionSource>> actualCodecSup) {
        Supplier<Codec<? extends SurfaceRules.ConditionSource>> conditionRuleSup = CAServices.REGISTRAR.registerObject(id, actualCodecSup, BuiltInRegistries.MATERIAL_CONDITION);
        return conditionRuleSup;
    }

    private static Supplier<Codec<? extends SurfaceRules.ConditionSource>> registerConditionRule(String id, Supplier<Codec<? extends SurfaceRules.ConditionSource>> actualCodec) {
        return registerConditionRule(CAConstants.prefix(id), actualCodec);
    }

    public static ImmutableList<Supplier<MaterialRuleList>> getBlocks() {
        return ImmutableList.copyOf(BLOCKS);
    }
}
