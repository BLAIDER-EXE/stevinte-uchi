package com.tangu.client.mixin;

import com.tangu.client.gui.TanguScreen;
import com.tangu.client.gui.SettingsScreen;
import com.tangu.client.util.KeybindManager;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class MixinKeyboard {

    @Shadow @Final private MinecraftClient client;

    @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
    private void onKey(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        if (action != GLFW.GLFW_PRESS) return;

        // Right Shift = toggle main mod menu
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            if (client.currentScreen == null) {
                client.setScreen(new TanguScreen());
            } else if (client.currentScreen instanceof TanguScreen
                    || client.currentScreen instanceof SettingsScreen) {
                client.setScreen(null);
            }
            ci.cancel();
            return;
        }

        // If KeybindManager is recording a bind, eat this key
        if (KeybindManager.isListening()) {
            KeybindManager.onKeyPress(key);
            ci.cancel();
            return;
        }

        // Otherwise fire module toggles for bound keys
        KeybindManager.tickBinds(window);
    }
}
