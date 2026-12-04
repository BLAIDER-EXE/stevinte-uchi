package com.tangu.client.module.modules.misc;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public AutoTotem() {
        super("Auto Totem", Category.MISC);
        setEnabled(true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        var offhand = mc.player.getOffHandStack();
        if (offhand.getItem() == Items.TOTEM_OF_UNDYING) return;

        var inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            if (inv.getStack(i).getItem() == Items.TOTEM_OF_UNDYING) {
                // move totem to offhand via click
                if (mc.currentScreen == null) {
                    mc.interactionManager.clickSlot(
                        mc.player.playerScreenHandler.syncId,
                        i, 0, SlotActionType.PICKUP, mc.player
                    );
                    mc.interactionManager.clickSlot(
                        mc.player.playerScreenHandler.syncId,
                        45, 0, SlotActionType.PICKUP, mc.player
                    );
                }
                break;
            }
        }
    }
}
