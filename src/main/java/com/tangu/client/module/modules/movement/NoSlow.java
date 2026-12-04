package com.tangu.client.module.modules.movement;

import com.tangu.client.module.Module;

public class NoSlow extends Module {
    public static boolean active = false;

    public NoSlow() {
        super("No Slow", Category.MOVEMENT);
        setEnabled(true);
    }

    @Override
    public void onEnable()  { active = true; }
    @Override
    public void onDisable() { active = false; }
    // Applied in MixinPlayerEntity to cancel slowdown from items/webs
}
