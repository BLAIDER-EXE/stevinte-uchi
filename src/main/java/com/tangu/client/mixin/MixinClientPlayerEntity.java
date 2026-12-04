package com.tangu.client.mixin;

import com.tangu.client.module.Module;
import com.tangu.client.module.ModuleManager;
import com.tangu.client.module.modules.combat.Reach;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyReturnValue;

@Mixin(ClientPlayerEntity.class)
public class MixinClientPlayerEntity {

    @ModifyReturnValue(method = "getBlockInteractionRange", at = @At("RETURN"))
    private double modifyBlockReach(double original) {
        Module reach = ModuleManager.get("Reach");
        if (reach != null && reach.isEnabled()) return Reach.getReach();
        return original;
    }

    @ModifyReturnValue(method = "getEntityInteractionRange", at = @At("RETURN"))
    private double modifyEntityReach(double original) {
        Module reach = ModuleManager.get("Reach");
        if (reach != null && reach.isEnabled()) return Reach.getReach();
        return original;
    }
}
