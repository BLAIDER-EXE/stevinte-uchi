package com.tangu.client.module.modules.movement;

import com.tangu.client.module.Module;

public class AntiKnockback extends Module {
    public static boolean active = false;

    public AntiKnockback() {
        super("Anti Knockback", Category.MOVEMENT);
        setEnabled(true);
    }

    @Override
    public void onEnable()  { active = true; }
    @Override
    public void onDisable() { active = false; }
    // Applied via MixinLivingEntity.takeKnockback cancel
}
