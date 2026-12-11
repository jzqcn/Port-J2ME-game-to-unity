/*
 * Decompiled with CFR 0.152.
 */
package com.hellomoto.fullscreen;

import javax.microedition.lcdui.Canvas;

public abstract class FullCn
extends Canvas {
    public int getWidth() {
        return 176;
    }

    public int getHeight() {
        return 205;
    }

    protected FullCn() {
        this.setFullScreenMode(true);
    }
}

