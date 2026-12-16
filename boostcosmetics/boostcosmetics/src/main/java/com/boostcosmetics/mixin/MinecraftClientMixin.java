package com.boostcosmetics.mixin;

import com.boostcosmetics.Config;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    // Replaces vanilla's 260 FPS ceiling with our cap (max 1000) while in a world.
    @Inject(method = "getFramerateLimit", at = @At("HEAD"), cancellable = true)
    private void boostcosmetics$fps(CallbackInfoReturnable<Integer> cir) {
        MinecraftClient mc = (MinecraftClient) (Object) this;
        if (Config.uncap && mc.world != null) {
            cir.setReturnValue(Config.fpsCap);
        }
    }
}
