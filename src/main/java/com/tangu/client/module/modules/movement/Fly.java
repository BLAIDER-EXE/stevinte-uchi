package com.tangu.client.module.modules.movement;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;

public class Fly extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public Fly() {
        super("Fly", Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        if (mc.player != null) {
            mc.player.getAbilities().allowFlying = true;
            mc.player.getAbilities().flying = true;
            mc.player.sendAbilitiesUpdate();
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null && !mc.player.isCreative()) {
            mc.player.getAbilities().allowFlying = false;
            mc.player.getAbilities().flying = false;
            mc.player.sendAbilitiesUpdate();
        }
    }
}
