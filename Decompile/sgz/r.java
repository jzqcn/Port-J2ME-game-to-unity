/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class r
extends bn {
    private af a = new af();
    private int b = 0;
    private int c = 0;
    private static final String[] k = new String[]{"1\u661f", "2\u661f", "3\u661f"};

    public r() {
        super("\u5408\u6210\u914d\u65b9");
    }

    public final void a() {
        int n2 = ab.b + 4;
        this.c(n2);
        this.a.b = 4;
        this.a.c = n2 += bf.a;
        this.a.d = this.i - 8;
        this.a.e = this.j - n2 - 4;
        this.b();
        this.a(this.a);
        this.c = (this.i - 8) / k.length;
    }

    private void b() {
        this.a.f();
        this.a.i();
        ad[][] adArray = ba.f();
        if (adArray == null) {
            return;
        }
        ad[] adArray2 = null;
        if (k[this.b].equals("1\u661f") && y.p.i(1)) {
            adArray2 = adArray[0];
        } else if (k[this.b].equals("2\u661f") && adArray.length >= 2 && y.p.i(2)) {
            adArray2 = adArray[1];
        } else if (adArray.length >= 3 && y.p.i(3)) {
            adArray2 = adArray[2];
        }
        if (adArray2 == null) {
            return;
        }
        for (int i2 = 0; i2 < adArray2.length; ++i2) {
            this.a.a(adArray2[i2]);
        }
    }

    private void e() {
        if (k[this.b].equals("1\u661f")) {
            if (y.p.i(1)) {
                this.d = "1\u661f\u5408\u6210\u914d\u65b9";
                return;
            }
            this.d = "\u914d\u65b9\u672a\u5f00\u542f";
            return;
        }
        if (k[this.b].equals("2\u661f")) {
            if (y.p.i(2)) {
                this.d = "2\u661f\u5408\u6210\u914d\u65b9";
                return;
            }
            this.d = "\u914d\u65b9\u672a\u5f00\u542f";
            return;
        }
        if (k[this.b].equals("3\u661f")) {
            if (y.p.i(3)) {
                this.d = "3\u661f\u5408\u6210\u914d\u65b9";
                return;
            }
            this.d = "\u914d\u65b9\u672a\u5f00\u542f";
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        graphics.setColor(2455690);
        graphics.fillRect(n2, n3, this.i, this.j);
        graphics.setColor(9727058);
        graphics.fillRect(n2, n3 + this.j - ag.o.length, this.i, ag.o.length);
        int n4 = 0;
        int n5 = n2 + 4;
        while (n4 < k.length) {
            if (n4 != this.b) {
                graphics.setColor(139045);
                graphics.drawString(k[n4], n5 + this.c / 2, n3 + 4, 17);
            }
            ++n4;
            n5 += this.c;
        }
        graphics.setColor(73513);
        graphics.fillRect(n2 + 4 + this.c * this.b, n3 + 4, this.c, ab.b);
        graphics.setColor(16375177);
        graphics.drawString(k[this.b], n2 + 4 + this.c * this.b + this.c / 2, n3 + 4, 17);
        super.b(graphics, n2, n3);
    }

    public final boolean a(int n2, int n3) {
        switch (n2) {
            case 50: {
                ((r)object2).a.a();
                break;
            }
            case 56: {
                ((r)object2).a.d();
                break;
            }
            case 52: {
                ((r)object2).b = (((r)object2).b - 1 + k.length) % k.length;
                ((r)object2).b();
                ((r)object2).e();
                break;
            }
            case 54: {
                ((r)object2).b = (((r)object2).b + 1 + k.length) % k.length;
                ((r)object2).b();
                ((r)object2).e();
                break;
            }
            case 53: {
                Object object = object2;
                object = ((r)object2).a.g();
                if ((object = object == null ? null : (ad)object) == null) break;
                Object object2 = new an((ad)object, ba.g(((r)object2).b));
                object2 = new q((bn)object2);
                ((j)object2).d();
            }
        }
        return false;
    }

    public final void c() {
        this.b();
        this.e();
    }

    public final void d() {
    }
}

