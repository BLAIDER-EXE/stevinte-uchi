package com.tangu.client.module.modules.misc;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.screen.slot.SlotActionType;

public class ChestStealer extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();
    private int tickDelay = 0;

    public ChestStealer() {
        super("Chest Stealer", Category.MISC);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (!(mc.currentScreen instanceof GenericContainerScreen screen)) return;

        if (tickDelay++ < 2) return;
        tickDelay = 0;

        var handler = screen.getScreenHandler();
        for (int i = 0; i < handler.slots.size() - 36; i++) {
            var slot = handler.slots.get(i);
            if (!slot.getStack().isEmpty()) {
                mc.interactionManager.clickSlot(
                    handler.syncId, i, 0, SlotActionType.QUICK_MOVE, mc.player
                );
                break;
            }
        }
    }
}
