package com.tangu.client.module;

import com.tangu.client.module.modules.combat.*;
import com.tangu.client.module.modules.visuals.*;
import com.tangu.client.module.modules.movement.*;
import com.tangu.client.module.modules.misc.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    private static final List<Module> modules = new ArrayList<>();

    public static void init() {
        // Combat
        register(new AimAssist());
        register(new AutoClicker());
        register(new TriggerBot());
        register(new HitboxExpander());
        register(new Reach());
        register(new KillAura());
        register(new AutoWeapon());

        // Visuals
        register(new ESP());
        register(new BoxESP());
        register(new NameESP());
        register(new HealthESP());
        register(new Tracers());
        register(new Chams());
        register(new SkeletonESP());

        // Movement
        register(new Speed());
        register(new Fly());
        register(new LongJump());
        register(new NoSlow());
        register(new AntiKnockback());

        // Misc
        register(new NoFall());
        register(new Freecam());
        register(new AutoTotem());
        register(new Timer());
        register(new ChestStealer());
    }

    public static void register(Module m) {
        modules.add(m);
    }

    public static List<Module> getAll() { return modules; }

    public static List<Module> getByCategory(Module.Category cat) {
        return modules.stream().filter(m -> m.getCategory() == cat).toList();
    }

    public static Module get(String name) {
        return modules.stream()
            .filter(m -> m.getName().equalsIgnoreCase(name))
            .findFirst().orElse(null);
    }

    public static void tickAll() {
        for (Module m : modules) {
            if (m.isEnabled()) m.onTick();
        }
    }

    public static void renderAll() {
        for (Module m : modules) {
            if (m.isEnabled()) m.onRender();
        }
    }
}
