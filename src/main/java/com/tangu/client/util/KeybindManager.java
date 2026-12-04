package com.tangu.client.util;

import com.google.gson.*;
import com.tangu.client.module.Module;
import com.tangu.client.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;
import org.lwjgl.glfw.GLFW;

import java.io.*;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages per-module keybinds.
 * Keys stored as GLFW int codes.
 * Persisted to .minecraft/config/tangu_keybinds.json
 */
public class KeybindManager {

    // module name → GLFW key code (-1 = none)
    private static final Map<String, Integer> binds = new HashMap<>();

    // Which module is currently listening for a key press
    private static String listeningFor = null;

    private static final Path CONFIG_PATH = FabricLoader.getInstance()
        .getConfigDir()
        .resolve("tangu_keybinds.json");

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    // ── Init ──────────────────────────────────────────────────────────────────
    public static void init() {
        load();
        // Apply saved binds to modules
        for (Module m : ModuleManager.getAll()) {
            int key = binds.getOrDefault(m.getName(), -1);
            m.setKey(key);
        }
    }

    // ── Listening state ───────────────────────────────────────────────────────
    public static void startListening(String moduleName) {
        listeningFor = moduleName;
    }

    public static void stopListening() {
        listeningFor = null;
    }

    public static boolean isListening() {
        return listeningFor != null;
    }

    public static String getListeningFor() {
        return listeningFor;
    }

    // Called by MixinKeyboard on every key press
    public static boolean onKeyPress(int key) {
        if (listeningFor == null) return false;

        if (key == GLFW.GLFW_KEY_ESCAPE) {
            // ESC = clear bind
            setKey(listeningFor, -1);
        } else {
            setKey(listeningFor, key);
        }
        listeningFor = null;
        save();
        return true; // consumed
    }

    // ── Bind management ───────────────────────────────────────────────────────
    public static void setKey(String moduleName, int key) {
        binds.put(moduleName, key);
        Module m = ModuleManager.get(moduleName);
        if (m != null) m.setKey(key);
    }

    public static int getKey(String moduleName) {
        return binds.getOrDefault(moduleName, -1);
    }

    public static void clearKey(String moduleName) {
        setKey(moduleName, -1);
        save();
    }

    // Check all bound keys every game tick — toggle module if key pressed
    public static void tickBinds(long windowHandle) {
        if (isListening()) return; // skip while recording
        for (Module m : ModuleManager.getAll()) {
            int key = m.getKey();
            if (key == -1) continue;
            // Edge detect via GLFW state polling
            if (GLFW.glfwGetKey(windowHandle, key) == GLFW.GLFW_PRESS) {
                if (!keyWasDown.getOrDefault(key, false)) {
                    m.toggle();
                }
                keyWasDown.put(key, true);
            } else {
                keyWasDown.put(key, false);
            }
        }
    }

    private static final Map<Integer, Boolean> keyWasDown = new HashMap<>();

    // ── Persistence ───────────────────────────────────────────────────────────
    public static void save() {
        try {
            JsonObject root = new JsonObject();
            for (Map.Entry<String, Integer> e : binds.entrySet()) {
                root.addProperty(e.getKey(), e.getValue());
            }
            Files.writeString(CONFIG_PATH, GSON.toJson(root));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) return;
        try {
            String raw  = Files.readString(CONFIG_PATH);
            JsonObject root = JsonParser.parseString(raw).getAsJsonObject();
            for (Map.Entry<String, JsonElement> e : root.entrySet()) {
                binds.put(e.getKey(), e.getValue().getAsInt());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ── Display name helper ───────────────────────────────────────────────────
    public static String keyName(int key) {
        if (key == -1) return "NONE";
        String name = GLFW.glfwGetKeyName(key, 0);
        if (name != null) return name.toUpperCase();
        // Handle special keys that have no printable name
        return switch (key) {
            case GLFW.GLFW_KEY_LEFT_SHIFT   -> "LSHIFT";
            case GLFW.GLFW_KEY_RIGHT_SHIFT  -> "RSHIFT";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "LCTRL";
            case GLFW.GLFW_KEY_RIGHT_CONTROL-> "RCTRL";
            case GLFW.GLFW_KEY_LEFT_ALT     -> "LALT";
            case GLFW.GLFW_KEY_RIGHT_ALT    -> "RALT";
            case GLFW.GLFW_KEY_TAB          -> "TAB";
            case GLFW.GLFW_KEY_CAPS_LOCK    -> "CAPS";
            case GLFW.GLFW_KEY_F1  -> "F1";
            case GLFW.GLFW_KEY_F2  -> "F2";
            case GLFW.GLFW_KEY_F3  -> "F3";
            case GLFW.GLFW_KEY_F4  -> "F4";
            case GLFW.GLFW_KEY_F5  -> "F5";
            case GLFW.GLFW_KEY_F6  -> "F6";
            case GLFW.GLFW_KEY_F7  -> "F7";
            case GLFW.GLFW_KEY_F8  -> "F8";
            case GLFW.GLFW_KEY_F9  -> "F9";
            case GLFW.GLFW_KEY_F10 -> "F10";
            case GLFW.GLFW_KEY_F11 -> "F11";
            case GLFW.GLFW_KEY_F12 -> "F12";
            case GLFW.GLFW_KEY_INSERT     -> "INS";
            case GLFW.GLFW_KEY_DELETE     -> "DEL";
            case GLFW.GLFW_KEY_HOME       -> "HOME";
            case GLFW.GLFW_KEY_END        -> "END";
            case GLFW.GLFW_KEY_PAGE_UP    -> "PGUP";
            case GLFW.GLFW_KEY_PAGE_DOWN  -> "PGDN";
            case GLFW.GLFW_KEY_UP         -> "↑";
            case GLFW.GLFW_KEY_DOWN       -> "↓";
            case GLFW.GLFW_KEY_LEFT       -> "←";
            case GLFW.GLFW_KEY_RIGHT      -> "→";
            case GLFW.GLFW_KEY_KP_0  -> "NUM0";
            case GLFW.GLFW_KEY_KP_1  -> "NUM1";
            case GLFW.GLFW_KEY_KP_2  -> "NUM2";
            case GLFW.GLFW_KEY_KP_3  -> "NUM3";
            case GLFW.GLFW_KEY_KP_4  -> "NUM4";
            case GLFW.GLFW_KEY_KP_5  -> "NUM5";
            case GLFW.GLFW_KEY_KP_6  -> "NUM6";
            case GLFW.GLFW_KEY_KP_7  -> "NUM7";
            case GLFW.GLFW_KEY_KP_8  -> "NUM8";
            case GLFW.GLFW_KEY_KP_9  -> "NUM9";
            default -> "KEY" + key;
        };
    }
}
