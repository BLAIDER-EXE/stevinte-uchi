package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.Comparator;
import java.util.Optional;

public class AimAssist extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    // Smoothing factor — lower = snappier, higher = smoother
    private float smooth = 0.07f;
    private float fov    = 90f;

    public AimAssist() {
        super("Aim Assist", Category.COMBAT);
        setEnabled(true); // default ON to match image
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;

        Optional<LivingEntity> target = mc.world.getEntities()
            .stream()
            .filter(e -> e instanceof LivingEntity && e != mc.player)
            .filter(e -> mc.player.distanceTo(e) < 6.0)
            .filter(e -> isInFov((LivingEntity) e))
            .min(Comparator.comparingDouble(e -> mc.player.distanceTo(e)))
            .map(e -> (LivingEntity) e);

        target.ifPresent(this::aimAt);
    }

    private boolean isInFov(LivingEntity entity) {
        if (mc.player == null) return false;
        double dx = entity.getX() - mc.player.getX();
        double dz = entity.getZ() - mc.player.getZ();
        double yawToTarget = Math.toDegrees(Math.atan2(dz, dx)) - 90;
        double playerYaw   = mc.player.getYaw();
        double diff = Math.abs(((yawToTarget - playerYaw) % 360 + 540) % 360 - 180);
        return diff < fov / 2.0;
    }

    private void aimAt(LivingEntity entity) {
        if (mc.player == null) return;
        double dx = entity.getX() - mc.player.getX();
        double dy = (entity.getY() + entity.getHeight() * 0.8f) - (mc.player.getY() + mc.player.getStandingEyeHeight());
        double dz = entity.getZ() - mc.player.getZ();

        double dist  = Math.sqrt(dx * dx + dz * dz);
        float  yaw   = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90);
        float  pitch = (float)(-Math.toDegrees(Math.atan2(dy, dist)));

        float currentYaw   = mc.player.getYaw();
        float currentPitch = mc.player.getPitch();

        float dYaw   = ((yaw - currentYaw) % 360 + 540) % 360 - 180;
        float dPitch = pitch - currentPitch;

        mc.player.setYaw(currentYaw   + dYaw   * smooth);
        mc.player.setPitch(currentPitch + dPitch * smooth);
    }
}
