package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;

public class HitboxExpander extends Module {

    public static float expansion = 0.2f;

    public HitboxExpander() {
        super("Hitbox Expander", Category.COMBAT);
        setEnabled(true);
    }
    // Actual hitbox expansion is done via MixinLivingEntity
}
