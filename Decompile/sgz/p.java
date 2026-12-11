/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class p
extends ag {
    private int f;
    private Image[] p;
    private Image[] q;
    private Image r;
    private Image s;
    private Image[] t;
    private int u;
    private final bx v;

    public p(bx bx2) {
        int n2;
        this.v = bx2;
        this.f = 2;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = 0;
        this.p = new Image[bx.h.length];
        this.q = new Image[bx.h.length];
        ai ai2 = ai.a("/battle.pak");
        for (n2 = 0; n2 < this.p.length; ++n2) {
            this.p[n2] = ai2.c("/b_i_" + n2 + ".png");
            this.q[n2] = ai2.c("/b_" + n2 + ".png");
        }
        this.r = ai2.c("/b_menu0.png");
        this.s = ai2.c("/b_menu1.png");
        this.t = new Image[2];
        for (n2 = 0; n2 < this.t.length; ++n2) {
            this.t[n2] = ai2.c("/b_hl_" + n2 + ".png");
        }
        if (y.p.f.X <= 7) {
            for (n2 = 0; n2 < bx.b(bx2).length; ++n2) {
                if (bx.b(bx2)[n2] == null || bx.b(bx2)[n2].i() || bx.b(bx2)[n2].g() > 30) continue;
                bx.a(bx2, bx.b((bx)bx2)[n2].F + "\u751f\u547d\u4f4e\u4e0b,\u5efa\u8bae\u4f7f\u7528\u8865\u836f.");
                return;
            }
        }
    }

    public final void b() {
        super.b();
        bx.b(this.v, null);
    }

    public final boolean a(int n2, int n3) {
        this.u = (this.u + 1) % 10;
        bx.e(this.v);
        switch (n2) {
            case 50: 
            case 52: {
                v0.f = (this.f - 1 + bx.h.length) % bx.h.length;
                break;
            }
            case 54: 
            case 56: {
                v1.f = (this.f + 1 + bx.h.length) % bx.h.length;
                break;
            }
            case 53: {
                v2.e = false;
                Object object = this;
                object = bx.h[((p)object).f];
                boolean bl2 = bx.c(this.v, (String)object);
                if (!bl2) {
                    this.e = true;
                }
                return bl2;
            }
        }
        return false;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        bx.b(this.v, graphics);
        bx.c(this.v, graphics);
        bx.d(this.v, graphics);
        n3 = game.a.e + this.r.getHeight() / 2;
        n2 = game.a.d;
        graphics.drawImage(this.r, n2, n3, 40);
        ab.a(graphics, this.r, 2, n2, n3, 36);
        if (this.u < 5) {
            graphics.drawImage(this.s, n2 - 9, n3 - 3, 40);
            ab.a(graphics, this.s, 2, n2 + 9, n3 - 3, 36);
        }
        int n4 = 360 - 30 * (this.p.length / 2);
        int n5 = this.r.getHeight();
        int n6 = 0;
        while (n6 < this.p.length) {
            int n7 = n2 + n5 * ab.f(n4) / 1024;
            int n8 = n3 - n5 * ab.g(n4) / 1024;
            graphics.drawImage(this.p[n6], n7, n8, 33);
            if (n6 == this.f) {
                graphics.drawImage(this.t[this.u / 5], n7, n8 - 2, 33);
            }
            ++n6;
            n4 += 30;
        }
        graphics.drawImage(this.q[this.f], n2, n3 - this.r.getHeight() / 2 + this.q[this.f].getHeight() / 2, 33);
    }
}

