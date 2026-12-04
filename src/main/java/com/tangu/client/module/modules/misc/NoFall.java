package com.tangu.client.module.modules.misc;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public class NoFall extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public NoFall() {
        super("No Fall", Category.MISC);
        setEnabled(true);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.player.fallDistance > 2.0f && !mc.player.isOnGround()) {
            mc.getNetworkHandler().sendPacket(
                new PlayerMoveC2SPacket.OnGroundOnly(true, mc.player.horizontalCollision)
            );
        }
    }
}
