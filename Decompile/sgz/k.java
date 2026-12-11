/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class k
extends ag {
    private static int f = 4;
    private String p = null;
    private Image q = null;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    private String[] w = null;

    public k(String object, String string, Image image, int n2) {
        if (object != null) {
            this.p = object;
            this.s = ab.a.stringWidth((String)object) + 4;
        }
        this.q = image;
        this.r = n2;
        object = this;
        this.i = game.a.b - 8;
        ((j)object).c = (game.a.b - ((ag)object).i) / 2;
        ((ag)object).j = ab.b * f + 8;
        ((j)object).d = game.a.c - ((ag)object).j - 1;
        this.w = ab.b(string, ab.a, this.i - 8);
        this.n = 16770759;
    }

    public final boolean a(int n2, int n3) {
        k k2 = this;
        int n4 = Math.min(k2.t + f - 1, k2.w.length - 1);
        if (!(k2.u == n4 && k2.v >= k2.w[n4].length())) {
            block12: {
                if (n2 == 53) {
                    this.u = n2 = Math.min(this.t + f - 1, this.w.length - 1);
                    this.v = this.w[n2].length() - 1;
                    return false;
                }
                k2 = this;
                if (k2.u < k2.w.length) {
                    if (k2.v >= k2.w[k2.u].length()) {
                        ++k2.u;
                        k2.v = 0;
                    } else {
                        ++k2.v;
                        if (k2.v < k2.w[k2.u].length()) {
                            char c2 = k2.w[k2.u].charAt(k2.v);
                            n4 = c2;
                            if (c2 == '#') {
                                ++k2.v;
                                if (k2.v + 6 < k2.w[k2.u].length()) {
                                    for (n2 = 0; n2 < 6; ++n2) {
                                        char c3 = k2.w[k2.u].charAt(k2.v + n2);
                                        if (c3 >= '0' && c3 <= 'f') {
                                            continue;
                                        }
                                        break block12;
                                    }
                                    k2.v += 5;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (n2 != 0 || n3 == 48) {
            k2 = this;
            if (k2.t + f > k2.w.length - 1) {
                return true;
            }
            k2.t += f;
            k k3 = k2;
            k2.v = 0;
            k3.u = k3.t;
            return false;
        }
        return false;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.b(graphics, this.c, this.d);
        int[] nArray = ab.a(graphics);
        graphics.clipRect(this.c, this.d, this.i, this.j);
        Graphics graphics2 = graphics;
        k k2 = this;
        int n4 = k2.c + 4;
        int n5 = k2.i - 8;
        int n6 = Math.min(k2.t + f - 1, k2.w.length - 1);
        n6 = Math.min(k2.u, n6);
        int n7 = k2.d + 4;
        graphics2.setColor(0);
        int n8 = k2.t;
        while (n8 < n6) {
            ab.a(graphics2, k2.w[n8], 0, n7, n4, n7, n5, ab.b, false);
            ++n8;
            n7 += ab.b;
        }
        ab.a(graphics2, k2.w[n6], 0, k2.v, 0, n7, n4, n7, n5, ab.b, false);
        ab.a(graphics, nArray);
        if (this.q != null) {
            graphics2 = graphics;
            k2 = this;
            if ((k2.r & 4) != 0) {
                ab.a(graphics2, k2.q, 2, k2.c, k2.d, 36);
            } else {
                graphics2.drawImage(k2.q, k2.c + k2.i, k2.d, 40);
            }
        }
        graphics2 = graphics;
        k2 = this;
        if (k2.p != null) {
            if ((k2.r & 4) != 0) {
                k2.a(graphics2, k2.c, k2.d, 36);
                ab.a(graphics2, ba.A, 2, k2.c + k2.s, k2.d, 36);
                return;
            }
            k2.a(graphics2, k2.c + k2.i, k2.d, 40);
            graphics2.drawImage(ba.A, k2.c + k2.i - k2.s, k2.d, 40);
        }
    }

    private void a(Graphics graphics, int n2, int n3, int n4) {
        ab.a(graphics, 6376761, 16776624, 2, this.p, n2, n3, n4);
    }

    public final void b() {
        super.b();
        this.q = null;
    }

    public final void a() {
        super.a();
        game.a.b();
    }
}

