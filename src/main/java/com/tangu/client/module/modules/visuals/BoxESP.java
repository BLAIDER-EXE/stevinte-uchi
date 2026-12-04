package com.tangu.client.module.modules.visuals;

import com.tangu.client.module.Module;
import com.tangu.client.util.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.Box;

public class BoxESP extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public BoxESP() {
        super("Box ESP", Category.VISUALS);
        setEnabled(true);
    }

    @Override
    public void onRender() {
        if (mc.world == null || mc.player == null) return;

        for (var entity : mc.world.getEntities()) {
            if (entity == mc.player) continue;
            if (!(entity instanceof LivingEntity living)) continue;

            int color;
            if (entity instanceof PlayerEntity) {
                color = 0xFF00BFFF; // blue for players
            } else if (entity instanceof MobEntity) {
                color = 0xFF00FF00; // green for mobs
            } else continue;

            RenderUtil.drawEntityBox(living, color);
        }
    }
}
