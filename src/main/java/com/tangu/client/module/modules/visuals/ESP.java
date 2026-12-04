package com.tangu.client.module.modules.visuals;

import com.tangu.client.module.Module;
import com.tangu.client.util.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class ESP extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public ESP() {
        super("ESP", Category.VISUALS);
        setEnabled(true);
    }

    @Override
    public void onRender() {
        // delegated to BoxESP, NameESP, HealthESP individually
    }
}
