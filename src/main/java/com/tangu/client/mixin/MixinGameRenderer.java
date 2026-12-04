package com.tangu.client.mixin;

import com.tangu.client.TanguClient;
import com.tangu.client.module.ModuleManager;
import com.tangu.client.module.modules.misc.Timer;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {

    // Tick all modules every render tick
    @Inject(method = "render", at = @At("HEAD"))
    private void onRender(float tickDelta, long startTime, boolean tick, CallbackInfo ci) {
        ModuleManager.tickAll();
        ModuleManager.renderAll();
    }

    // Timer speed injection
    @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true, index = 1)
    private float modifyTickDelta(float tickDelta) {
        return tickDelta * Timer.speed;
    }
}
