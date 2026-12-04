package com.tangu.client;

import com.tangu.client.module.ModuleManager;
import com.tangu.client.util.KeybindManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class TanguClient implements ClientModInitializer {

    public static final String MOD_ID = "tangu";
    public static TanguClient INSTANCE;

    @Override
    public void onInitializeClient() {
        INSTANCE = this;
        ModuleManager.init();
        KeybindManager.init();
        System.out.println("[TANGU V2] Loaded.");
    }
}
