package com.tangu.client.module;

public abstract class Module {

    public enum Category {
        COMBAT, VISUALS, MOVEMENT, PLAYER, MISC, CLIENT, SETTINGS
    }

    private final String name;
    private final Category category;
    private boolean enabled;
    private int key = -1;

    public Module(String name, Category category) {
        this.name = name;
        this.category = category;
        this.enabled = false;
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
    public void onRender() {}

    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable();
        else onDisable();
    }

    public String getName()       { return name; }
    public Category getCategory() { return category; }
    public boolean isEnabled()    { return enabled; }
    public void setEnabled(boolean e) {
        if (e != enabled) {
            enabled = e;
            if (enabled) onEnable(); else onDisable();
        }
    }
    public int getKey()           { return key; }
    public void setKey(int key)   { this.key = key; }
}
