package com.tangu.client.gui;

import com.tangu.client.module.Module;
import com.tangu.client.module.ModuleManager;
import com.tangu.client.util.KeybindManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

/**
 * Settings panel: shows every module with its current keybind.
 * Click the key-pill → "PRESS ANY KEY" state → next key recorded.
 * ESC while recording = clear bind.
 * Right-click pill = clear bind immediately.
 */
public class SettingsScreen extends Screen {

    // ── Colors ────────────────────────────────────────────────────────────────
    private static final int BG           = 0xEE0D1117;
    private static final int PANEL        = 0xDD131A22;
    private static final int HEADER_BG    = 0xFF162030;
    private static final int ACCENT       = 0xFF1A6FBF;
    private static final int ACCENT_LIGHT = 0xFF30A8F0;
    private static final int TEXT_W       = 0xFFE8F4FF;
    private static final int TEXT_D       = 0xFF8899AA;
    private static final int PILL_IDLE    = 0xFF1A3050;
    private static final int PILL_BORDER  = 0xFF1E90FF;
    private static final int PILL_ACTIVE  = 0xFFBB3300; // orange-red = recording
    private static final int PILL_ACTIVE_BORDER = 0xFFFF6633;
    private static final int PILL_NONE    = 0xFF222D3A;
    private static final int ROW_HOVER    = 0x22FFFFFF;
    private static final int CAT_LABEL    = 0xFF0F1A26;
    private static final int CAT_STRIPE   = 0xFF1A6FBF;

    // ── Layout ────────────────────────────────────────────────────────────────
    private static final int PANEL_W     = 480;
    private static final int PANEL_H     = 400;
    private static final int ROW_H       = 24;
    private static final int PILL_W      = 80;
    private static final int PILL_H      = 14;
    private static final int SCROLL_SPD  = 10;

    private int scrollOffset = 0;
    private int maxScroll    = 0;

    // Flashing animation for recording state
    private int flashTick = 0;

    // ── All modules flat list (grouped by category) ───────────────────────────
    private final List<Module> allModules = ModuleManager.getAll();

    public SettingsScreen() {
        super(Text.literal("TANGU V2 — Keybinds"));
    }

    // ── Render ────────────────────────────────────────────────────────────────
    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        flashTick++;

        // Dark overlay
        ctx.fill(0, 0, width, height, 0xAA000000);

        int px = (width  - PANEL_W) / 2;
        int py = (height - PANEL_H) / 2;

        // Panel base
        ctx.fill(px, py, px + PANEL_W, py + PANEL_H, PANEL);
        drawBorder(ctx, px, py, PANEL_W, PANEL_H, ACCENT);

        // Header
        ctx.fill(px, py, px + PANEL_W, py + 28, HEADER_BG);
        drawBorder(ctx, px, py, PANEL_W, 28, ACCENT);
        ctx.drawText(textRenderer, "⚙ Keybind Settings", px + 10, py + 9, ACCENT_LIGHT, false);

        // Hint right side of header
        String hint = KeybindManager.isListening()
            ? "Press any key  •  ESC to clear"
            : "Click a key pill to bind  •  Right-click to clear";
        int hx = px + PANEL_W - textRenderer.getWidth(hint) - 8;
        ctx.drawText(textRenderer, hint, hx, py + 9, TEXT_D, false);

        // Column headers
        int headerY = py + 32;
        ctx.drawText(textRenderer, "MODULE",    px + 12,            headerY, TEXT_D, false);
        ctx.drawText(textRenderer, "CATEGORY",  px + 190,           headerY, TEXT_D, false);
        ctx.drawText(textRenderer, "TOGGLE",    px + 300,           headerY, TEXT_D, false);
        ctx.drawText(textRenderer, "KEYBIND",   px + PANEL_W - 96,  headerY, TEXT_D, false);
        ctx.fill(px + 8, headerY + 10, px + PANEL_W - 8, headerY + 11, ACCENT);

        // Scrollable list
        int listY  = py + 46;
        int listH  = PANEL_H - 80;
        int contentH = allModules.size() * ROW_H;
        maxScroll  = Math.max(0, contentH - listH);
        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));

        // Scissor / clip region
        ctx.enableScissor(px + 4, listY, px + PANEL_W - 4, listY + listH);

        int y = listY - scrollOffset;
        Module.Category lastCat = null;

        for (int i = 0; i < allModules.size(); i++) {
            Module m   = allModules.get(i);
            int rowTop = y;
            int rowBot = y + ROW_H;

            // Category group header
            if (m.getCategory() != lastCat) {
                lastCat = m.getCategory();
                if (rowTop >= listY - ROW_H && rowTop < listY + listH) {
                    ctx.fill(px + 4, rowTop, px + PANEL_W - 4, rowTop + 2, CAT_STRIPE);
                }
                y += 2; // small gap above first item of group
            }

            if (rowBot > listY && rowTop < listY + listH) {
                // Row hover
                boolean hovRow = mouseX >= px + 4 && mouseX < px + PANEL_W - 4
                    && mouseY >= rowTop && mouseY < rowBot;
                if (hovRow) ctx.fill(px + 4, rowTop, px + PANEL_W - 4, rowBot, ROW_HOVER);

                // Module name
                ctx.drawText(textRenderer, m.getName(), px + 12, rowTop + 7, TEXT_W, false);

                // Category
                ctx.drawText(textRenderer,
                    m.getCategory().name().charAt(0) + m.getCategory().name().substring(1).toLowerCase(),
                    px + 190, rowTop + 7, TEXT_D, false);

                // Enabled indicator dot
                int dotColor = m.isEnabled() ? 0xFF30FF80 : 0xFF556677;
                ctx.fill(px + 310, rowTop + 9, px + 320, rowTop + 15, dotColor);
                ctx.drawText(textRenderer, m.isEnabled() ? "ON" : "OFF",
                    px + 324, rowTop + 7, m.isEnabled() ? 0xFF30FF80 : TEXT_D, false);

                // Keybind pill
                drawKeybindPill(ctx, px + PANEL_W - 96, rowTop + 5, m, mouseX, mouseY);
            }

            y += ROW_H;
        }

        ctx.disableScissor();

        // Scroll bar track
        if (maxScroll > 0) {
            int trackX = px + PANEL_W - 6;
            int trackY = listY;
            int trackH = listH;
            ctx.fill(trackX, trackY, trackX + 4, trackY + trackH, 0xFF1A2535);

            float ratio    = (float) listH / (contentH);
            int   thumbH   = Math.max(20, (int)(trackH * ratio));
            float thumbPct = (float) scrollOffset / maxScroll;
            int   thumbY   = trackY + (int)((trackH - thumbH) * thumbPct);
            ctx.fill(trackX, thumbY, trackX + 4, thumbY + thumbH, ACCENT_LIGHT);
        }

        // Footer
        int fy = py + PANEL_H - 24;
        ctx.fill(px, fy, px + PANEL_W, py + PANEL_H, HEADER_BG);
        drawBorder(ctx, px, fy, PANEL_W, 24, ACCENT);
        ctx.drawText(textRenderer, "Binds saved automatically to config/tangu_keybinds.json",
            px + 8, fy + 7, TEXT_D, false);

        // Global recording overlay banner
        if (KeybindManager.isListening()) {
            boolean flash = (flashTick / 15) % 2 == 0;
            if (flash) {
                String msg = "● PRESS ANY KEY FOR: " + KeybindManager.getListeningFor();
                int bw = textRenderer.getWidth(msg) + 20;
                int bx = (width - bw) / 2;
                int by = py - 32;
                ctx.fill(bx, by, bx + bw, by + 20, 0xEEBB2200);
                drawBorder(ctx, bx, by, bw, 20, PILL_ACTIVE_BORDER);
                ctx.drawText(textRenderer, msg, bx + 10, by + 6, 0xFFFFFFFF, false);
            }
        }

        super.render(ctx, mouseX, mouseY, delta);
    }

    // ── Keybind pill ──────────────────────────────────────────────────────────
    private void drawKeybindPill(DrawContext ctx, int x, int y, Module m, int mx, int my) {
        boolean recording = KeybindManager.isListening()
            && KeybindManager.getListeningFor().equals(m.getName());
        boolean hov = mx >= x && mx < x + PILL_W && my >= y && my < y + PILL_H;

        int bg     = recording
            ? (((flashTick / 8) % 2 == 0) ? PILL_ACTIVE : 0xFFDD4400)
            : (m.getKey() == -1 ? PILL_NONE : PILL_IDLE);
        int border = recording ? PILL_ACTIVE_BORDER : (hov ? 0xFF55AAFF : PILL_BORDER);
        int textC  = recording ? 0xFFFFFFFF : (m.getKey() == -1 ? TEXT_D : ACCENT_LIGHT);

        ctx.fill(x, y, x + PILL_W, y + PILL_H, bg);
        drawBorder(ctx, x, y, PILL_W, PILL_H, border);

        String label = recording ? "● LISTENING…"
            : (m.getKey() == -1 ? "[ NONE ]" : "[ " + KeybindManager.keyName(m.getKey()) + " ]");

        int lx = x + PILL_W / 2 - textRenderer.getWidth(label) / 2;
        ctx.drawText(textRenderer, label, lx, y + 3, textC, false);
    }

    // ── Mouse click ───────────────────────────────────────────────────────────
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int px   = (width  - PANEL_W) / 2;
        int py   = (height - PANEL_H) / 2;
        int listY = py + 46;

        // If currently listening, any click cancels
        if (KeybindManager.isListening()) {
            KeybindManager.stopListening();
            return true;
        }

        int y = listY - scrollOffset;
        for (Module m : allModules) {
            if (m.getCategory() != null) y += 2; // group header gap compensation
            int pillX = px + PANEL_W - 96;
            int pillY = y + 5;

            if (mouseY >= y && mouseY < y + ROW_H) {
                if (mouseX >= pillX && mouseX < pillX + PILL_W && mouseY >= pillY && mouseY < pillY + PILL_H) {
                    if (button == 0) {
                        // Left click = start recording
                        KeybindManager.startListening(m.getName());
                    } else if (button == 1) {
                        // Right click = clear
                        KeybindManager.clearKey(m.getName());
                    }
                    return true;
                }
            }
            y += ROW_H;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    // ── Key press — when recording ────────────────────────────────────────────
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (KeybindManager.isListening()) {
            // consume and record
            KeybindManager.onKeyPress(keyCode);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    // ── Scroll ────────────────────────────────────────────────────────────────
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scrollOffset -= (int)(verticalAmount * SCROLL_SPD);
        scrollOffset  = Math.max(0, Math.min(scrollOffset, maxScroll));
        return true;
    }

    @Override
    public boolean shouldPause()       { return false; }

    @Override
    public boolean shouldCloseOnEsc() {
        if (KeybindManager.isListening()) {
            KeybindManager.stopListening();
            return false; // don't close, just cancel recording
        }
        return true;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private void drawBorder(DrawContext ctx, int x, int y, int w, int h, int color) {
        ctx.fill(x,         y,         x + w, y + 1,     color);
        ctx.fill(x,         y + h - 1, x + w, y + h,     color);
        ctx.fill(x,         y,         x + 1, y + h,     color);
        ctx.fill(x + w - 1, y,         x + w, y + h,     color);
    }
}
