package com.boostcosmetics;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class CosmeticFeature extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final Identifier WHITE = Identifier.ofVanilla("textures/misc/white.png");

    public CosmeticFeature(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> ctx) {
        super(ctx);
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (state.invisible) return;
        if (Config.cosmetic < 0 || Config.cosmetic >= Cosmetics.ALL.size()) return;
        // Only show on the local player.
        if (state.id != net.minecraft.client.MinecraftClient.getInstance().player.getId()) return;

        Cosmetics.Cosmetic c = Cosmetics.ALL.get(Config.cosmetic);
        matrices.push();
        PlayerEntityModel model = getContextModel();
        (c.onHead() ? model.head : model.body).applyTransform(matrices);

        final int lt = light;
        queue.submitCustom(matrices, RenderLayers.entityCutoutNoCull(WHITE), (entry, vc) -> {
            for (Cosmetics.Box box : c.boxes()) drawBox(entry, vc, box, lt);
        });
        matrices.pop();
    }

    private static void drawBox(MatrixStack.Entry e, VertexConsumer vc, Cosmetics.Box b, int light) {
        float s = 1f / 16f;
        float x0 = b.x() * s, y0 = b.y() * s, z0 = b.z() * s;
        float x1 = x0 + b.w() * s, y1 = y0 + b.h() * s, z1 = z0 + b.d() * s;
        int col = 0xFF000000 | b.rgb();
        // front(-z), back(+z), left(-x), right(+x), top(-y), bottom(+y)
        quad(vc, e, light, col, x0,y0,z0, x1,y0,z0, x1,y1,z0, x0,y1,z0, 0,0,-1);
        quad(vc, e, light, col, x1,y0,z1, x0,y0,z1, x0,y1,z1, x1,y1,z1, 0,0,1);
        quad(vc, e, light, col, x0,y0,z1, x0,y0,z0, x0,y1,z0, x0,y1,z1, -1,0,0);
        quad(vc, e, light, col, x1,y0,z0, x1,y0,z1, x1,y1,z1, x1,y1,z0, 1,0,0);
        quad(vc, e, light, col, x0,y0,z1, x1,y0,z1, x1,y0,z0, x0,y0,z0, 0,-1,0);
        quad(vc, e, light, col, x0,y1,z0, x1,y1,z0, x1,y1,z1, x0,y1,z1, 0,1,0);
    }

    private static void quad(VertexConsumer vc, MatrixStack.Entry e, int light, int col,
                             float ax, float ay, float az, float bx, float by, float bz,
                             float cx, float cy, float cz, float dx, float dy, float dz,
                             float nx, float ny, float nz) {
        v(vc, e, light, col, ax, ay, az, 0, 0, nx, ny, nz);
        v(vc, e, light, col, bx, by, bz, 1, 0, nx, ny, nz);
        v(vc, e, light, col, cx, cy, cz, 1, 1, nx, ny, nz);
        v(vc, e, light, col, dx, dy, dz, 0, 1, nx, ny, nz);
    }

    private static void v(VertexConsumer vc, MatrixStack.Entry e, int light, int col,
                          float x, float y, float z, float u, float w, float nx, float ny, float nz) {
        vc.vertex(e, x, y, z).color(col).texture(u, w)
          .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(e, nx, ny, nz);
    }
}
