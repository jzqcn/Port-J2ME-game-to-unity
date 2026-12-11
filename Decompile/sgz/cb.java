/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class cb
extends bn {
    private g a = null;
    private aq b = null;
    private int c = 0;
    private Image k = ab.b("/bg_pets.png");
    private Image l = ab.b("/star.png");
    private n[] m = new n[3];
    private int n = 0;
    private int o = 0;
    private int p = 8;
    private int q = 0;
    private boolean r = true;
    private static int s = Math.max(100, ab.b * 6);
    private int t = 0;

    public cb(g g2) {
        super(g2.b);
        this.m[0] = new i();
        this.m[1] = new at();
        this.m[2] = new i();
        this.a(g2);
    }

    private void a(g g2) {
        if (g2 == null) {
            return;
        }
        this.a = g2;
        x x2 = x.b(g2.d);
        this.b = x2 != null ? x2.a(0, false) : null;
        if (this.b != null) {
            this.c = this.b.k();
        }
        ((i)this.m[0]).a(g2.g);
        this.b();
        ((i)this.m[2]).a(g2.c.a_());
        this.e();
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n2, n3, this.i, this.j);
        int n4 = n3;
        int n5 = n2;
        Graphics graphics2 = graphics;
        cb cb2 = this;
        int[] nArray2 = ab.a(graphics2);
        graphics2.clipRect(n5, n4, 90, s);
        if (cb2.k != null) {
            graphics2.drawImage(cb2.k, n5 + 45, n4, 24);
            ab.a(graphics2, cb2.k, 2, n5 + 45, n4, 20);
        } else {
            graphics2.setColor(26163);
            graphics2.fillRect(n5, n4, 90, s);
        }
        if (cb2.b != null) {
            cb2.b.a();
            cb2.b.a(graphics2, n5 + 45, n4 + s / 2 + cb2.c / 2);
        }
        ab.a(graphics2, nArray2);
        if (cb2.r) {
            ab.a(graphics2, ba.i, 5, n5 + 45, n4 + 5 - cb2.t / 5, 17);
            ab.a(graphics2, ba.i, 6, n5 + 45, n4 + s + cb2.t / 5, 33);
        }
        n4 = n3;
        n5 = n2;
        graphics2 = graphics;
        cb2 = this;
        int n6 = cb2.i - 90;
        int n7 = n4;
        int n8 = (n5 += 90) + (cb2.i - 90) / 2;
        int n9 = n8 + ab.a.charWidth('\uff1a');
        int[] nArray3 = ab.a(graphics2);
        graphics2.clipRect(n5, n4, n6, s);
        int n10 = 0;
        while (n7 < n4 + s) {
            if (n10 % 2 == 0) {
                graphics2.setColor(86632);
            } else {
                graphics2.setColor(2259338);
            }
            graphics2.fillRect(n5, n7, n6, ab.b);
            n7 += ab.b;
            ++n10;
        }
        ab.a(graphics2, nArray3);
        graphics2.setColor(0xFFFFFF);
        graphics2.drawString("\u7f16\u53f7", n5 += (cb2.i - 90) / 4, n4, 17);
        graphics2.drawString("\uff1a", n8, n4, 20);
        graphics2.drawString("" + cb2.a.a, n9, n4, 20);
        n7 = n4 + ab.b;
        n10 = 0;
        n4 = n8 - cb2.l.getWidth() * 3 / 2;
        while (n10 < cb2.a.r) {
            graphics2.drawImage(cb2.l, n4, n7 + ab.b / 2, 6);
            ++n10;
            n4 += cb2.l.getWidth();
        }
        graphics2.drawString(cb2.a.c.g, n8, n7 += ab.b, 17);
        graphics2.drawString("\u5c5e\u6027", n5, n7 += ab.b, 17);
        graphics2.drawString("\uff1a", n8, n7, 20);
        graphics2.setColor(bl.c(cb2.a.h));
        graphics2.drawString(bl.a(cb2.a.h), n9, n7, 20);
        graphics2.setColor(0xFFFFFF);
        n7 += ab.b;
        if (cb2.a.i > 0 && cb2.a.j > 0) {
            graphics2.drawString(cb2.a.i + "\u7ea7\u8fdb\u5316", n8, n7, 17);
        } else {
            graphics2.drawString("\u65e0\u6cd5\u8fdb\u5316", n8, n7, 17);
        }
        this.c(graphics, n2, n3);
        ab.a(graphics, nArray);
        if (this.m.length > 1) {
            this.t = (this.t + 1) % 20;
            n3 = n3 + this.j - ag.o.length;
            if (this.n > 0) {
                graphics.drawImage(ba.i, n2 + ag.g.getWidth() + 4 - this.t / 5, n3, 36);
            }
            if (this.n + 1 <= this.m.length - 1) {
                ab.a(graphics, ba.i, 2, n2 + this.i - ag.g.getWidth() - 4 + this.t / 5, n3, 10);
            }
        }
    }

    private void c(Graphics graphics, int n2, int n3) {
        for (int i2 = 0; i2 < this.m.length; ++i2) {
            n n4 = this.m[i2];
            n4.a(graphics, n2 + n4.b, n3 + n4.c);
        }
    }

    public final void a() {
        int n2 = this.j - s - ba.i.getHeight();
        int n3 = s + 2;
        n n4 = (i)this.m[0];
        ((i)this.m[0]).b = 4;
        n4.c = n3;
        n4.d = this.i - 8;
        n4.e = n2;
        ((i)n4).a(this.a.g);
        n4 = (at)this.m[1];
        ((at)this.m[1]).b = 1 * this.i + 4;
        n4.c = n3;
        n4.d = this.i - 8;
        n4.e = n2;
        this.b();
        n4 = (i)this.m[2];
        ((i)this.m[2]).b = 2 * this.i + 4;
        n4.c = n3;
        n4.d = this.i - 8;
        n4.e = n2;
        ((i)n4).a(this.a.c.a_());
        this.q = this.i / this.p;
    }

    private void b() {
        at at2 = (at)this.m[1];
        at2.f();
        if (this.a.u != null) {
            for (int i2 = 0; i2 < this.a.u.length; ++i2) {
                by by2 = ba.c(this.a.u[i2]);
                if (by2 == null) continue;
                at2.a(by2.g, i2 * 5 + "\u7ea7\u5b66\u5f97");
            }
        }
        at2.i();
    }

    private void e() {
        switch (this.n) {
            case 0: {
                this.d = this.a.b + "-\u8d44\u6599";
                return;
            }
            case 1: {
                this.d = this.a.b + "-\u6280\u80fd";
                return;
            }
            case 2: {
                this.d = this.a.b + "-\u5143\u795e";
            }
        }
    }

    public final boolean a(int n2, int n3) {
        if (this.n == 0 || this.n == 2) {
            ((i)this.m[this.n]).a();
        }
        if (this.o != 0) {
            n2 = Math.min(Math.abs(this.o), this.q);
            for (n3 = 0; n3 < this.m.length; ++n3) {
                this.m[n3].b = this.m[n3].b - (this.o < 0 ? n2 : -n2);
            }
            this.o = ab.a(this.o, 0, this.q);
            if (this.o == 0) {
                this.e();
            }
            return false;
        }
        switch (n2) {
            case 50: {
                if (!this.r) break;
                if (this.n == 1) {
                    this.m[1].a(n2, n2);
                    break;
                }
                g g2 = y.p.b(this.a);
                if (g2 == null || g2 == this.a) break;
                this.a(g2);
                break;
            }
            case 56: {
                if (!this.r) break;
                if (this.n == 1) {
                    this.m[1].a(n2, n2);
                    break;
                }
                g g3 = y.p.a(this.a);
                if (g3 == null || g3 == this.a) break;
                this.a(g3);
                break;
            }
            case 52: {
                if (this.n <= 0) break;
                this.n = (this.n - 1 + this.m.length) % this.m.length;
                this.o = this.i;
                break;
            }
            case 54: {
                if (this.n >= this.m.length - 1) break;
                this.n = (this.n + 1 + this.m.length) % this.m.length;
                this.o = -this.i;
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

