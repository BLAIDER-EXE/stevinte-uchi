package com.tangu.client.module.modules.combat;

import com.tangu.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.SwordItem;
import net.minecraft.item.AxeItem;

public class AutoWeapon extends Module {

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public AutoWeapon() {
        super("Auto Weapon", Category.COMBAT);
        setEnabled(true);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < 9; i++) {
            var stack = inv.getStack(i);
            if (stack.getItem() instanceof SwordItem || stack.getItem() instanceof AxeItem) {
                inv.selectedSlot = i;
                return;
            }
        }
    }
}
