package com.boostcosmetics;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    private ButtonWidget fpsLabel, boostBtn, uncapBtn;

    public MenuScreen() { super(Text.literal("Boost Cosmetics")); }

    @Override
    protected void init() {
        int cx = width / 2;
        int y = 30;

        // ---- FPS section ----
        fpsLabel = addDrawableChild(ButtonWidget.builder(fpsText(), b -> {}).dimensions(cx - 100, y, 200, 20).build());
        fpsLabel.active = false;
        y += 24;
        int[] steps = {-100, -10, 10, 100};
        for (int i = 0; i < 4; i++) {
            final int d = steps[i];
            addDrawableChild(ButtonWidget.builder(Text.literal((d > 0 ? "+" : "") + d), b -> {
                Config.fpsCap = Config.clamp(Config.fpsCap + d);
                fpsLabel.setMessage(fpsText());
            }).dimensions(cx - 100 + i * 50, y, 48, 20).build());
        }
        y += 24;
        addDrawableChild(ButtonWidget.builder(Text.literal("MAX (1000 FPS)"), b -> {
            Config.fpsCap = Config.MAX_FPS;
            fpsLabel.setMessage(fpsText());
        }).dimensions(cx - 100, y, 200, 20).build());
        y += 24;
        uncapBtn = addDrawableChild(ButtonWidget.builder(uncapText(), b -> {
            Config.uncap = !Config.uncap;
            b.setMessage(uncapText());
        }).dimensions(cx - 100, y, 200, 20).build());
        y += 24;
        boostBtn = addDrawableChild(ButtonWidget.builder(boostText(), b -> {
            Config.boost = !Config.boost;
            b.setMessage(boostText());
            if (Config.boost) BoostCosmeticsClient.applyBoost();
        }).dimensions(cx - 100, y, 200, 20).build());
        y += 34;

        // ---- Cosmetics grid ----
        addDrawableChild(ButtonWidget.builder(Text.literal("No cosmetic"), b -> { Config.cosmetic = -1; Config.save(); })
                .dimensions(cx - 150, y, 300, 20).build());
        y += 22;
        int cols = 3, w = 98;
        for (int i = 0; i < Cosmetics.ALL.size(); i++) {
            final int idx = i;
            int x = cx - 150 + (i % cols) * (w + 3);
            int yy = y + (i / cols) * 22;
            addDrawableChild(ButtonWidget.builder(Text.literal(Cosmetics.ALL.get(i).name()), b -> { Config.cosmetic = idx; Config.save(); })
                    .dimensions(x, yy, w, 20).build());
        }
    }

    private Text fpsText() { return Text.literal("FPS cap: " + Config.fpsCap + " (max " + Config.MAX_FPS + ")"); }
    private Text uncapText() { return Text.literal("Raise FPS limit: " + (Config.uncap ? "ON" : "OFF")); }
    private Text boostText() { return Text.literal("Low-lag settings: " + (Config.boost ? "ON" : "OFF")); }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        super.render(ctx, mx, my, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, 0xFFFFFF);
    }

    @Override
    public void close() { Config.save(); super.close(); }
}
