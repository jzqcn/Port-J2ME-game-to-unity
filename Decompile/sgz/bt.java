/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class bt
extends bn {
    private ak a = null;
    private ak b = null;
    private int c = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = 0;
    private int o = 0;
    private static String[] p = new String[]{"\u9009\u62e9\u795e\u517d", "\u79fb\u9664\u795e\u517d", "\u8fd4\u56de"};
    private static String[] q = new String[]{"\u9009\u62e9", "\u8be6\u7ec6", "\u8fd4\u56de"};

    public bt() {
        super("\u5408\u6210");
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int n4 = n2 + this.c;
        int n5 = n3 + this.k;
        bt.a(graphics, this.a, n4, n5, this.o == 0);
        ab.c(graphics, ba.e, n4 + 75 + this.l, n5 + 37, 6);
        n4 = n2 + this.c + 75 + (this.l << 1) + ba.f;
        bt.a(graphics, this.b, n4, n5, this.o == 1);
        n4 = n2 + this.m;
        n5 = n3 + this.n;
        bt.a(graphics, "\u9884\u89c8", n4, n5, this.o == 2);
        n4 = n2 + (this.m << 1) + 80;
        n5 = n3 + this.n;
        bt.a(graphics, "\u5408\u6210", n4, n5, this.o == 3);
    }

    public final void a() {
        this.c = this.l = (this.i - 150 - ba.f) / 4;
        this.k = (this.j - 75 - 30) / 3;
        this.m = (this.i - 160) / 3;
        this.n = this.k + 75 + this.k;
    }

    public final boolean a(int n2, int n3) {
        Object object = bt2;
        if (((bt)object).a != null) {
            ((bt)object).a.f();
        }
        if (((bt)object).b != null) {
            ((bt)object).b.f();
        }
        switch (n2) {
            case 50: {
                bt2.o = (bt2.o - 2 + 4) % 4;
                break;
            }
            case 56: {
                bt2.o = (bt2.o + 2 + 4) % 4;
                break;
            }
            case 52: {
                bt2.o = (bt2.o - 1 + 4) % 4;
                break;
            }
            case 54: {
                bt2.o = (bt2.o + 1 + 4) % 4;
                break;
            }
            case 53: {
                bt bt2;
                object = bt2;
                if (((bt)object).o == 0 || ((bt)object).o == 1) {
                    bt2 = object;
                    Object object2 = new bg(p, true);
                    ((j)object2).d();
                    if (((ag)object2).h() == 1) break;
                    object = ((bg)object2).i();
                    if (((String)object).equals("\u79fb\u9664\u795e\u517d")) {
                        switch (bt2.o) {
                            case 0: {
                                bt2.a = null;
                                break;
                            }
                            case 1: {
                                bt2.b = null;
                            }
                        }
                        break;
                    }
                    if (!((String)object).equals("\u9009\u62e9\u795e\u517d")) break;
                    object2 = y.a(y.p.i, new ak[]{bt2.a, bt2.b});
                    object2 = new a((ak[])object2);
                    object = new q((bn)object2);
                    ((q)object).a();
                    Graphics graphics = game.a.j;
                    block19: while (true) {
                        int n4 = game.a.a();
                        switch (n4) {
                            case -7: {
                                break block19;
                            }
                            case 53: {
                                Object object3 = ((a)object2).b();
                                if (object3 == null) break;
                                Object object4 = new bg(q, true);
                                ((j)object4).d();
                                if (((ag)object4).h() == 1) break;
                                if (((String)(object4 = ((bg)object4).i())).equals("\u9009\u62e9")) {
                                    ((aw)object3).e();
                                    switch (bt2.o) {
                                        case 0: {
                                            bt2.a = object3;
                                            bt2.a.l(0);
                                            break;
                                        }
                                        case 1: {
                                            bt2.b = object3;
                                            bt2.b.l(0);
                                        }
                                    }
                                    break block19;
                                }
                                if (!((String)object4).equals("\u8be6\u7ec6")) break;
                                object3 = new au((ak)object3);
                                object3 = new q((bn)object3);
                                ((j)object3).d();
                                break;
                            }
                            default: {
                                ((q)object).a(n4, n4);
                            }
                        }
                        ((j)object).a(graphics);
                        game.a.a.flushGraphics();
                        ab.a(30L);
                    }
                    ((q)object).b();
                    break;
                }
                if (((bt)object).o == 3) {
                    bt2 = object;
                    if (bt2.a == null || bt2.b == null) {
                        new ax("\u8bf7\u5148\u9009\u62e9\u8981\u5408\u6210\u7684\u795e\u517d", 2000L).d();
                        break;
                    }
                    ak ak2 = ba.a(bt2.a, bt2.b);
                    if (ak2 == null) {
                        new ax("#0000cc" + bt2.a.F + "#\u65e0\u6cd5\u4e0e#00cc00" + bt2.b.F + "#\u5408\u6210!", 2000L).d();
                        break;
                    }
                    if (!bg.a("\u5408\u6210\u795e\u517d\u9700\u8981\u6d88\u8017\u4e00\u4e2a\u5408\u6210\u77f3.", true)) break;
                    int n5 = y.p.f(740);
                    if (n5 <= 0) {
                        new ax("\u5408\u6210\u77f3\u4e0d\u8db3!").d();
                        bh.a(1);
                        break;
                    }
                    y.p.d(740, 1);
                    y.p.b(bt2.a);
                    y.p.b(bt2.b);
                    bt2.a.C();
                    bt2.b.C();
                    y.p.a(ak2);
                    ak2.e();
                    ak2.l(0);
                    bt.a(game.a.j, ak2, bt2.f.c + (bt2.i - 75) / 2, bt2.f.d + (bt2.j - 75) / 2, true);
                    game.a.a.flushGraphics();
                    game.a.b();
                    while (game.a.a() != 53) {
                        ab.a(30L);
                    }
                    ak2.C();
                    new ax(bt2.a.F + " \u4e0e " + bt2.b.F + " \u5408\u6210\u4e3a " + ak2.F + "\u4e86").d();
                    bt2.a = null;
                    bt2.b = null;
                    break;
                }
                if (((bt)object).o != 2) break;
                bt2 = object;
                if (bt2.a == null || bt2.b == null) {
                    new ax("\u8bf7\u5148\u9009\u62e9\u8981\u5408\u6210\u7684\u795e\u517d", 2000L).d();
                    break;
                }
                object = ba.a(bt2.a, bt2.b);
                if (object == null) {
                    new ax("#0000cc" + bt2.a.F + "#\u65e0\u6cd5\u4e0e#00cc00" + bt2.b.F + "#\u5408\u6210!", 2000L).d();
                    break;
                }
                ((aw)object).e();
                ((aw)object).l(0);
                au au2 = new au((ak)object);
                q q2 = new q(au2);
                q2.d();
            }
        }
        return false;
    }

    private static void a(Graphics graphics, String string, int n2, int n3, boolean bl2) {
        graphics.setColor(0);
        graphics.fillRoundRect(n2 + 2, n3 + 2, 80, 30, 10, 10);
        if (bl2) {
            graphics.setColor(0xFFCC00);
        } else {
            graphics.setColor(73513);
        }
        graphics.fillRoundRect(n2, n3, 80, 30, 10, 10);
        ab.a(graphics, 0, 0xFFFFFF, string, n2 + 40, n3 + 15 - ab.b / 2, 17);
    }

    private static void a(Graphics graphics, ak ak2, int n2, int n3, boolean bl2) {
        graphics.setColor(0);
        graphics.fillRect(n2 + 2, n3 + 2, 75, 75);
        if (bl2) {
            graphics.setColor(0xFFCC00);
        } else {
            graphics.setColor(73513);
        }
        graphics.fillRect(n2, n3, 75, 75);
        if (ak2 != null && ak2.G() != null) {
            ak2.G().a(graphics, n2 + 37, n3 + 37 + ak2.E / 2);
        }
    }

    public final void c() {
    }

    public final void d() {
    }
}

