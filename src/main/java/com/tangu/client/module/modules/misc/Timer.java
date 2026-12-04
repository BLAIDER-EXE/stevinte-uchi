package com.tangu.client.module.modules.misc;

import com.tangu.client.module.Module;

public class Timer extends Module {
    public static float speed = 1.0f;

    public Timer() {
        super("Timer", Category.MISC);
    }

    @Override
    public void onEnable()  { speed = 2.0f; }
    @Override
    public void onDisable() { speed = 1.0f; }
    // Applied in MixinGameRenderer tick timing
}
