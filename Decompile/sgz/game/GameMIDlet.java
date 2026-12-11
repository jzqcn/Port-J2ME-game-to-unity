/*
 * Decompiled with CFR 0.152.
 */
package game;

import game.a;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GameMIDlet
extends MIDlet {
    private static Display b = null;
    public static GameMIDlet a = null;

    public GameMIDlet() {
        a = this;
        b = Display.getDisplay(this);
    }

    protected void destroyApp(boolean bl2) {
    }

    protected void pauseApp() {
    }

    protected void startApp() {
        if (game.a.a == null) {
            a a2 = new a();
            game.a.a = a2;
            b.setCurrent(a2);
            new Thread(a2).start();
        }
    }
}

