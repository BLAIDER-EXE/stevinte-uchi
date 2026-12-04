package com.tangu.client.module.modules.visuals;

import com.tangu.client.module.Module;
import com.tangu.client.util.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

public class Tracers extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public Tracers() {
        super("Tracers", Category.VISUALS);
        setEnabled(true);
    }

    @Override
    public void onRender() {
        if (mc.world == null || mc.player == null) return;
        for (var entity : mc.world.getEntities()) {
            if (entity == mc.player) continue;
            if (entity instanceof PlayerEntity player) {
                RenderUtil.drawTracer(player, 0xFF00BFFF);
            }
        }
    }
}
