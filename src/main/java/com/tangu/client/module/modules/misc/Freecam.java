package com.tangu.client.module.modules.misc;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;

public class Freecam extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public Freecam() {
        super("Freecam", Category.MISC);
    }

    @Override
    public void onEnable() {
        if (mc.player != null) {
            mc.player.noClip = true;
            mc.player.setVelocity(0, 0, 0);
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null) {
            mc.player.noClip = false;
        }
    }
}
