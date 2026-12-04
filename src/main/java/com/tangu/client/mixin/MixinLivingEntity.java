package com.tangu.client.mixin;

import com.tangu.client.module.modules.combat.HitboxExpander;
import com.tangu.client.module.modules.movement.AntiKnockback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class MixinLivingEntity {

    @Inject(method = "takeKnockback", at = @At("HEAD"), cancellable = true)
    private void antiKnockback(double strength, double x, double z, CallbackInfo ci) {
        LivingEntity self = (LivingEntity)(Object) this;
        if (self == MinecraftClient.getInstance().player && AntiKnockback.active) {
            ci.cancel();
        }
    }

    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void expandHitbox(CallbackInfoReturnable<Box> cir) {
        LivingEntity self = (LivingEntity)(Object) this;
        if (self == MinecraftClient.getInstance().player) return;
        if (HitboxExpander.expansion <= 0) return;
        Box box = cir.getReturnValue();
        float e = HitboxExpander.expansion;
        cir.setReturnValue(box.expand(e, 0, e));
    }
}
