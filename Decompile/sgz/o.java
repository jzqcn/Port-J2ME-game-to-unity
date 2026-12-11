/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;

public final class o
extends bn {
    private af a = new af();
    private i b = new i();
    private int c = 0;

    public o() {
        super("\u5356\u51fa");
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.c = (this.c + 1) % 20;
        graphics.setColor(16770123);
        graphics.drawString("\u62e5\u6709\u91d1\u94b1:" + y.p.o, n2 + this.i / 2, n3 + 4, 17);
        super.b(graphics, n2, n3);
    }

    public final void a() {
        int n2 = 4 + ab.b;
        this.c(n2);
        this.a.b = 4;
        this.a.c = n2 += bf.a;
        this.a.d = this.i - 8;
        this.a.e = this.j - n2 - i.a - bf.a;
        this.b();
        this.a(this.a);
        this.c(n2 += this.a.e);
        this.b.b = 4;
        this.b.c = n2 += bf.a;
        this.b.d = this.i - 8;
        this.b.e = i.a;
        this.f();
        this.a(this.b);
    }

    private void b() {
        this.a.f();
        for (int i2 = 0; i2 < y.p.k.length; ++i2) {
            f f2 = y.p.k[i2];
            if (f2 == null || f2.a.f == 4) continue;
            f2 = new bi((as)f2, f2.a.i / 2);
            this.a.a(f2);
        }
        this.a.h();
    }

    private bi e() {
        f f2 = ((o)((Object)f2)).a.g();
        if (f2 == null) {
            return null;
        }
        return (bi)f2;
    }

    private void f() {
        bi bi2 = this.e();
        if (bi2 == null) {
            this.b.a(null);
            return;
        }
        this.b.a(bi2.a.a.a_());
    }

    public final boolean a(int n2, int n3) {
        this.b.a();
        block0 : switch (n2) {
            case 50: {
                this.a.a();
                this.f();
                break;
            }
            case 56: {
                this.a.d();
                this.f();
                break;
            }
            case 53: {
                bi bi2 = this.e();
                if (bi2 == null) break;
                n3 = (ab.b + 2) * 3 + 8;
                int n4 = this.f.c + (this.f.i - 100) / 2;
                int n5 = this.f.d + (this.f.j - n3) / 2;
                Graphics graphics = game.a.j;
                int n6 = 0;
                int n7 = 0;
                int n8 = 0;
                while (true) {
                    n8 = (n8 + 1) % 20;
                    long l2 = System.currentTimeMillis();
                    int n9 = game.a.a();
                    switch (n9) {
                        case -7: {
                            break block0;
                        }
                        case 52: {
                            if (--n6 < 0) {
                                n6 = 0;
                            }
                            n7 = n6 * bi2.b;
                            break;
                        }
                        case 54: {
                            if (++n6 > bi2.a.b) {
                                n6 = bi2.a.b;
                            }
                            n7 = n6 * bi2.b;
                            break;
                        }
                        case 53: {
                            boolean bl2;
                            int n10 = n7;
                            int n11 = n6;
                            bi bi3 = bi2;
                            o o2 = this;
                            if (n11 == 0) {
                                bl2 = false;
                            } else if ((n11 = y.p.b(bi3.a.a, n11)) < 0) {
                                new ax(y.c(n11), 2000L).d();
                                bl2 = false;
                            } else {
                                y.p.a(n10);
                                new ax("\u5356\u51fa\u6210\u529f", 2000L).d();
                                if (bi3.a.b <= 0) {
                                    o2.b();
                                }
                                bl2 = true;
                            }
                            if (bl2) break block0;
                        }
                    }
                    n9 = n5 + 4;
                    graphics.setColor(9666913);
                    graphics.fillRect(n4, n9, 100, (ab.b << 1) + 4);
                    ab.a(graphics, 0, 0xFFFFFF, bi2.a.a.g, n4 + 50, n9, 17);
                    ab.a(graphics, 3218182, 16769131, n7 + " " + "\u94b1", n4 + 50, n9 += ab.b + 2, 17);
                    graphics.setColor(12955798);
                    graphics.fillRect(n4, n9 += ab.b + 2, 100, ab.b + 2);
                    ab.b(graphics, ba.e, n6, n4 + 50, n9 += ab.b / 2 + 1, 3);
                    ab.a(graphics, ba.i, 0, n4 + 4 + 5 - n8 / 4, n9, 6);
                    ab.a(graphics, ba.i, 2, n4 + 100 - 4 - 5 + n8 / 4, n9, 10);
                    ag.a(graphics, ag.o, n4, n5, 100, n3);
                    game.a.a.flushGraphics();
                    l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
                    ab.a(l2);
                }
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }
}

