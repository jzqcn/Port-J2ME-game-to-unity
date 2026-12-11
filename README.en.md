@[toc](Porting a J2ME Game to Unity)


**I will port a J2ME.jar game to Unity in three steps,**
After that, the game will run natively on all platforms.
The game will be open-sourced to facilitate future development and learning for Java/Unity developers.

## 1. Decompile J2ME IDE
  1. Open the J2ME.jar file with this IDE to extract the Java source code. 
  2. You can run and debug the decompiled code directly within the IDE.
    While debugging, use F2 to rename classes and variables for better readability.
  ![Decompile J2me IDE](docs/images/IDE.png)

## 2. Run J2ME on Modern Java
   
    import com.nokia.mid.ui.DirectGraphics;
    import javax.microedition.lcdui.Graphics;
    import javax.microedition.lcdui.Image;
   
  1. I will rewrite these J2ME-specific packages so the decompiled game can   run on standard Java.The J2ME.jar will be transformed into a fully functional Java game.
  ![J2ME_runs_on_modern_Java](docs/images/J2ME_runs_on_modern_Java.png)

## 3 J2me to java to unity
   1. Leveraging the similarities between Java and C#, we can smoothly port the game to Unity.
  ![J2ME_runs_on_modern_Java](docs/images/J2me_to_java_to_unity.png)
  ![J2ME_runs_on_modern_Java](docs/images/J2me_to_java_to_unity2.png)

Key Notes:
The final Unity project will support cross-platform deployment (mobile, PC, consoles).
Open-sourcing the project aims to provide learning resources for both Java and Unity developers.

---

## Repository layout

```
PortJ2MEgametounity/
├── Decompile/                 Decompiler toolchain (CFR / JD-GUI), original jars, decompiled output
├── java_layer/                Java layer (Maven) running the decompiled game on modern Java
├── godot_project/xiyangyang/  Godot 4 (.NET) port of the game
├── api文件/                   MicroEmulator 2.0.4 J2ME API reference and jars
├── tools/                     MIDI / SF2 audio conversion helpers
├── microemulator/             Emulator launcher script
├── scripts/                   Dev scripts: rename obfuscated symbols, fix Unicode escapes, template download
├── docs/                      Porting notes, game flow, command cheatsheet
│   └── images/                README screenshots
├── README.md / README.en.md
└── .gitignore                 Build artifacts, logs and secrets are excluded
```

## Quick start

1. **Decompile** (in `Decompile/`, output goes to `cfr_output5/`)
   ```bash
   cd Decompile
   java -jar cfr-0.152.jar xiyang.jar --outputdir ./cfr_output5 --renameillegalidents true
   ```
2. **Run the Java build** (in `java_layer/`, entry point `games.GameLauncher`)
   ```bash
   cd java_layer
   mvn clean package
   java -jar target/java-layer-1.0-SNAPSHOT.jar
   ```
3. **Godot build**: open `godot_project/xiyangyang/project.godot` with Godot 4 (.NET)