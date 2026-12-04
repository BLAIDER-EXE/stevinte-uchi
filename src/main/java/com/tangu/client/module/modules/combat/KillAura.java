package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

import java.util.Comparator;

public class KillAura extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();
    private int tickDelay = 0;

    public KillAura() {
        super("Kill Aura", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        if (tickDelay++ < 2) return;
        tickDelay = 0;

        mc.world.getEntities().stream()
            .filter(e -> e instanceof LivingEntity && e != mc.player)
            .filter(e -> mc.player.distanceTo(e) <= Reach.getReach())
            .min(Comparator.comparingDouble(e -> mc.player.distanceTo(e)))
            .ifPresent(target -> {
                mc.interactionManager.attackEntity(mc.player, target);
                mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
            });
    }
}
