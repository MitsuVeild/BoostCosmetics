package com.boostcosmetics;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import org.lwjgl.glfw.GLFW;

public class BoostCosmeticsClient implements ClientModInitializer {
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        Config.load();

        menuKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding("key.boostcosmetics.menu", GLFW.GLFW_KEY_K,
                        KeyBinding.Category.create(Identifier.of("boostcosmetics", "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menuKey.wasPressed()) mc.setScreen(new MenuScreen());
        });

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, ctx) -> {
            if (renderer instanceof PlayerEntityRenderer pr) {
                helper.register(new CosmeticFeature(pr));
            }
        });

        ClientLifecycleEvents.CLIENT_STARTED.register(mc -> { if (Config.boost) applyBoost(); });
    }

    /** Low-lag video settings. Everything can still be changed back in Video Settings. */
    public static void applyBoost() {
        GameOptions o = MinecraftClient.getInstance().options;
        o.getEnableVsync().setValue(false);
        o.getMaxFps().setValue(260);                       // vanilla slider max = unlimited; our mixin takes over
        o.getParticles().setValue(ParticlesMode.DECREASED);
        o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
        o.getBiomeBlendRadius().setValue(0);
        o.getEntityShadows().setValue(false);
        o.getEntityDistanceScaling().setValue(0.75);
        o.getMipmapLevels().setValue(2);
        o.write();
    }
}
