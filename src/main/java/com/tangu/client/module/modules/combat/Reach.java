package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;

public class Reach extends Module {

    public static float reachDistance = 6.0f; // matches image slider value

    public Reach() {
        super("Reach", Category.COMBAT);
        setEnabled(true);
    }

    public static float getReach() {
        return reachDistance;
    }

    public static void setReach(float r) {
        reachDistance = Math.max(3.0f, Math.min(10.0f, r));
    }
}
