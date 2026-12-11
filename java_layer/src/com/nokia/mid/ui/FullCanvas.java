package com.nokia.mid.ui;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

/**
 * Nokia FullCanvas - a Canvas that occupies the full screen without
 * system title area or commands. Used by Nokia-specific games.
 */
public abstract class FullCanvas extends Canvas {

    // Nokia-specific key constants
    public static final int KEY_SOFTKEY1 = -6;
    public static final int KEY_SOFTKEY2 = -7;
    public static final int KEY_SOFTKEY3 = -8;
    public static final int KEY_SEND = -10;
    public static final int KEY_END = -11;
    public static final int KEY_CLEAR = -12;

    protected FullCanvas() {
        super();
        setFullScreenMode(true);
    }

    // FullCanvas does not support Commands - override to prevent adding
    public final void addCommand(javax.microedition.lcdui.Command cmd) {
        throw new IllegalStateException("FullCanvas does not support Commands");
    }
}
