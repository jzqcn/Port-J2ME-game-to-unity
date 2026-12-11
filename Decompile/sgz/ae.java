/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class ae
extends bn {
    private at a = new at();
    private i b = null;
    private static int c = 2 * ab.b;
    private String[] k = null;
    private String[] l = null;

    public ae(String string, String[] stringArray, String[] stringArray2) {
        super(string);
        if (stringArray == null) {
            throw new NullPointerException("choices == null!");
        }
        this.k = stringArray;
        this.l = stringArray2;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.l == null) {
            graphics.setColor(2455690);
            graphics.fillRect(n2, n3, this.i, this.j);
        } else {
            graphics.setColor(2455690);
            graphics.fillRect(n2, n3, this.i, this.j - c);
            graphics.setColor(9727058);
            graphics.fillRect(n2, n3 + this.j - c - ag.o.length, this.i, c + ag.o.length);
        }
        super.b(graphics, n2, n3);
    }

    public final void a() {
        this.a.b = 4;
        this.a.c = 4;
        this.a.d = this.i - 2 * this.a.b;
        this.a.e = this.j - 8 - (this.l == null ? 0 : c + bf.a);
        this.f();
        this.a(this.a);
        if (this.l == null) {
            return;
        }
        int n2 = 4 + this.a.e;
        this.c(n2);
        this.b = new i();
        this.b.b = 4;
        this.b.c = n2 += bf.a;
        this.b.d = this.i - 8;
        this.b.e = this.j - n2 - 4;
        this.a(this.b);
        this.e();
    }

    private void e() {
        int n2 = this.a.e();
        if (this.l == null || n2 < 0 || n2 >= this.l.length) {
            return;
        }
        this.b.a(this.l[n2]);
    }

    public final boolean a(int n2, int n3) {
        if (this.b != null) {
            this.b.a();
        }
        switch (n2) {
            case 50: {
                this.a.a();
                this.e();
                break;
            }
            case 56: {
                this.a.d();
                this.e();
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }

    public final int b() {
        return this.a.e();
    }

    private void f() {
        this.a.f();
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            this.a.a(this.k[i2], null);
        }
        this.a.h();
    }

    public final void a(String[] stringArray, String[] stringArray2) {
        if (stringArray == null) {
            throw new NullPointerException();
        }
        this.k = stringArray;
        this.l = stringArray2;
        this.f();
        this.e();
    }
}

