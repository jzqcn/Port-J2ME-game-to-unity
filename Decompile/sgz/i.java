/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class i
extends n {
    public static int a = ab.b * 3;
    private int i = 0;
    private String j = null;
    private int k = 0;

    public i() {
        super(3);
    }

    public final void a(String string) {
        this.j = string;
        this.k = ab.a(string, this.d);
        v0.i = 0;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        ab.a(graphics, this.j, 0xFFFFFF, n3 + this.i, n2, n3, this.d, this.e, true);
    }

    private void d() {
        if (this.j == null) {
            return;
        }
        --this.i;
        if (this.i < -ab.b * this.k) {
            this.i = this.e;
        }
    }

    public final void a() {
        if (this.k * ab.b <= this.e) {
            return;
        }
        this.d();
    }

    public final void a(int n2, int n3) {
        switch (n3) {
            case 51: {
                this.d();
                return;
            }
            case 57: {
                if (this.j == null) break;
                ++this.i;
                if (this.i <= this.e + ab.b * this.k) break;
                this.i = -ab.b * this.k;
            }
        }
    }
}

