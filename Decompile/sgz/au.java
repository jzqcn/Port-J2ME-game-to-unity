/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class au
extends bn {
    private ak a = null;
    private aq b = null;
    private int c = 0;
    private Image k = null;
    private Image l = null;
    private n[] m = null;
    private int n = 0;
    private int o = 0;
    private int p = 0;
    private int q = 0;
    private int r = 0;
    private Image s = null;
    private Image t = null;
    private Image u = null;
    private Image v = null;
    private Image w = null;
    private Image x = null;
    private int y = 0;
    private ak[] z = null;
    private static int A = Math.max(100, ab.b * 5);
    private int B = 0;
    private int C = 0;

    public au(ak ak2, ak[] akArray) {
        this(ak2);
        this.z = akArray;
        if (akArray != null && ak2 != null) {
            for (int i2 = 0; i2 < akArray.length; ++i2) {
                if (akArray[i2] != ak2) continue;
                this.y = i2;
            }
        }
    }

    public au(ak ak2) {
        super(ak2.F);
        this.a = ak2;
        this.k = ab.b("/bg_pets.png");
        this.b();
        this.l = ab.b("/star.png");
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n2, n3, this.i, this.j);
        int n4 = n3;
        int n5 = n2;
        Graphics graphics2 = graphics;
        au au2 = this;
        int[] nArray2 = ab.a(graphics2);
        graphics2.clipRect(n5, n4, 90, A);
        if (au2.k != null) {
            graphics2.drawImage(au2.k, n5 + 45, n4, 24);
            ab.a(graphics2, au2.k, 2, n5 + 45, n4, 20);
        } else {
            graphics2.setColor(26163);
            graphics2.fillRect(n5, n4, 90, A);
        }
        if (au2.b != null) {
            au2.b.a();
            au2.b.a(graphics2, n5 + 45, n4 + A / 2 + au2.c / 2);
        }
        ab.a(graphics2, nArray2);
        n4 = n3;
        n5 = n2;
        graphics2 = graphics;
        au2 = this;
        int n6 = au2.i - 90;
        int n7 = n4;
        int n8 = n5 + 90;
        int n9 = n8 + (au2.i - 90) / 2;
        ab.a.charWidth('\uff1a');
        int[] nArray3 = ab.a(graphics2);
        graphics2.clipRect(n8, n4, n6, A);
        int n10 = 0;
        while (n7 < n4 + A) {
            if (n10 % 2 == 0) {
                graphics2.setColor(86632);
            } else {
                graphics2.setColor(2259338);
            }
            graphics2.fillRect(n8, n7, n6, ab.b);
            n7 += ab.b;
            ++n10;
        }
        ab.a(graphics2, nArray3);
        graphics2.setColor(0xFFFFFF);
        graphics2.drawString(au2.a.m.c.g, n9, n4, 17);
        n7 = n4 + ab.b;
        n10 = 0;
        n4 = n9 - au2.l.getWidth() * 3 / 2;
        while (n10 < au2.a.m.r) {
            graphics2.drawImage(au2.l, n4, n7 + ab.b / 2, 6);
            ++n10;
            n4 += au2.l.getWidth();
        }
        n10 = ab.a.stringWidth("\u5c5e\u6027\uff1a");
        n4 = n5 + 90 + 2;
        n5 = n4 + n10 + (n5 + au2.i - n10 - n4 - 1) / 2;
        graphics2.drawString("\u5c5e\u6027\uff1a", n4, n7 += ab.b, 20);
        graphics2.setColor(bl.c(au2.a.m.h));
        graphics2.drawString(bl.a(au2.a.m.h), n5, n7, 17);
        graphics2.setColor(0xFFFFFF);
        graphics2.drawString("\u6210\u957f\uff1a", n4, n7 += ab.b, 20);
        graphics2.drawString("" + au2.a.v() + "(" + au2.a.w() + ")", n5, n7, 17);
        graphics2.drawString("\u4eb2\u5bc6\uff1a", n4, n7 += ab.b, 20);
        graphics2.drawString("" + au2.a.d() / 100, n5, n7, 17);
        this.c(graphics, n2, n3);
        ab.a(graphics, nArray);
        this.B = (this.B + 1) % 20;
        if (this.m.length > 1) {
            int n11 = n3 + this.j - ag.o.length;
            if (this.n > 0) {
                graphics.drawImage(ba.i, n2 + ag.g.getWidth() + 4 - this.B / 5, n11, 36);
            }
            if (this.n + 1 <= 2) {
                ab.a(graphics, ba.i, 2, n2 + this.i - ag.g.getWidth() - 4 + this.B / 5, n11, 10);
            }
        }
        if (this.z != null && this.z.length > 1 && this.n == 0) {
            ab.a(graphics, ba.i, 5, n2 + this.i / 2, n3 + 4 - this.B / 5, 17);
            ab.a(graphics, ba.i, 6, n2 + this.i / 2, n3 + this.j - 4 + this.B / 5, 33);
        }
    }

    private void c(Graphics graphics, int n2, int n3) {
        int n4 = n3 + this.p;
        int n5 = n2 + this.o;
        Graphics graphics2 = graphics;
        Object object = this;
        int n6 = n5 + ((bn)object).i / 8;
        int n7 = n5 + ((bn)object).i * 3 / 8;
        int n8 = n5 + ((bn)object).i * 5 / 8;
        n5 += ((bn)object).i * 7 / 8;
        n4 = n4 + ((au)object).C + ((au)object).s.getHeight() / 2;
        graphics2.drawImage(((au)object).s, n6, n4, 3);
        ab.b(graphics2, ba.e, ((au)object).a.a, n7, n4, 3);
        graphics2.drawImage(((au)object).t, n8, n4, 3);
        ab.b(graphics2, ba.e, ((au)object).a.b, n5, n4, 3);
        graphics2.drawImage(((au)object).u, n6, n4 += ((au)object).s.getHeight() + ((au)object).C, 3);
        ab.b(graphics2, ba.e, ((au)object).a.e, n7, n4, 3);
        graphics2.drawImage(((au)object).v, n8, n4, 3);
        ab.b(graphics2, ba.e, ((au)object).a.f, n5, n4, 3);
        graphics2.drawImage(((au)object).w, n6, n4 += ((au)object).s.getHeight() + ((au)object).C, 3);
        ab.b(graphics2, ba.e, ((au)object).a.h, n7, n4, 3);
        graphics2.drawImage(((au)object).x, n8, n4, 3);
        ab.b(graphics2, ba.e, ((au)object).a.g, n5, n4, 3);
        for (int i2 = 0; i2 < this.m.length; ++i2) {
            object = this.m[i2];
            if (((n)object).b + ((n)object).d < 0 || ((n)object).b >= this.i) continue;
            ((n)object).a(graphics, n2 + ((n)object).b, n3 + ((n)object).c);
        }
    }

    public final void a() {
        this.m = new n[2];
        int n2 = this.j - A - ba.i.getHeight();
        int n3 = A + 2;
        this.o = 0;
        this.q = 0;
        this.p = A + 2;
        this.r = this.i / 8;
        this.C = (this.j - A - ba.i.getHeight() - (this.u == null ? 15 : this.u.getHeight()) * 3) / 4;
        n n4 = new af();
        new af().b = n4.f = this.i + 4;
        n4.c = n4.g = n3;
        n4.d = this.i - 8;
        n4.e = n2;
        n4.a = 2954256;
        n4.h = this.i / 8;
        this.m[0] = n4;
        n4 = new bw();
        new bw().b = n4.f = 2 * this.i + 4;
        n4.c = n4.g = n3;
        n4.d = this.i - 8;
        n4.e = n2;
        n4.h = this.i / 8;
        this.m[1] = n4;
    }

    private void b() {
        switch (this.n) {
            case 0: {
                this.d = this.a.F + "-\u5c5e\u6027";
                return;
            }
            case 1: {
                this.d = this.a.F + "-\u6280\u80fd";
                return;
            }
            case 2: {
                this.d = this.a.F + "-\u5143\u795e";
            }
        }
    }

    public final boolean a(int n2, int n3) {
        boolean bl2;
        au au2 = by2;
        boolean bl3 = true;
        for (int i2 = 0; i2 < au2.m.length; ++i2) {
            au2.m[i2].b();
            bl3 &= au2.m[i2].c();
        }
        if (au2.o != au2.q) {
            au2.o = au2.r <= 0 ? ab.c(au2.o, au2.q) : ab.a(au2.o, au2.q, au2.r);
            bl2 = false;
        } else {
            bl2 = true;
        }
        if (!(bl3 |= bl2)) {
            return false;
        }
        switch (n2) {
            case 50: {
                if (((au)((Object)by2)).n == 0) {
                    if (((au)((Object)by2)).z == null || ((au)((Object)by2)).z.length <= 1) break;
                    ((au)((Object)by2)).y = (((au)((Object)by2)).y - 1 + ((au)((Object)by2)).z.length) % ((au)((Object)by2)).z.length;
                    super.a(((au)((Object)by2)).z[((au)((Object)by2)).y]);
                    break;
                }
            }
            case 56: {
                if (((au)((Object)by2)).n == 0) {
                    if (((au)((Object)by2)).z == null || ((au)((Object)by2)).z.length <= 1) break;
                    ((au)((Object)by2)).y = (((au)((Object)by2)).y + 1 + ((au)((Object)by2)).z.length) % ((au)((Object)by2)).z.length;
                    super.a(((au)((Object)by2)).z[((au)((Object)by2)).y]);
                    break;
                }
                if (((au)((Object)by2)).n - 1 < 0 || ((au)((Object)by2)).n - 1 >= ((au)((Object)by2)).m.length) break;
                ((au)((Object)by2)).m[((au)((Object)by2)).n - 1].a(n2, n3);
                break;
            }
            case 52: {
                if (((au)((Object)by2)).n <= 0) break;
                ((au)((Object)by2)).n = (((au)((Object)by2)).n - 1 + 3) % 3;
                ((au)((Object)by2)).b();
                ((au)((Object)by2)).q += ((bn)((Object)by2)).i;
                for (n2 = 0; n2 < ((au)((Object)by2)).m.length; ++n2) {
                    ((au)((Object)by2)).m[n2].f += ((bn)((Object)by2)).i;
                }
                break;
            }
            case 54: {
                if (((au)((Object)by2)).n >= 2) break;
                ((au)((Object)by2)).n = (((au)((Object)by2)).n + 1 + 3) % 3;
                ((au)((Object)by2)).b();
                ((au)((Object)by2)).q -= ((bn)((Object)by2)).i;
                for (n2 = 0; n2 < ((au)((Object)by2)).m.length; ++n2) {
                    ((au)((Object)by2)).m[n2].f -= ((bn)((Object)by2)).i;
                }
                break;
            }
            case 53: {
                f f2;
                if (((au)((Object)by2)).n != 1 || (f2 = ((af)((au)((Object)by2)).m[0]).g()) == null) break;
                by by2 = (by)f2;
                new q(new h(by2.g, by2.a_())).d();
            }
        }
        return false;
    }

    public final void c() {
        ai ai2 = ai.a("/menu.pak");
        this.u = ai2.c("/atk.png");
        this.v = ai2.c("/def.png");
        this.s = ai2.c("/hp2.png");
        this.t = ai2.c("/mp2.png");
        this.x = ai2.c("/spd.png");
        this.w = ai2.c("/inte.png");
        this.a(this.a);
    }

    public final void d() {
        this.u = null;
        this.v = null;
        this.s = null;
        this.t = null;
        this.v = null;
        this.x = null;
        this.w = null;
    }

    private void a(ak ak2) {
        this.a = ak2;
        Object object = x.b(ak2.K);
        if (object != null) {
            this.b = ((x)object).a(0, false);
            this.c = this.b.k();
        } else {
            this.b = null;
        }
        object = ak2.q();
        af af2 = (af)this.m[0];
        af2.f();
        for (int i2 = 0; i2 < ((Vector)object).size(); ++i2) {
            by by2 = (by)((Vector)object).elementAt(i2);
            af2.a(by2);
        }
        if (ak2.m.c != null) {
            ((bw)this.m[1]).a(ak2.m.c.a_());
        } else {
            ((bw)this.m[1]).a("");
        }
        this.b();
    }
}

