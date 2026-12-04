package com.tangu.client.module.modules.movement;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeInstance;

public class Speed extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();
    private static final double SPEED_MULT = 2.5;

    public Speed() {
        super("Speed", Category.MOVEMENT);
        setEnabled(true);
    }

    @Override
    public void onEnable() {
        applySpeed(SPEED_MULT);
    }

    @Override
    public void onDisable() {
        applySpeed(1.0);
    }

    private void applySpeed(double multiplier) {
        if (mc.player == null) return;
        EntityAttributeInstance attr =
            mc.player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if (attr != null) {
            attr.setBaseValue(0.1 * multiplier);
        }
    }
}
