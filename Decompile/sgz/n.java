/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public abstract class n {
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    private int a = 0;

    public n(int n2) {
    }

    public final void b() {
        if (this.b != this.f) {
            this.b = this.h <= 0 ? ab.c(this.b, this.f) : ab.a(this.b, this.f, this.h);
        }
        if (this.c != this.g) {
            this.c = ab.c(this.c, this.g);
        }
    }

    public final boolean c() {
        return this.b == this.f && this.c == this.g;
    }

    public abstract void a(Graphics var1, int var2, int var3);

    public abstract void a(int var1, int var2);
}

