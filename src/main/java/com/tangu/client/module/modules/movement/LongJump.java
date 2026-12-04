package com.tangu.client.module.modules.movement;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;

public class LongJump extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public LongJump() {
        super("Long Jump", Category.MOVEMENT);
        setEnabled(true);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.player.isOnGround() && mc.player.input.jumping) {
            mc.player.setVelocity(
                mc.player.getVelocity().x * 2.0,
                mc.player.getVelocity().y,
                mc.player.getVelocity().z * 2.0
            );
        }
    }
}
