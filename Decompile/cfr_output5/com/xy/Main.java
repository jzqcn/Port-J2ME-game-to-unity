/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.ac;
import com.xy.e;
import com.xy.h;
import com.xy.x;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class Main
extends MIDlet {
    public static Main instance;
    public static x mainCanvas;

    public Main() {
        instance = this;
    }

    public void startApp() {
        System.out.println("-= startApp =-");
        if (mainCanvas == null) {
            mainCanvas = new x();
            Display.getDisplay(this).setCurrent(mainCanvas);
            mainCanvas.void_a();
        }
        if (x.var_boolean_c && x.var_byte_a != 0) {
            x.var_byte_c = (byte)38;
            x.var_byte_a = (byte)38;
        }
        x.var_boolean_c = false;
    }

    protected void pauseApp() {
        System.out.println("-= pauseApp =-");
        x.var_boolean_c = true;
        h.b();
        if (x.var_byte_c != 38) {
            x.var_byte_b = x.var_byte_a;
        }
        e.b();
    }

    protected void destroyApp(boolean bl) {
        System.out.println(" MainCanvas.gameState " + x.var_byte_a);
        if ((x.var_byte_a == 34 || x.var_byte_a == 39) && x.var_boolean_a) {
            a.void_a(ac.var_java_lang_String_c);
        }
        this.notifyDestroyed();
    }

    public static void exitApp() {
        x.var_boolean_c = true;
        instance.destroyApp(false);
        instance = null;
    }
}

