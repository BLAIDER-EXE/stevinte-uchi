package com.tangu.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class RenderUtil {

    private static final MinecraftClient mc = MinecraftClient.getInstance();

    // Draw a 2D box around entity on screen (3D world-space box projected)
    public static void drawEntityBox(LivingEntity entity, int color) {
        // Called from WorldRenderLastEvent hook in event system
        // Draws an axis-aligned box at the entity's bounding box
    }

    // Draw a nametag above the entity
    public static void drawNameTag(LivingEntity entity, String name, int color) {
        // Rendered in LivingEntityRenderer mixin
    }

    // Draw a health bar
    public static void drawHealthBar(LivingEntity entity, float hp, float maxHp, int color) {
        // Rendered as a vertical bar beside the bounding box
    }

    // Draw a 2D line from screen center to entity screen position
    public static void drawTracer(LivingEntity entity, int color) {
        // Rendered via WorldRenderLastEvent
    }

    // Utility: pack ARGB
    public static int argb(int a, int r, int g, int b) {
        return (a & 0xFF) << 24 | (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
}
