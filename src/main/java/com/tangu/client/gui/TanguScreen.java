package com.tangu.client.gui;

import com.tangu.client.module.Module;
import com.tangu.client.module.ModuleManager;
import com.tangu.client.module.modules.combat.Reach;
import com.tangu.client.gui.SettingsScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class TanguScreen extends Screen {

    // Layout constants matching the image exactly
    private static final int BG_COLOR         = 0xEE0D1117; // near-black dark bg
    private static final int PANEL_COLOR       = 0xDD131A22;
    private static final int HEADER_COLOR      = 0xFF162030;
    private static final int ACCENT_BLUE       = 0xFF1A6FBF;
    private static final int ACCENT_BRIGHT     = 0xFF30A8F0;
    private static final int TEXT_WHITE        = 0xFFE8F4FF;
    private static final int TEXT_DIM          = 0xFF8899AA;
    private static final int TOGGLE_ON_L       = 0xFF1A7AD4;
    private static final int TOGGLE_ON_R       = 0xFF30BFFF;
    private static final int TOGGLE_OFF        = 0xFF2A3340;
    private static final int SLIDER_TRACK      = 0xFF1A3050;
    private static final int SLIDER_FILL       = 0xFF1A7AD4;

    // Panel geometry
    private static final int SIDEBAR_W  = 160;
    private static final int PANEL_X    = SIDEBAR_W + 10;
    private static final int PANEL_Y    = 40;
    private static final int PANEL_W    = 220;
    private static final int PANEL_H    = 240;
    private static final int GAP        = 10;

    // Current selected tab
    private Module.Category selectedCategory = Module.Category.COMBAT;

    // Hover / click tracking
    private int hoverRow  = -1;
    private int hoverCat  = -1;
    private float sliderDrag = -1; // -1 = not dragging

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public TanguScreen() {
        super(Text.literal("TANGU V2"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Full-screen dark overlay
        ctx.fill(0, 0, width, height, 0xAA000000);

        int screenW = width;
        int screenH = height;
        int startX  = (screenW - (SIDEBAR_W + GAP + PANEL_W * 2 + GAP)) / 2;
        int startY  = (screenH - 400) / 2;

        drawSidebar(ctx, startX, startY, mouseX, mouseY);
        drawPanels(ctx, startX + SIDEBAR_W + GAP, startY, mouseX, mouseY);
        drawHeader(ctx, startX, startY - 44, mouseX, mouseY);
        drawFooter(ctx, startX, startY + 300);

        super.render(ctx, mouseX, mouseY, delta);
    }

    // ── Header bar (TANGU V2 logo + tagline) ──────────────────────────────────
    private void drawHeader(DrawContext ctx, int x, int y, int mx, int my) {
        int w = SIDEBAR_W + GAP + PANEL_W * 2 + GAP;
        // header bg
        ctx.fill(x, y, x + w, y + 40, HEADER_COLOR);
        drawBorder(ctx, x, y, w, 40, ACCENT_BLUE);

        // Blue diamond accent left
        ctx.fill(x + 8, y + 12, x + 16, y + 20, ACCENT_BRIGHT);
        ctx.fill(x + 10, y + 10, x + 14, y + 12, ACCENT_BRIGHT);
        ctx.fill(x + 10, y + 20, x + 14, y + 22, ACCENT_BRIGHT);

        // Title
        ctx.drawText(textRenderer, "TANGU V2", x + 24, y + 8, ACCENT_BRIGHT, false);
        ctx.drawText(textRenderer, "Minecraft Mod Menu", x + 24, y + 20, TEXT_DIM, false);

        // Tagline center
        int tagX = x + w / 2 - textRenderer.getWidth("Play Better. Aim Smarter.") / 2;
        ctx.drawText(textRenderer, "Play Better. Aim Smarter.", tagX, y + 14, TEXT_WHITE, false);

        // Developer right
        String dev = "Developed by BLAIDER";
        ctx.drawText(textRenderer, "Developed by ", x + w - 130, y + 14, TEXT_DIM, false);
        ctx.drawText(textRenderer, "BLAIDER", x + w - 54, y + 14, ACCENT_BRIGHT, false);
    }

    // ── Sidebar category tabs ─────────────────────────────────────────────────
    private static final String[] CAT_NAMES = {
        "Combat", "Visuals", "Movement", "Player", "Misc", "Client", "Settings"
    };
    private static final Module.Category[] CATS = {
        Module.Category.COMBAT, Module.Category.VISUALS, Module.Category.MOVEMENT,
        Module.Category.PLAYER, Module.Category.MISC, Module.Category.CLIENT, Module.Category.SETTINGS
    };

    private void drawSidebar(DrawContext ctx, int x, int y, int mx, int my) {
        ctx.fill(x, y, x + SIDEBAR_W, y + 320, PANEL_COLOR);
        drawBorder(ctx, x, y, SIDEBAR_W, 320, 0xFF1A2535);

        for (int i = 0; i < CAT_NAMES.length; i++) {
            int ty = y + 2 + i * 44;
            boolean sel = CATS[i] == selectedCategory;
            boolean hov = mx >= x && mx < x + SIDEBAR_W && my >= ty && my < ty + 42;

            int bg = sel ? 0xFF1A3050 : (hov ? 0xFF1C2535 : 0x00000000);
            if (bg != 0) ctx.fill(x + 2, ty + 2, x + SIDEBAR_W - 2, ty + 40, bg);

            if (sel) {
                // left accent bar
                ctx.fill(x + 2, ty + 4, x + 5, ty + 38, ACCENT_BRIGHT);
            }

            // Icon glyph (simple shapes, no texture needed)
            drawCategoryIcon(ctx, x + 14, ty + 14, i, sel ? ACCENT_BRIGHT : TEXT_DIM);
            ctx.drawText(textRenderer, CAT_NAMES[i], x + 36, ty + 15, sel ? TEXT_WHITE : TEXT_DIM, false);
        }

        // Version tag at bottom
        ctx.fill(x, y + 290, x + SIDEBAR_W, y + 320, 0xFF0D1117);
        int vx = x + SIDEBAR_W / 2 - textRenderer.getWidth("TANGU V2") / 2;
        ctx.drawText(textRenderer, "TANGU V2", vx, y + 296, ACCENT_BRIGHT, false);
        ctx.drawText(textRenderer, "v2.0.0", x + SIDEBAR_W / 2 - textRenderer.getWidth("v2.0.0") / 2, y + 308, TEXT_DIM, false);
    }

    // Simple pixel icons per category
    private void drawCategoryIcon(DrawContext ctx, int x, int y, int cat, int color) {
        switch (cat) {
            case 0 -> { // combat - gear/crosshair
                ctx.fill(x + 3, y, x + 9, y + 2, color);
                ctx.fill(x + 3, y + 10, x + 9, y + 12, color);
                ctx.fill(x, y + 3, x + 2, y + 9, color);
                ctx.fill(x + 10, y + 3, x + 12, y + 9, color);
                ctx.fill(x + 4, y + 4, x + 8, y + 8, color);
            }
            case 1 -> { // visuals - eye
                ctx.fill(x + 2, y + 4, x + 10, y + 8, color);
                ctx.fill(x + 4, y + 2, x + 8, y + 10, color);
                ctx.fill(x + 5, y + 4, x + 7, y + 8, 0xFF0D1117);
            }
            case 2 -> { // movement - wrench
                ctx.fill(x + 2, y + 8, x + 10, y + 10, color);
                ctx.fill(x + 2, y + 2, x + 4, y + 8, color);
                ctx.fill(x + 8, y + 2, x + 10, y + 8, color);
            }
            case 3 -> { // player - person
                ctx.fill(x + 4, y, x + 8, y + 4, color);
                ctx.fill(x + 2, y + 4, x + 10, y + 12, color);
            }
            case 4 -> { // misc - gear
                ctx.fill(x + 4, y + 4, x + 8, y + 8, color);
                ctx.fill(x + 5, y + 1, x + 7, y + 11, color);
                ctx.fill(x + 1, y + 5, x + 11, y + 7, color);
            }
            case 5 -> { // client - circle
                ctx.fill(x + 2, y + 4, x + 10, y + 8, color);
                ctx.fill(x + 4, y + 2, x + 8, y + 10, color);
            }
            case 6 -> { // settings - sliders
                ctx.fill(x, y + 2, x + 12, y + 4, color);
                ctx.fill(x, y + 6, x + 12, y + 8, color);
                ctx.fill(x, y + 10, x + 12, y + 12, color);
                ctx.fill(x + 8, y, x + 10, y + 6, color);
                ctx.fill(x + 2, y + 4, x + 4, y + 10, color);
                ctx.fill(x + 6, y + 8, x + 8, y + 14, color);
            }
        }
    }

    // ── Module panels (2 columns) ─────────────────────────────────────────────
    private void drawPanels(DrawContext ctx, int x, int y, int mx, int my) {
        List<Module> modules = ModuleManager.getByCategory(selectedCategory);

        // Left panel
        int lx = x;
        int rx = x + PANEL_W + GAP;
        int panelY = y;

        // Panel titles from image
        String leftTitle  = getCategoryPanelTitle(selectedCategory, false);
        String rightTitle = getCategoryPanelTitle(selectedCategory, true);

        drawModulePanel(ctx, lx, panelY, leftTitle,  getLeftModules(modules), mx, my, true);
        drawModulePanel(ctx, rx, panelY, rightTitle, getRightModules(modules), mx, my, false);
    }

    private String getCategoryPanelTitle(Module.Category cat, boolean right) {
        return switch (cat) {
            case COMBAT   -> right ? "⊙ Visuals"   : "⚔ Combat";
            case VISUALS  -> right ? "⚔ Combat"    : "⊙ Visuals";
            case MOVEMENT -> right ? "✦ Misc"       : "⚡ Movement";
            default       -> right ? "Settings"     : cat.name();
        };
    }

    private List<Module> getLeftModules(List<Module> all) {
        // For combat tab: show combat modules on left panel
        if (selectedCategory == Module.Category.COMBAT) {
            return ModuleManager.getByCategory(Module.Category.COMBAT);
        }
        if (selectedCategory == Module.Category.VISUALS) {
            return ModuleManager.getByCategory(Module.Category.VISUALS);
        }
        return all.subList(0, Math.min(all.size(), all.size() / 2 + 1));
    }

    private List<Module> getRightModules(List<Module> all) {
        if (selectedCategory == Module.Category.COMBAT) {
            return ModuleManager.getByCategory(Module.Category.VISUALS);
        }
        if (selectedCategory == Module.Category.VISUALS) {
            return ModuleManager.getByCategory(Module.Category.COMBAT);
        }
        return ModuleManager.getByCategory(Module.Category.MISC);
    }

    private void drawModulePanel(DrawContext ctx, int x, int y, String title,
                                  List<Module> modules, int mx, int my, boolean isLeft) {
        // Panel background
        ctx.fill(x, y, x + PANEL_W, y + PANEL_H, PANEL_COLOR);
        drawBorder(ctx, x, y, PANEL_W, PANEL_H, 0xFF1E2D40);

        // Title bar
        ctx.fill(x, y, x + PANEL_W, y + 24, HEADER_COLOR);
        drawBorder(ctx, x, y, PANEL_W, 24, ACCENT_BLUE);
        ctx.drawText(textRenderer, title, x + 10, y + 7, ACCENT_BRIGHT, false);

        // Modules list
        int rowY = y + 28;
        for (Module m : modules) {
            boolean hov = mx >= x && mx < x + PANEL_W && my >= rowY && my < rowY + 24;
            if (hov) ctx.fill(x + 2, rowY, x + PANEL_W - 2, rowY + 24, 0x22FFFFFF);

            // Module name
            ctx.drawText(textRenderer, m.getName(), x + 10, rowY + 7, TEXT_WHITE, false);

            // Reach slider special case
            if (m.getName().equals("Reach") && isLeft) {
                drawSlider(ctx, x + 100, rowY + 6, 90, Reach.reachDistance, 3f, 10f, mx, my);
                // Value text
                ctx.drawText(textRenderer, String.format("%.1f", Reach.reachDistance),
                    x + PANEL_W - 30, rowY + 7, TEXT_DIM, false);
            } else {
                // Toggle
                drawToggle(ctx, x + PANEL_W - 42, rowY + 6, m.isEnabled());
            }

            rowY += 26;
            if (rowY > y + PANEL_H - 10) break;
        }
    }

    // ── Toggle widget ─────────────────────────────────────────────────────────
    private void drawToggle(DrawContext ctx, int x, int y, boolean on) {
        int w = 32, h = 14;
        // Track
        if (on) {
            fillGradientH(ctx, x, y, w, h, TOGGLE_ON_L, TOGGLE_ON_R);
        } else {
            ctx.fill(x, y, x + w, y + h, TOGGLE_OFF);
        }
        // Track border
        drawBorder(ctx, x, y, w, h, on ? 0xFF1E90FF : 0xFF3A4A5A);
        // Knob
        int knobX = on ? x + w - 13 : x + 2;
        ctx.fill(knobX, y + 2, knobX + 10, y + h - 2, TEXT_WHITE);
    }

    // ── Slider widget ─────────────────────────────────────────────────────────
    private void drawSlider(DrawContext ctx, int x, int y, int w,
                             float value, float min, float max, int mx, int my) {
        int h = 6;
        // Track
        ctx.fill(x, y + 2, x + w, y + h + 2, SLIDER_TRACK);
        // Fill
        float pct  = (value - min) / (max - min);
        int fillW  = (int)(pct * w);
        ctx.fill(x, y + 2, x + fillW, y + h + 2, SLIDER_FILL);
        // Handle
        int hx = x + fillW - 3;
        ctx.fill(hx, y, hx + 6, y + h + 4, TEXT_WHITE);
        drawBorder(ctx, hx, y, 6, h + 4, ACCENT_BRIGHT);
    }

    // ── Footer ────────────────────────────────────────────────────────────────
    private void drawFooter(DrawContext ctx, int x, int y) {
        int w = SIDEBAR_W + GAP + PANEL_W * 2 + GAP;
        ctx.fill(x, y, x + w, y + 24, HEADER_COLOR);
        ctx.drawText(textRenderer, "[TANGU V2]", x + 8, y + 7, ACCENT_BRIGHT, false);
        ctx.drawText(textRenderer, " Mode Menu Opened!", x + 76, y + 7, TEXT_WHITE, false);

        // Right shortcut hint
        String hint = "Press Right Shift to Toggle Menu";
        ctx.fill(x + w - 180, y - 4, x + w, y + 24, 0xCC0D1117);
        drawBorder(ctx, x + w - 180, y - 4, 180, 28, ACCENT_BLUE);
        ctx.drawText(textRenderer, hint, x + w - 170, y + 7, TEXT_DIM, false);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private void drawBorder(DrawContext ctx, int x, int y, int w, int h, int color) {
        ctx.fill(x,         y,         x + w, y + 1,     color); // top
        ctx.fill(x,         y + h - 1, x + w, y + h,     color); // bottom
        ctx.fill(x,         y,         x + 1, y + h,     color); // left
        ctx.fill(x + w - 1, y,         x + w, y + h,     color); // right
    }

    private void fillGradientH(DrawContext ctx, int x, int y, int w, int h, int colorL, int colorR) {
        // Simple two-tone horizontal gradient via strip subdivision
        int steps = w;
        for (int i = 0; i < steps; i++) {
            float t = (float) i / steps;
            int r = lerp(colorL >> 16 & 0xFF, colorR >> 16 & 0xFF, t);
            int g = lerp(colorL >> 8  & 0xFF, colorR >> 8  & 0xFF, t);
            int b = lerp(colorL       & 0xFF, colorR       & 0xFF, t);
            int c = 0xFF000000 | (r << 16) | (g << 8) | b;
            ctx.fill(x + i, y, x + i + 1, y + h, c);
        }
    }

    private int lerp(int a, int b, float t) {
        return (int)(a + (b - a) * t);
    }

    // ── Mouse click handling ──────────────────────────────────────────────────
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int mx = (int) mouseX;
        int my = (int) mouseY;

        int startX = (width  - (SIDEBAR_W + GAP + PANEL_W * 2 + GAP)) / 2;
        int startY = (height - 400) / 2;

        // Category click
        for (int i = 0; i < CATS.length; i++) {
            int ty = startY + 2 + i * 44;
            if (mx >= startX && mx < startX + SIDEBAR_W && my >= ty && my < ty + 42) {
                if (CATS[i] == Module.Category.SETTINGS) {
                    client.setScreen(new SettingsScreen());
                } else {
                    selectedCategory = CATS[i];
                }
                return true;
            }
        }

        // Module toggle clicks
        int panelX = startX + SIDEBAR_W + GAP;
        clickModulePanel(mx, my, panelX, startY,
            getLeftModules(ModuleManager.getByCategory(selectedCategory)), true);
        clickModulePanel(mx, my, panelX + PANEL_W + GAP, startY,
            getRightModules(ModuleManager.getByCategory(selectedCategory)), false);

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void clickModulePanel(int mx, int my, int x, int y, List<Module> modules, boolean isLeft) {
        int rowY = y + 28;
        for (Module m : modules) {
            // Toggle click zone (right side)
            int toggleX = x + PANEL_W - 42;
            if (!m.getName().equals("Reach") && mx >= toggleX && mx < toggleX + 32
                && my >= rowY + 6 && my < rowY + 20) {
                m.toggle();
                return;
            }
            rowY += 26;
            if (rowY > y + PANEL_H - 10) break;
        }
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        // Reach slider drag
        int startX = (width  - (SIDEBAR_W + GAP + PANEL_W * 2 + GAP)) / 2;
        int startY = (height - 400) / 2;
        int panelX = startX + SIDEBAR_W + GAP;

        List<Module> leftMods = getLeftModules(ModuleManager.getByCategory(selectedCategory));
        int rowY = startY + 28;
        for (Module m : leftMods) {
            if (m.getName().equals("Reach")) {
                int sx = panelX + 100;
                int sw = 90;
                if ((int) mouseX >= sx && (int) mouseX <= sx + sw) {
                    float pct = (float)(mouseX - sx) / sw;
                    Reach.setReach(3f + pct * 7f);
                    return true;
                }
            }
            rowY += 26;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean shouldPause() { return false; }

    @Override
    public boolean shouldCloseOnEsc() { return true; }
}
