# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is the **Java intermediate layer** of a J2ME-to-Unity game porting pipeline. It uses **MicroEmulator 2.0.4** (LGPL/Apache dual-licensed) to run de-compiled J2ME (MIDP 2.0 / CLDC 1.0) games on modern Java SE 11 with Swing/AWT rendering. The long-term goal is to bridge the running game to Unity/C#.

## Build & Run Commands

Always run these from this `java_layer/` directory (where `pom.xml` lives):

```bash
# Compile (from java_layer/)
mvn compile

# Compile and redirect output
mvn clean compile > compile.txt 2>&1

# Create fat JAR with all dependencies
mvn clean package

# Run via exec plugin (launches emulator GUI with a game)
mvn compile exec:exec

# Run the fat JAR directly
java -jar target/java-layer-1.0-SNAPSHOT.jar

# Run a specific MIDlet class
java -cp "target/classes;lib/*" games.GameLauncher
```

The Maven shade plugin bundles all dependencies into a single fat JAR. The main class is `games.GameLauncher`.

## Architecture

### High-Level Structure

```
java_layer/
├── src/
│   ├── javax/microedition/io/   — J2ME CLDC I/O API stubs (excluded from compilation)
│   ├── org/microemu/            — MicroEmulator framework (core)
│   │   ├── app/                 — Application lifecycle, classloader, UI, utilities
│   │   ├── cldc/                — CLDC protocol implementations (http, https, socket, ssl, datagram)
│   │   ├── device/              — Device abstraction (display, input, fonts, UI widgets)
│   │   │   ├── impl/            — Shared device implementation classes
│   │   │   ├── j2se/            — J2SE (Swing/AWT) device backend
│   │   │   └── swt/             — SWT device backend (excluded from compilation)
│   │   ├── log/                 — Logging framework
│   │   ├── microedition/io/     — GCF connector framework
│   │   └── util/                — Utilities (JAD parsing, Base64, RecordStore)
│   └── games/                   — De-compiled game code & launcher
│       └── GameLauncher.java    — Entry point for running games
├── lib/                         — JAR dependencies (system-scoped Maven deps)
├── pom.xml                      — Maven build config (Java 11)
└── help.md                      — Game analysis report template
```

### Core Architecture

**Emulation Layer (MicroEmulator):** This project is built on MicroEmulator, which emulates J2ME's MIDP/CLDC APIs on Java SE. The key bootstrapping class is `org.microemu.app.Common` — it manages the full MIDlet lifecycle: JAD/JAR loading, MIDlet class instantiation, device selection, and the `startApp`/`pauseApp`/`destroyApp` state machine.

**Class Loader Instrumentation (`org.microemu.app.classloader`):** De-compiled J2ME bytecode is rewritten at load time via ASM. `MIDletClassLoader` + `ChangeCallsClassVisitor` intercept calls to `System.getProperty`, `Thread`, `Timer`, `TimerTask`, resource loading, and catch blocks — redirecting them to MicroEmulator's managed equivalents (see `Injected.java` for the static redirect targets).

**Device Abstraction (`org.microemu.device`):** The `Device` hierarchy separates the emulated phone's visual skin, screen dimensions, key layout, and input handling from the rendering backend. The default J2SE backend uses Swing/AWT; device properties (176×220 screen, soft buttons, keypad) are defined in XML files under `src/org/microemu/device/default/device.xml` and `src/org/microemu/device/resizable/device.xml`.

**GCF (Generic Connection Framework) (`org.microemu.cldc`):** Implements J2ME's I/O protocols — HTTP, HTTPS, socket, server socket, SSL, datagram — on top of Java SE networking.

**Game Layer (`src/games/`):** Contains `GameLauncher.java` (the main entry point) and de-compiled game source directories. The game code is organized under `src/games/yang/` and uses obfuscated class names (`a.java`, `b.java`, etc.) mapped to meaningful names via `sync_imports.py`.

### Compilation Exclusions

The following packages are **excluded from compilation** (in `pom.xml`) because they are either provided by the MicroEmulator JARs or are unused backends:
- `javax/microedition/**` — API stubs provided by `midpapi20.jar`, `cldcapi11.jar`
- `org/microemu/device/swt/**` — SWT backend (not used)
- `org/microemu/app/ui/swt/**` — SWT UI (not used)
- `org/microemu/app/Swt.java`
- `org/microemu/applet/**`, `com/barteo/**`, `com/sun/**`, `nanoxml/**`

### Utility Scripts (`../scripts/`)

- `sync_imports.py` — Renames obfuscated import references (e.g., `com.xy.a` → `com.xy.GameRenderer`) across de-compiled game source files
- `convert_unicode.py` — Converts `\uXXXX` escape sequences to actual Unicode characters in game source files

## Game Code Architecture (`src/com/xy/`)

The de-compiled game (from J2ME obfuscated bytecode) is organized as:

| Class | Role |
|---|---|
| `GameCanvas` | Main game loop, rendering, state machine (~5500 lines) |
| `Player` | Player state, movement, drawing, power-ups |
| `GameEntity` | Base entity class (position, velocity, collision) |
| `Boss` | Base boss class (HP bar, flash mechanic, collision) |
| `Boss0Wolf` .. `Boss7ChickenClaw` | Boss subclasses, each with unique attack patterns |
| `Projectile` | All projectiles/collectibles/effects (types 0-18) |
| `SpriteData` | Loads `.dat` animation definitions; manages frame data |
| `SpriteAnimator` | Plays SpriteData animation sequences |
| `TextTyper` | Typewriter text effect for story screens |
| `TileMap` | Background tile rendering and scrolling |
| `GameRenderer` | Static utility: drawing primitives, bitmap fonts, particles |
| `GameConfig` | Screen-dependent config arrays (positions, sizes, paths) |
| `GameStrings` | Localized text strings and character sets |
| `InputManager` | Key state tracking (14 keys, hold/repeat detection) |
| `SoundManager` | MIDI/WAV playback via J2ME Media API |
| `SaveManager` | RecordStore wrapper for save data persistence |
| `TitleScreen` | Logo, sound select, loading screen |
| `Main` | MIDlet entry point (creates GameCanvas) |

**CFR Decompiler artifacts already cleaned:**
- `Object object` aliases → direct `this` or typed local variables
- `((ClassName)object).field` → `this.field`
- Obfuscated method names (`b()`, `h()`, `q()`) → stubs added
- `blockN:` labels → renamed to `stateBlock`, `hitBlock`
- `Graphics graphics2/graphics3` aliases → removed
- `com.xy.SelfClass.staticMethod()` → `SelfClass.staticMethod()`
- Wrong field types from decompiler (e.g., `Image[]` → `SpriteAnimator`) — fixed in all Boss classes
- HP logic artifacts (`field = (Type)false; field -= value`) → `isFlashing`, `currentHp`

## Key Classes

| Class | Role |
|---|---|
| `games.GameLauncher` | Main entry point; delegates to `org.microemu.app.Main` |
| `org.microemu.app.Main` | Swing JFrame that hosts the emulator GUI, menus, and device panel |
| `org.microemu.app.Common` | Core MIDlet lifecycle manager (load JAD/JAR, instantiate MIDlet, manage context) |
| `org.microemu.Injected` | Static redirect methods rewritten into MIDlet bytecode at load time |
| `org.microemu.app.classloader.MIDletClassLoader` | Custom class loader that instruments de-compiled J2ME classes |
| `org.microemu.app.classloader.ChangeCallsClassVisitor` | ASM class visitor that rewrites system calls to Injected redirects |
| `org.microemu.device.impl.DeviceImpl` | XMl-based device skin implementation (creates devices from XML descriptors) |
| `org.microemu.EmulatorContext` | Interface bridging device components (display, input, fonts) to the emulator |

## Game Source Decompilation Pipeline

1. J2ME `.jar` → Decompiler → obfuscated `.class` files → `.java` source
2. Source files copied into `src/games/<game_name>/`
3. `sync_imports.py` rewrites obfuscated class references to readable names
4. `convert_unicode.py` fixes Unicode escapes in string literals
5. `mvn compile` compiles the whole `src/` tree (excluding J2ME API stubs)
6. Game resources (PNG, MID, WAV) are included in the JAR via Maven resource configuration
