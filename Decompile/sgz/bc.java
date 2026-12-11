/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class bc
extends bn {
    private af a = new af();
    private static int b = 0;
    private i c = new i();
    private static int k = ab.b * 3;
    private int l = 0;
    private int m = 0;
    private static final String[] n = new String[]{"\u6062\u590d", "\u6355\u6349", "\u7279\u6b8a", "\u5fbd\u7ae0"};
    private Image o = ab.b("/item.png");
    private int p = 0;
    private static String[] q = new String[]{"\u4f7f\u7528", "\u4e22\u5f03", "\u8fd4\u56de"};
    private static String[] r = new String[]{"\u8fd4\u56de", "\u4e22\u5f03"};
    private static String[] s = new String[]{"\u8fd4\u56de", "\u88c5\u5907"};

    public bc() {
        super(ab.b("/menu_item.png"));
        b = this.o.getHeight() + ab.b / 2;
    }

    public final void a() {
        int n2 = b + 4;
        this.c(n2);
        this.a.b = 4;
        this.a.c = n2 += bf.a;
        this.a.d = this.i - 8;
        this.a.e = this.j - n2 - 4 - k - bf.a;
        this.b();
        this.a(this.a);
        this.c(n2 += this.a.e);
        this.c.b = 4;
        this.c.c = n2 += bf.a;
        this.c.d = this.i - 8;
        this.c.e = k;
        this.a(this.c);
        this.g();
        this.m = (this.i - 8) / n.length;
    }

    private void b() {
        this.a.f();
        this.a.i();
        Vector vector = null;
        if (n[this.l].equals("\u6062\u590d")) {
            vector = y.p.e(1);
        } else if (n[this.l].equals("\u6355\u6349")) {
            vector = y.p.e(2);
        } else if (n[this.l].equals("\u7279\u6b8a")) {
            vector = y.p.e(4);
        } else if (n[this.l].equals("\u5fbd\u7ae0")) {
            vector = y.p.e(6);
        }
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            as as2 = (as)vector.elementAt(i2);
            this.a.a(as2);
        }
        this.g();
    }

    public final void a(Graphics graphics, int n2, int n3) {
        graphics.setColor(2455690);
        graphics.fillRect(n2, n3, this.i, this.j - this.c.e);
        graphics.setColor(9727058);
        graphics.fillRect(n2, n3 + this.j - this.c.e - ag.o.length, this.i, this.c.e + ag.o.length);
        int n4 = n3;
        int n5 = n2;
        Graphics graphics2 = graphics;
        bc bc2 = this;
        this.p = (bc2.p + 1) % 20;
        int n6 = bc2.o.getWidth() / n.length;
        n4 += 4;
        int n7 = 0;
        int n8 = n5 + 4 + bc2.m / 2;
        while (n7 < n.length) {
            ab.a(graphics2, bc2.o, n7 * n6, 0, n6, bc2.o.getHeight(), 0, n8, n4, 17);
            if (n7 == bc2.l) {
                ab.a(graphics2, 6376761, 16776624, n[n7], n8, n4 + b, 33);
            }
            ++n7;
            n8 += bc2.m;
        }
        ab.a(graphics2, ba.o, 0, n5 + 5 - bc2.p / 4, n4 + b, 36);
        ab.a(graphics2, ba.o, 2, n5 + bc2.i - 5 + bc2.p / 4, n4 + b, 40);
        super.b(graphics, n2, n3);
    }

    public final boolean a(int n2, int n3) {
        this.c.a();
        switch (n2) {
            case 50: {
                this.a.a();
                this.g();
                break;
            }
            case 56: {
                this.a.d();
                this.g();
                break;
            }
            case 52: {
                this.l = (this.l - 1 + n.length) % n.length;
                this.b();
                break;
            }
            case 54: {
                this.l = (this.l + 1 + n.length) % n.length;
                this.b();
                break;
            }
            case 53: {
                Object object;
                if (this.a.e() == 0) break;
                if (n[this.l].equals("\u6062\u590d")) {
                    object = new bg(q, 4, 1, true);
                } else {
                    if (n[this.l].equals("\u7279\u6b8a")) break;
                    object = n[this.l].equals("\u5fbd\u7ae0") ? new bg(s, 4, 1, true) : new bg(r, 4, 1, true);
                }
                ((j)object).d();
                if (((ag)object).h() != 0) break;
                if (((String)(object = ((bg)object).i())).equals("\u4f7f\u7528")) {
                    Object object2;
                    object = this.f();
                    if (object == null) break;
                    if (((bd)((as)object).a).a == 2) {
                        object2 = new bg(new String[]{"\u5168\u90e8"}, 4, 1, true);
                    } else {
                        String[] stringArray = new String[y.p.i.length];
                        int n4 = 0;
                        while (n4 < stringArray.length) {
                            ak ak2 = y.p.i[n4];
                            stringArray[n4] = ak2.F + "\n";
                            int n5 = n4;
                            stringArray[n5] = stringArray[n5] + "\u751f\u547d:" + ak2.p() + "/" + ak2.c + "\n";
                            int n6 = n4++;
                            stringArray[n6] = stringArray[n6] + "\u5185\u529b:" + ak2.k() + "/" + ak2.d;
                        }
                        object2 = new bg(stringArray, 4, 1, true);
                    }
                    ((j)object2).d();
                    if (((ag)object2).h() != 0) break;
                    if (((bg)object2).i().equals("\u5168\u90e8")) {
                        for (int i2 = 0; i2 < y.p.i.length; ++i2) {
                            object2 = y.p.i[i2];
                            ((as)object).a.a(null, (ak)object2);
                        }
                    } else {
                        if (((ak)(object2 = y.p.i[((bg)object2).j()])).i() && !((as)object).a.b()) {
                            new ax("\u65e0\u6cd5\u5bf9\u5df2\u6b7b\u4ea1\u7684\u795e\u517d\u4f7f\u7528!").d();
                            break;
                        }
                        ((as)object).a.a(null, (ak)object2);
                    }
                    --((as)object).b;
                    if (((as)object).b <= 0) {
                        this.a.b((f)object);
                        y.p.a((as)object);
                        this.g();
                    }
                    new ax("\u4f7f\u7528\u6210\u529f").d();
                    break;
                }
                if (((String)object).equals("\u4e22\u5f03")) {
                    object = this.f();
                    if (object == null) break;
                    this.a.b((f)object);
                    y.p.a((as)object);
                    break;
                }
                if (!((String)object).equals("\u88c5\u5907")) break;
                this.e();
                break;
            }
            case -6: {
                n[this.l].equals("\u5fbd\u7ae0");
            }
        }
        return false;
    }

    private void e() {
        String[][] stringArray = ca.b();
        ae ae2 = new ae("\u88c5\u5907", stringArray[0], stringArray[1]);
        q q2 = new q(ae2);
        q2.a();
        Graphics graphics = game.a.j;
        block4: while (true) {
            int n2 = game.a.a();
            switch (n2) {
                case -7: {
                    break block4;
                }
                case 53: {
                    as as2;
                    int n3 = ae2.b();
                    if (n3 > 0 && !bh.c) {
                        boolean bl2 = bh.a(7);
                        n2 = bl2 ? 1 : 0;
                        if (!bl2) break block4;
                        String[][] stringArray2 = ca.b();
                        ae2.a(stringArray2[0], stringArray2[1]);
                    }
                    if ((as2 = this.f()) == null || as2.a.f != 6) break block4;
                    if (y.p.f.a((az)as2.a, n3) == 0) {
                        new ax("\u88c5\u5907\u6210\u529f\uff0c\u8bf7\u6309\u5feb\u6377\u952e7\u952e\u5230\u4eba\u7269\u680f\u67e5\u770b\u88c5\u5907\u60c5\u51b5.").d();
                    }
                    this.b();
                    break block4;
                }
                default: {
                    ae2.a(n2, n2);
                    q2.a(graphics);
                    game.a.a.flushGraphics();
                    ab.a(30L);
                    continue block4;
                }
            }
            break;
        }
        q2.b();
    }

    private as f() {
        f f2 = ((bc)((Object)f2)).a.g();
        if (f2 == null) {
            return null;
        }
        return (as)f2;
    }

    private void g() {
        as as2 = this.f();
        if (as2 != null) {
            this.c.a(as2.a.a_());
            return;
        }
        this.c.a("");
    }

    public final void c() {
        this.b();
    }

    public final void d() {
    }
}

