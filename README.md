# TANGU V2 — Minecraft Mod Menu
**Version:** 2.0.0 | **MC:** 1.21.1 | **Loader:** Fabric

> Play Better. Aim Smarter. — Developed by BLAIDER

---

## Features

### Combat
| Module | Default | Description |
|---|---|---|
| Aim Assist | ✅ ON | Smooth aim toward nearest entity |
| Auto Clicker | ❌ OFF | Auto attack at 12 CPS |
| Trigger Bot | ❌ OFF | Attack on crosshair |
| Hitbox Expander | ✅ ON | Expand entity hitboxes |
| Reach | ✅ ON | 6.0 blocks (slider) |
| Kill Aura | ❌ OFF | 360° auto attack |
| Auto Weapon | ✅ ON | Auto-switch to best weapon |

### Visuals
| Module | Default |
|---|---|
| ESP | ✅ ON |
| Box ESP | ✅ ON |
| Name ESP | ✅ ON |
| Health ESP | ✅ ON |
| Tracers | ✅ ON |
| Chams | ❌ OFF |
| Skeleton ESP | ❌ OFF |

### Movement
| Module | Default |
|---|---|
| Speed | ✅ ON |
| Fly | ❌ OFF |
| Long Jump | ✅ ON |
| No Slow | ✅ ON |
| Anti Knockback | ✅ ON |

### Misc
| Module | Default |
|---|---|
| No Fall | ✅ ON |
| Freecam | ❌ OFF |
| Auto Totem | ✅ ON |
| Timer | ❌ OFF |
| Chest Stealer | ❌ OFF |

---

## Keybinds

| Key | Action |
|---|---|
| **Right Shift** | Open / close TANGU V2 menu |
| Any key (in Settings tab) | Bind to toggle module |

### Setting a keybind
1. Open menu → `Right Shift`
2. Click **Settings** in sidebar
3. Click the **[ NONE ]** pill next to any module
4. Press the key you want → saved automatically
5. Right-click a pill to clear the bind

Binds saved to: `.minecraft/config/tangu_keybinds.json`

---

## Build

### Requirements
- JDK 21+
- Internet connection (Gradle downloads Fabric loom on first run)

### Steps
```bash
git clone https://github.com/YOUR_USERNAME/tangu-v2
cd tangu-v2
./gradlew build
# Output: build/libs/tangu-v2-2.0.0.jar
```

### Auto Build via GitHub Actions
Push to `main` → Actions tab → download JAR from artifacts.

---

## Install
1. Install [Fabric Loader 0.16+](https://fabricmc.net/use/installer/)
2. Install [Fabric API](https://modrinth.com/mod/fabric-api)
3. Drop `tangu-v2-2.0.0.jar` into `.minecraft/mods/`
4. Launch Minecraft 1.21.1
