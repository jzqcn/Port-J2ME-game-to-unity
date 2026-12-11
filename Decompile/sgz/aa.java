/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;

public final class aa
extends bn {
    private af b = new af();
    private i c = new i();
    public boolean a = true;
    private int k = 0;

    public aa(int[] nArray) {
        super("\u8d2d\u4e70");
        if (nArray != null) {
            bl bl2 = ba.d(741);
            f f2 = new as(bl2, 1);
            f2 = new bi((as)f2, 0);
            this.b.a(f2);
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                bl2 = ba.d(nArray[i2]);
                if (bl2 == null) continue;
                f2 = new as(bl2, 1);
                f2 = new bi((as)f2, bl2.i);
                this.b.a(f2);
            }
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.k = (this.k + 1) % 20;
        graphics.setColor(16770123);
        graphics.drawString("\u62e5\u6709\u91d1\u94b1:" + y.p.o, n2 + this.i / 2, n3 + 4, 17);
        super.b(graphics, n2, n3);
    }

    public final void a() {
        int n2 = 4 + ab.b;
        this.c(n2);
        this.b.b = 4;
        this.b.c = n2 += bf.a;
        this.b.d = this.i - 8;
        this.b.e = this.j - n2 - i.a - bf.a;
        this.a(this.b);
        this.c(n2 += this.b.e);
        this.c.b = 4;
        this.c.c = n2 += bf.a;
        this.c.d = this.i - 8;
        this.c.e = i.a;
        this.e();
        this.a(this.c);
    }

    private bi b() {
        f f2 = ((aa)((Object)f2)).b.g();
        if (f2 != null) {
            return (bi)f2;
        }
        return null;
    }

    private void e() {
        bi bi2 = this.b();
        if (bi2 == null) {
            this.c.a(null);
            return;
        }
        this.c.a(bi2.a.a.a_());
    }

    public final boolean a(int n2, int n3) {
        this.c.a();
        block0 : switch (n2) {
            case 50: {
                this.b.a();
                this.e();
                break;
            }
            case 56: {
                this.b.d();
                this.e();
                break;
            }
            case 53: {
                bi bi2 = this.b();
                if (bi2 == null) break;
                if (bi2.a.a.e == 741) {
                    bh.a(this.a ? 6 : 2);
                    break;
                }
                bl bl2 = bi2.a.a;
                int n4 = (ab.b + 2) * 3 + 8;
                int n5 = this.f.c + (this.f.i - 100) / 2;
                int n6 = this.f.d + (this.f.j - n4) / 2;
                Graphics graphics = game.a.j;
                int n7 = 0;
                int n8 = 0;
                int n9 = 0;
                while (true) {
                    n9 = (n9 + 1) % 20;
                    long l2 = System.currentTimeMillis();
                    int n10 = game.a.a();
                    switch (n10) {
                        case -7: {
                            break block0;
                        }
                        case 52: {
                            if (--n7 < 0) {
                                n7 = 0;
                            }
                            n8 = n7 * bi2.b;
                            break;
                        }
                        case 54: {
                            if (++n7 > 99) {
                                n7 = 99;
                            }
                            n8 = n7 * bi2.b;
                            break;
                        }
                        case 53: {
                            boolean bl3;
                            int n11 = n8;
                            int n12 = n7;
                            bi bi3 = bi2;
                            Object object = this;
                            if (n12 == 0) {
                                bl3 = false;
                            } else if (n11 > y.p.o) {
                                new ax("\u91d1\u94b1\u4e0d\u591f", 2000L).d();
                                bh.a(((aa)object).a ? 6 : 2);
                                bl3 = false;
                            } else {
                                object = bi3.a.a;
                                int n13 = y.p.a((bl)object, n12);
                                if (n13 < 0) {
                                    new ax(y.c(n13), 2000L).d();
                                    bl3 = false;
                                } else {
                                    y.p.a(-n11);
                                    new ax("\u8d2d\u4e70\u6210\u529f", 2000L).d();
                                    bl3 = true;
                                }
                            }
                            if (bl3) break block0;
                        }
                    }
                    n10 = n6 + 4;
                    graphics.setColor(9666913);
                    graphics.fillRect(n5, n10, 100, (ab.b << 1) + 4);
                    ab.a(graphics, 0, 0xFFFFFF, bl2.g, n5 + 50, n10, 17);
                    ab.a(graphics, 3218182, 16769131, n8 + " " + "\u94b1", n5 + 50, n10 += ab.b + 2, 17);
                    graphics.setColor(12955798);
                    graphics.fillRect(n5, n10 += ab.b + 2, 100, ab.b + 2);
                    ab.b(graphics, ba.e, n7, n5 + 50, n10 += ab.b / 2 + 1, 3);
                    ab.a(graphics, ba.i, 0, n5 + 4 + 5 - n9 / 4, n10, 6);
                    ab.a(graphics, ba.i, 2, n5 + 100 - 4 - 5 + n9 / 4, n10, 10);
                    ag.a(graphics, ag.o, n5, n6, 100, n4);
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

