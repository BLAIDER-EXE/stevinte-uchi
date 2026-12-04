package com.tangu.client.mixin;

import com.tangu.client.module.Module;
import com.tangu.client.module.ModuleManager;
import com.tangu.client.module.modules.combat.Reach;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class MixinClientPlayerEntity {

    @Inject(method = "getBlockInteractionRange", at = @At("RETURN"), cancellable = true)
    private void modifyBlockReach(CallbackInfoReturnable<Double> cir) {
        Module reach = ModuleManager.get("Reach");
        if (reach != null && reach.isEnabled()) cir.setReturnValue((double) Reach.getReach());
    }

    @Inject(method = "getEntityInteractionRange", at = @At("RETURN"), cancellable = true)
    private void modifyEntityReach(CallbackInfoReturnable<Double> cir) {
        Module reach = ModuleManager.get("Reach");
        if (reach != null && reach.isEnabled()) cir.setReturnValue((double) Reach.getReach());
    }
}
