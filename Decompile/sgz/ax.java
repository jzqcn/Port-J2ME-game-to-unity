/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;

public final class ax
extends ag {
    private String f = null;
    private long p = -1L;
    private long q = 0L;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private int u = 0;

    public ax(String string, long l2) {
        int n2;
        long l3;
        this.n = 15916477;
        this.m = 0;
        this.h = ba.t.getWidth();
        ba.u.getHeight();
        this.u = ba.t.getWidth();
        v0.p = l3 = l2;
        this.f = string;
        int n3 = game.a.b - 60;
        int n4 = ab.f(string);
        if (n4 < n3) {
            n3 = n4;
        }
        n4 = (game.a.c - 30) / ab.b;
        this.s = ab.a(string, n3);
        if (this.s > n4) {
            n2 = n4 * ab.b;
            this.t = n4;
        } else {
            n2 = this.s * ab.b;
            this.t = this.s;
        }
        this.i = n3 + (this.h << 2);
        this.j = n2 + (ba.t.getHeight() << 1);
        this.c = (game.a.b - this.i) / 2;
        this.d = (game.a.c - this.j) / 2;
    }

    public ax(String string) {
        this(string, -1L);
    }

    public final void a() {
        super.a();
        this.q = System.currentTimeMillis();
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (!this.i()) {
            n2 = ba.t.getHeight() - ba.u.getHeight();
            int[] nArray = ab.a(graphics);
            graphics.clipRect(this.c, this.d + n2, this.i - 1, this.j - 1 - n2 * 2);
            int n4 = this.c + this.i / 2 - this.u / 2;
            int n5 = this.d + n2 + ba.u.getHeight();
            graphics.setColor(this.n);
            int n6 = this.u - ba.t.getWidth() - ba.w.getWidth();
            n2 = this.j - n2 * 2 - (ba.u.getHeight() << 1);
            if (n6 > 0) {
                graphics.fillRect(n4 + ba.t.getWidth(), n5, this.u - ba.t.getWidth() - ba.w.getWidth(), n2);
            }
            this.b(graphics, n4, this.d, this.u, this.j);
            ab.a(graphics, nArray);
            return;
        }
        int[] nArray = ab.a(graphics);
        graphics.clipRect(this.c, this.d, this.i - 1, this.j - 1);
        int n7 = ba.t.getHeight() - ba.u.getHeight();
        ax.a(graphics, n2, n3, this.i, this.j, this.n);
        n3 = this.d + n7 + ba.u.getHeight();
        ab.a(graphics, this.f, this.m, n3 - this.r * ab.b, n2 + 2 * this.h, n3, this.i - 4 * this.h, this.j - n7 * 2 - 2 * ba.u.getHeight(), true);
        ab.a(graphics, nArray);
    }

    protected final void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        ax.c(graphics, n2, n3, n4, n5);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        graphics.setColor(n6);
        n6 = ba.t.getHeight() - ba.u.getHeight();
        int n7 = n4 - ba.t.getWidth() - ba.w.getWidth();
        int n8 = n5 - n6 * 2 - (ba.u.getHeight() << 1);
        if (n7 > 0 && n8 > 0) {
            graphics.fillRect(n2 + ba.t.getWidth(), n3 + n6 + ba.u.getHeight(), n7, n8);
        }
        ax.c(graphics, n2, n3, n4, n5);
    }

    private static void c(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6 = ba.t.getHeight() - ba.u.getHeight();
        ab.c(graphics, ba.u, n2 + ba.t.getWidth(), n3 + n6, n4 - ba.t.getWidth() - ba.w.getWidth(), ba.u.getHeight());
        ab.a(graphics, ba.u, n2 + ba.t.getWidth(), n3 + n5 - n6 - ba.u.getHeight(), n4 - ba.t.getWidth() - ba.x.getWidth(), ba.u.getHeight(), 3);
        graphics.drawImage(ba.w, n2 + n4, n3 + n6, 24);
        ab.c(graphics, ba.y, n2 + n4 - ba.y.getWidth(), n3 + n6 + ba.w.getHeight(), ba.w.getWidth(), n5 - n6 * 2 - ba.w.getHeight() - ba.x.getHeight());
        graphics.drawImage(ba.x, n2 + n4, n3 + n5 - n6, 40);
        graphics.drawImage(ba.t, n2, n3, 20);
        ab.a(graphics, ba.t, 3, n2, n3 + n5, 36);
        ab.c(graphics, ba.v, n2, n3 + ba.t.getHeight(), ba.v.getWidth(), n5 - 2 * ba.t.getHeight());
    }

    private boolean i() {
        return this.u == this.i;
    }

    public final boolean a(int n2, int n3) {
        if (!this.i()) {
            v0.u = ab.c(this.u, this.i);
            return false;
        }
        if (n2 != 0 || n3 == 48) {
            if (this.r + this.t >= this.s) {
                return true;
            }
            ++this.r;
            return false;
        }
        return this.p != -1L && this.q + this.p < System.currentTimeMillis();
    }
}

