package games;

import org.microemu.app.Main;

/**
 * Game Launcher - runs the J2ME game through MicroEmulator on modern Java.
 * 
 * Usage:
 *   java -jar java-layer.jar            (launches emulator GUI)
 *   java -jar java-layer.jar game.jar   (launches specific game)
 * 
 * Alternatively, run directly via MicroEmulator main class.
 */
public class GameLauncher {

    public static void main(String[] args) {
        // Launch the game via MicroEmulator framework
        // The emulator provides Swing/AWT rendering of J2ME APIs
        if (args.length > 0) {
            // Run with specified JAR file
            Main.main(new String[]{args[0]});
        } else {
            // Run with the blue game's MIDlet
            // RPGMIDlet is the entry point class
            Main.main(new String[]{
                "--usesystemclassloader",
                "--resizableDevice", "360", "640",
                "com.xy.Main"
            });
        }
    }
}