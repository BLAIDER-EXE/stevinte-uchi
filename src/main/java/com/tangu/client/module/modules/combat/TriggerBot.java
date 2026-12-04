package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

public class TriggerBot extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public TriggerBot() {
        super("Trigger Bot", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        if (mc.targetedEntity instanceof LivingEntity target) {
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
        }
    }
}
