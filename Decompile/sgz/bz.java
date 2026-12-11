/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class bz
extends ag {
    private String f = null;
    private int p = 0;
    private int q = 0;
    private byte r = (byte)-1;
    private aq s = null;
    private Image t = null;
    private int u = 0;

    public bz(String string, aq aq2) {
        this(string);
        if (aq2 != null) {
            this.r = 1;
            this.s = aq2;
            this.u = 128;
        }
    }

    public bz(String string, Image image) {
        this(string);
        if (image != null) {
            this.r = 0;
            this.t = image;
            this.u = image.getHeight();
        }
    }

    private bz(String string) {
        this.c = 0;
        this.d = 0;
        this.i = game.a.b;
        this.q = this.j = game.a.c;
        this.f = string;
        this.p = ab.a(string, this.i);
    }

    public final boolean a(int n2, int n3) {
        if (this.f == null) {
            return true;
        }
        if (n2 == -7) {
            return true;
        }
        if (this.r == 1) {
            this.s.a();
        }
        if (this.f == null || this.f.trim().length() == 0 || this.d + this.q < this.d + this.u - ab.b * this.p) {
            if (this.r == 1) {
                return this.s.g();
            }
            return true;
        }
        --this.q;
        return false;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.f == null) {
            return;
        }
        game.a.a(graphics, 0, n2, n3, this.i, this.j);
        Graphics graphics2 = graphics;
        bz bz2 = this;
        switch (bz2.r) {
            case 1: {
                bz2.s.a(graphics2, bz2.i / 2, bz2.f == null || bz2.f.trim().length() == 0 ? game.a.e + 64 : 128);
                break;
            }
            case 0: {
                if (bz2.t.getHeight() < bz2.j / 2) {
                    graphics2.drawImage(bz2.t, bz2.i / 2, bz2.j / 4, 3);
                    break;
                }
                graphics2.drawImage(bz2.t, bz2.i / 2, 0, 17);
            }
        }
        int n4 = n3 + this.u;
        ab.a(graphics, this.f, 0xFFFFFF, n3 + this.q, 0, n3 + this.u, this.i, this.j - n4, true);
    }
}

