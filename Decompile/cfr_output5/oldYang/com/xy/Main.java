/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.GameConfig;
import com.xy.InputManager;
import com.xy.SoundManager;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class Main
extends MIDlet {
    public static Main instance;
    public static GameCanvas mainCanvas;

    public Main() {
        instance = this;
    }

    public void startApp() {
        System.out.println("-= startApp =-");
        if (mainCanvas == null) {
            mainCanvas = new GameCanvas();
            Display.getDisplay(this).setCurrent(mainCanvas);
            mainCanvas.a();
        }
        if (GameCanvas.c && GameCanvas.a != 0) {
            GameCanvas.c = (byte)38;
            GameCanvas.a = (byte)38;
        }
        GameCanvas.c = false;
    }

    protected void pauseApp() {
        System.out.println("-= pauseApp =-");
        GameCanvas.c = true;
        SoundManager.b();
        if (GameCanvas.c != 38) {
            GameCanvas.b = GameCanvas.a;
        }
        InputManager.b();
    }

    protected void destroyApp(boolean bl) {
        System.out.println(" MainCanvas.gameState " + GameCanvas.a);
        if ((GameCanvas.a == 34 || GameCanvas.a == 39) && GameCanvas.a) {
            GameRenderer.a(GameConfig.c);
        }
        this.notifyDestroyed();
    }

    public static void exitApp() {
        GameCanvas.c = true;
        instance.destroyApp(false);
        instance = null;
    }
}

