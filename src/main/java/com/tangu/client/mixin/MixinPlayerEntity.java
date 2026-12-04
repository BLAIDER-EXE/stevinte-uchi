package com.tangu.client.mixin;

import com.tangu.client.module.modules.movement.NoSlow;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class MixinPlayerEntity {

    // Cancel slowdown from eating/blocking items
    @Inject(method = "getMovementSpeed", at = @At("RETURN"), cancellable = true)
    private void noSlow(CallbackInfoReturnable<Float> cir) {
        if (NoSlow.active) {
            cir.setReturnValue(cir.getReturnValue() * 5.0f);
        }
    }
}
