package com.boostcosmetics.mixin;

import com.boostcosmetics.Config;
import net.minecraft.client.option.InactivityFpsLimiter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.locks.LockSupport;

// Replaces vanilla's 260 FPS ceiling ("Unlimited") with our own cap (10..1000).
@Mixin(InactivityFpsLimiter.class)
public class MinecraftClientMixin {
    private static long boostcosmetics$last = 0L;

    @Inject(method = "update", at = @At("RETURN"), cancellable = true)
    private void boostcosmetics$fps(CallbackInfoReturnable<Integer> cir) {
        int vanilla = cir.getReturnValue();
        // Below 260 means vanilla is limiting on purpose (menus, minimized, AFK): leave it alone.
        if (!Config.uncap || vanilla < 260) return;

        if (Config.fpsCap < 260) {
            cir.setReturnValue(Config.fpsCap);
            return;
        }
        // Caps from 260 to 1000: vanilla does not limit, so wait here until the frame time is reached.
        long target = 1_000_000_000L / Config.fpsCap;
        long end = boostcosmetics$last + target;
        long now = System.nanoTime();
        if (end - now > 300_000L) LockSupport.parkNanos(end - now - 200_000L);
        while (System.nanoTime() < end) Thread.onSpinWait();
        boostcosmetics$last = System.nanoTime();
    }
}
