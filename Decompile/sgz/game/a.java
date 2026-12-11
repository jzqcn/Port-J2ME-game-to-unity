/*
 * Decompiled with CFR 0.152.
 */
package game;

import game.GameMIDlet;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.game.GameCanvas;

public final class a
extends GameCanvas
implements Runnable {
    public static a a = null;
    public static int b = 0;
    public static int c = 0;
    public static int d = 0;
    public static int e = 0;
    public static int f = 0;
    public static int g = 0;
    public static int h = 0;
    public static int i = 0;
    public static Graphics j = null;
    private static int l = 0;
    private static int m = 0;
    private int n = 0;
    public int k = 0;
    private long o = 0L;
    private static String p = null;
    private static int q = 0;

    public a() {
        super(false);
        this.setFullScreenMode(true);
        b = this.getWidth();
        c = this.getHeight();
        d = b >> 1;
        e = c >> 1;
        if (b >= 208 && c >= 220) {
            h = 208;
            i = 220;
        } else {
            h = 176;
            i = Math.min(c, 208);
        }
        f = (b - h) / 2;
        g = (c - i) / 2;
        j = super.getGraphics();
        j.setFont(ab.a);
    }

    public final void run() {
        new ay().d();
        new z().d();
        GameMIDlet.a.notifyDestroyed();
    }

    public static void a(Graphics graphics, int n2) {
        game.a.a(graphics, n2, 0, 0, b, c);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        graphics.setColor(n2);
        graphics.fillRect(n3, n4, n5, n6);
    }

    public static void a(Graphics graphics) {
        game.a.a(graphics, 0);
    }

    protected final void keyPressed(int n2) {
        if (n2 == -6 || n2 == -7) {
            l = n2;
            m = n2;
            return;
        }
        int n3 = this.getGameAction(n2);
        switch (n3) {
            case 1: {
                n2 = 50;
                break;
            }
            case 6: {
                n2 = 56;
                break;
            }
            case 2: {
                n2 = 52;
                break;
            }
            case 5: {
                n2 = 54;
                break;
            }
            case 8: {
                n2 = 53;
            }
        }
        l = m = n2;
    }

    protected final void keyReleased(int n2) {
        m = 0;
    }

    public static int a() {
        int n2 = l;
        l = 0;
        return n2;
    }

    public static void b() {
        l = 0;
        m = 0;
    }

    public static int c() {
        return m;
    }

    public final void flushGraphics() {
        Object object = this;
        if (((a)object).o + 1000L < System.currentTimeMillis()) {
            ((a)object).k = ((a)object).n;
            ((a)object).n = 0;
            ((a)object).o = System.currentTimeMillis();
        } else {
            ++((a)object).n;
        }
        object = j.f();
        if (object != null) {
            j.a(j, ((j)object).a, 0, c, 36);
            j.a(j, ((j)object).b, b, c, 40);
        }
        super.flushGraphics();
    }

    public static void d() {
        String[] stringArray = ab.c("/tips.dat");
        if (stringArray == null) {
            return;
        }
        p = stringArray[ab.c(stringArray.length)];
        q = ab.a(p, b);
    }

    public static void e() {
        p = null;
    }

    public static void a(int n2) {
        Graphics graphics = j;
        game.a.a(graphics, 0);
        int n3 = e - q * ab.b / 2;
        if (p != null) {
            ab.a(j, p, 0xFFFFFF, n3, 0, n3, b, c, true);
            n3 += q * ab.b;
        }
        ab.a(j, 6376761, 16776624, 2, n2 + "%", d, n3, 17);
        a.flushGraphics();
    }

    protected final void pointerPressed(int n2, int n3) {
        if (n3 >= c - 30) {
            if (n2 < d) {
                this.keyPressed(-6);
                return;
            }
            this.keyPressed(-7);
            return;
        }
        int n4 = c - 30;
        if (n2 < b / 3) {
            if (n3 < n4 / 3) {
                this.keyPressed(49);
            } else if (n3 > (n4 << 1) / 3) {
                this.keyPressed(55);
            } else {
                this.keyPressed(52);
            }
        }
        if (n2 > (b << 1) / 3) {
            if (n3 < n4 / 3) {
                this.keyPressed(51);
                return;
            }
            if (n3 > (n4 << 1) / 3) {
                this.keyPressed(57);
                return;
            }
            this.keyPressed(54);
            return;
        }
        if (n2 > b / 3 && n2 < (b << 1) / 3) {
            if (n3 < n4 / 3) {
                this.keyPressed(50);
                return;
            }
            if (n3 > (n4 << 1) / 3) {
                this.keyPressed(56);
                return;
            }
            this.keyPressed(53);
        }
    }

    protected final void pointerReleased(int n2, int n3) {
        boolean bl2 = false;
        a a2 = this;
        m = 0;
    }
}

