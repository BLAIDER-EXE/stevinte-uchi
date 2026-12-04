package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;

public class AutoClicker extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();
    private int tickDelay = 0;
    private int cps = 12; // clicks per second

    public AutoClicker() {
        super("Auto Clicker", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        int delay = 20 / cps;
        if (tickDelay++ >= delay) {
            tickDelay = 0;
            if (mc.targetedEntity != null) {
                mc.interactionManager.attackEntity(mc.player, mc.targetedEntity);
                mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
            }
        }
    }
}
