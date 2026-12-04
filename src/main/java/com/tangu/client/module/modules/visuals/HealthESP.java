package com.tangu.client.module.modules.visuals;

import com.tangu.client.module.Module;
import com.tangu.client.util.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

public class HealthESP extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public HealthESP() {
        super("Health ESP", Category.VISUALS);
        setEnabled(true);
    }

    @Override
    public void onRender() {
        if (mc.world == null || mc.player == null) return;
        for (var entity : mc.world.getEntities()) {
            if (entity == mc.player) continue;
            if (entity instanceof LivingEntity living) {
                float hp    = living.getHealth();
                float maxHp = living.getMaxHealth();
                int color   = healthColor(hp, maxHp);
                RenderUtil.drawHealthBar(living, hp, maxHp, color);
            }
        }
    }

    private int healthColor(float hp, float max) {
        float ratio = hp / max;
        int r = (int)((1 - ratio) * 255);
        int g = (int)(ratio * 255);
        return 0xFF000000 | (r << 16) | (g << 8);
    }
}
