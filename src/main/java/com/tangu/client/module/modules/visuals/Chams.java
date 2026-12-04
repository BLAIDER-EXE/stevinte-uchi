package com.tangu.client.module.modules.visuals;

import com.tangu.client.module.Module;

public class Chams extends Module {
    public Chams() {
        super("Chams", Category.VISUALS);
        // Renders entities through walls with a flat color
        // Implemented via MixinGameRenderer model rendering
    }
}
