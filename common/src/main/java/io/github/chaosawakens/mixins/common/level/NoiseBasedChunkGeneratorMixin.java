package io.github.chaosawakens.mixins.common.level;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.chaosawakens.common.registry.CABlocks;
import io.github.chaosawakens.common.registry.CADimensions;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseBasedChunkGenerator.class)
public abstract class NoiseBasedChunkGeneratorMixin {

    private NoiseBasedChunkGeneratorMixin() {
        throw new IllegalAccessError("Attempted to construct standalone Mixin Class!");
    }

    @ModifyArg(method = "createFluidPicker", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/Aquifer$FluidStatus;<init>(ILnet/minecraft/world/level/block/state/BlockState;)V", ordinal = 0))
    private static int chaosawakens$createFluidPicker(int fluidLevel, @Local(argsOnly = true) NoiseGeneratorSettings settings) {
        return settings.defaultBlock().is(CABlocks.DREDGESTONE.get()) ? -86 : fluidLevel;
    }
    @Inject(method = "createFluidPicker", at = @At("RETURN"), cancellable = true)
    private static void chaosawakens$createFluidPicker(NoiseGeneratorSettings settings, CallbackInfoReturnable<Aquifer.FluidPicker> cir, @Local(ordinal = 0) int i, @Local(ordinal = 0) Aquifer.FluidStatus aquifer$fluidstatus, @Local(ordinal = 1) Aquifer.FluidStatus aquifer$fluidstatus1, @Local(ordinal = 2) Aquifer.FluidStatus aquifer$fluidstatus2) {

        Level level = Minecraft.getInstance().level;
        if (level != null && level.dimension() == CADimensions.MINING_PARADISE_LEVEL_KEY.get()) {
            cir.setReturnValue((x, y, z) -> {
                if (y < Math.min(-86, i)) {
                    return settings.defaultBlock().is(CABlocks.DREDGESTONE.get()) ? aquifer$fluidstatus : aquifer$fluidstatus1;
                }
                if (y>-86 && y<52) {
                    return settings.defaultBlock().is(CABlocks.DREDGESTONE.get()) ? aquifer$fluidstatus2 : aquifer$fluidstatus1;
                }
                else {
                    return settings.defaultBlock().is(CABlocks.DREDGESTONE.get()) ? aquifer$fluidstatus1 : aquifer$fluidstatus2;
                }
            });
        }
        else {
            cir.setReturnValue(cir.getReturnValue());
        }
    }
}


