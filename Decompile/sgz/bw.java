/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class bw
extends n {
    private int i = 0;
    public int a = 0xFFFFFF;
    private String j = null;
    private int k = 0;

    public bw() {
        super(1);
    }

    public final void a(String string) {
        this.j = string;
        this.k = ab.a(string, this.d - 6);
    }

    public final void a() {
        if (this.i > 0) {
            --this.i;
        }
    }

    public final void d() {
        if (this.j == null) {
            return;
        }
        int n2 = this.e / ab.b;
        if (this.i + n2 < this.k) {
            ++this.i;
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.j == null) {
            return;
        }
        int n4 = this.e / ab.b;
        if (n4 == 0) {
            return;
        }
        boolean bl2 = n4 < this.k;
        ab.a(graphics, this.j, this.a, n3 - this.i * ab.b, n2, n3, this.d - 6, this.e, true);
        if (bl2) {
            ab.a(graphics, this.k, this.i, n4, n2 + this.d - 6, n3, this.e);
        }
    }

    public final void a(int n2, int n3) {
        switch (n3) {
            case 50: {
                this.a();
                return;
            }
            case 56: {
                this.d();
            }
        }
    }
}

