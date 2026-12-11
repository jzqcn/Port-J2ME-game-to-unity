/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class an
extends bn {
    private static int a = Math.max(100, ab.b * 5);
    private aq b = null;
    private int c = 0;
    private Image k = null;
    private ad l = null;
    private i m = new i();
    private int n = 0;
    private ad[] o = null;
    private int p = 0;

    public an(ad ad2, ad[] adArray) {
        super(ad2.f.b + "(\u7f16\u53f7" + ad2.e + ")");
        this.a(ad2);
        this.k = ab.b("/bg_pets.png");
        this.o = adArray;
    }

    private void a(ad ad2) {
        this.l = ad2;
        this.b = y.p.c(ad2.f) ? x.a(ad2.f.d, 0, -1, false) : x.a("a_unknow", 0, -1, false);
        if (this.b != null) {
            this.c = this.b.k();
        }
        this.m.a(ad2.f.g);
        if (this.l != null) {
            this.d = this.l.f.b + "(\u7f16\u53f7" + this.l.e + ")";
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n2, n3, this.i, this.j);
        int n4 = n3;
        int n5 = n2;
        Graphics graphics2 = graphics;
        an an2 = this;
        int[] nArray2 = ab.a(graphics2);
        graphics2.clipRect(n5, n4, 90, a);
        if (an2.k != null) {
            graphics2.drawImage(an2.k, n5 + 45, n4, 24);
            ab.a(graphics2, an2.k, 2, n5 + 45, n4, 20);
        } else {
            graphics2.setColor(26163);
            graphics2.fillRect(n5, n4, 90, a);
        }
        if (an2.b != null) {
            an2.b.a();
            an2.b.a(graphics2, n5 + 45, n4 + a / 2 + an2.c / 2);
        }
        ab.a(graphics2, nArray2);
        super.b(graphics, n2, n3);
        n4 = n3 + this.n;
        n5 = n2 + 90 + (this.i - 90) / 2;
        graphics2 = graphics;
        an2 = this;
        if (an2.l != null) {
            ab.a(graphics2, 0, 0x666666, 1, "\u9700\u8981\u795e\u517d", n5, n4, 17);
            ab.a(graphics2, 0, 0xFFFF00, 1, an2.l.b.b, n5, n4 += ab.b + 2, 17);
            ab.a(graphics2, 0, 0xFFFF00, 1, an2.l.d.b, n5, n4 += ab.b + 2, 17);
        }
        this.p = (this.p + 1) % 20;
        ab.a(graphics, ba.i, 5, n2 + this.i / 2, n3 + 4 + 4 - this.p / 5, 17);
        ab.a(graphics, ba.i, 6, n2 + this.i / 2, n3 + this.j - 8 - 4 + this.p / 5, 17);
        ab.a(graphics, nArray);
    }

    public final void a() {
        int n2 = a;
        this.c(n2);
        this.m.b = 0;
        this.m.c = n2 += bf.a;
        this.m.d = this.i;
        this.m.e = this.j - n2;
        this.a(this.m);
        this.m.a(this.l.f.g);
        this.n = (a - (ab.b + 2) * 3) / 2;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean a(int var1_1, int var2_4) {
        switch (var1_1) {
            case 50: {
                var1_2 = this;
                if (this.o != null && var1_2.l != null) ** GOTO lbl7
                v0 = null;
                ** GOTO lbl12
lbl7:
                // 2 sources

                for (var2_4 = 0; var2_4 < var1_2.o.length; ++var2_4) {
                    if (var1_2.l.e != var1_2.o[var2_4].e) continue;
                    v0 = var1_2.o[(var2_4 - 1 + var1_2.o.length) % var1_2.o.length];
                    ** GOTO lbl12
                }
                v0 = var1_2 = null;
lbl12:
                // 3 sources

                if (v0 == null) break;
                this.a((ad)var1_2);
                break;
            }
            case 56: {
                var1_3 = this;
                if (this.o != null && var1_3.l != null) ** GOTO lbl20
                v1 = null;
                ** GOTO lbl25
lbl20:
                // 2 sources

                for (var2_4 = 0; var2_4 < var1_3.o.length; ++var2_4) {
                    if (var1_3.l.e != var1_3.o[var2_4].e) continue;
                    v1 = var1_3.o[(var2_4 + 1) % var1_3.o.length];
                    ** GOTO lbl25
                }
                v1 = var1_3 = null;
lbl25:
                // 3 sources

                if (v1 == null) break;
                this.a((ad)var1_3);
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

