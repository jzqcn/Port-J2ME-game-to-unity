/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ca
extends bn {
    private aq a = null;
    private Image b = null;
    private static int c = Math.max(100, ab.b * 6);
    private static String[] k = new String[]{"\u88c5\u5907", "\u5378\u4e0b", "\u8fd4\u56de"};

    public ca() {
        super(ab.b("/menu_char.png"));
        this.a = y.p.f.L.a(2, false);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n2, n3, this.i, this.j);
        int n4 = n3;
        int n5 = n2;
        Graphics graphics2 = graphics;
        ca ca2 = this;
        int[] nArray2 = ab.a(graphics2);
        graphics2.clipRect(n5, n4, 80, c);
        graphics2.setColor(73513);
        graphics2.fillRect(n5, n4, 80, c);
        graphics2.setColor(39270);
        graphics2.fillRoundRect(n5 + 10, n4 + 10, 60, c - 20, 10, 10);
        if (ca2.a != null) {
            ca2.a.a();
            ca2.a.a(graphics2, n5 + 40, n4 + c / 2 + y.p.f.E / 2);
        }
        ab.a(graphics2, nArray2);
        n4 = n3;
        n5 = n2;
        graphics2 = graphics;
        ca2 = this;
        int n6 = ca2.i - 80;
        int n7 = n4;
        int n8 = n5 + 80;
        int n9 = n8 + (ca2.i - 80) / 2;
        int n10 = n5 + ca2.i - 5;
        bu bu2 = y.p.f;
        int[] nArray3 = ab.a(graphics2);
        graphics2.clipRect(n8, n4, n6, c);
        int n11 = 0;
        while (n7 < n4 + c) {
            if (n11 % 2 == 0) {
                graphics2.setColor(86632);
            } else {
                graphics2.setColor(2259338);
            }
            graphics2.fillRect(n8, n7, n6, ab.b);
            n7 += ab.b;
            ++n11;
        }
        ab.a(graphics2, nArray3);
        graphics2.setColor(0xFFFFFF);
        graphics2.drawString(bu2.F + "(" + bu2.X + "\u7ea7)", n9, n4, 17);
        n7 = n4 + ab.b;
        graphics2.drawString("\u94b1", n8 += 5, n7, 20);
        graphics2.drawString("\uff1a", n9, n7, 20);
        graphics2.drawString("" + y.p.o, n10, n7, 24);
        graphics2.drawString("\u56fe\u9274", n8, n7 += ab.b, 20);
        graphics2.drawString("\uff1a", n9, n7, 20);
        graphics2.drawString(y.p.n() + "/" + y.p.j.length, n10, n7, 24);
        graphics2.drawString("\u52a0\u653b", n8, n7 += ab.b, 20);
        graphics2.drawString("\uff1a", n9, n7, 20);
        graphics2.drawString("" + y.p.f.ab + "%", n10, n7, 24);
        graphics2.drawString("\u52a0\u9632", n8, n7 += ab.b, 20);
        graphics2.drawString("\uff1a", n9, n7, 20);
        graphics2.drawString("" + y.p.f.ac + "%", n10, n7, 24);
        graphics2.drawString("\u52a0\u901f", n8, n7 += ab.b, 20);
        graphics2.drawString("\uff1a", n9, n7, 20);
        graphics2.drawString("" + y.p.f.ad + "%", n10, n7, 24);
        graphics2.drawString("\u52a0\u6355", n8, n7 += ab.b, 20);
        graphics2.drawString("\uff1a", n9, n7, 20);
        graphics2.drawString("" + y.p.f.aa + "%", n10, n7, 24);
        ab.a(graphics, 0, 0xFFFF00, "\u88c5\u5907\u5fbd\u7ae0", n2, n3 + this.j, 36);
        graphics.drawImage(ba.k, n2 + this.i, n3 + this.j, 40);
        ab.a(graphics, nArray);
    }

    public final void a() {
        c = this.j;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean a(int var1_1, int var2_8) {
        switch (var1_1) {
            case -6: {
                var1_2 = ca.b();
                var2_9 = new ae("\u88c5\u5907", var1_2[0], var1_2[1]);
                var3_10 = new q(var2_9);
                var3_10.a();
                var5_11 = game.a.j;
                block11: while (true) {
                    var1_3 = game.a.a();
                    switch (var1_3) {
                        case -7: {
                            break block11;
                        }
                        case -6: 
                        case 53: {
                            var4_12 = var2_9.b();
                            if (var4_12 > 0 && !bh.c) {
                                v0 = bh.a(7);
                                var1_3 = (int)v0;
                                if (!v0) break block11;
                                var1_4 = ca.b();
                                var2_9.a(var1_4[0], var1_4[1]);
                            }
                            var1_5 = this;
                            var1_5 = new bg(ca.k, true);
                            var1_5.d();
                            if (var1_5.h() != 0) ** GOTO lbl-1000
                            if (!(var1_5 = var1_5.i()).equals("\u88c5\u5907")) ** GOTO lbl56
                            var1_6 = var4_12;
                            var4_13 = y.p.e(6);
                            if (var4_13.size() != 0) ** GOTO lbl32
                            new ax("\u65e0\u5fbd\u7ae0\u53ef\u88c5\u5907!").d();
                            v1 = false;
                            ** GOTO lbl62
lbl32:
                            // 1 sources

                            var4_13 = new ap((Vector)var4_13);
                            var6_14 = new q((bn)var4_13);
                            var6_14.a();
                            while (true) {
                                var7_15 = game.a.a();
                                switch (var7_15) {
                                    case -7: {
                                        var6_14.b();
                                        v1 = false;
                                        ** GOTO lbl62
                                    }
                                    case 53: {
                                        var6_14.b();
                                        var7_16 = var4_13.b();
                                        if (var7_16 == null) break;
                                        y.p.f.a((az)var7_16.a, var1_6);
                                        v1 = true;
                                        ** GOTO lbl62
                                    }
                                    default: {
                                        var6_14.a(var7_15, var7_15);
                                    }
                                }
                                var6_14.e();
                                ab.a(30L);
                            }
lbl56:
                            // 1 sources

                            if (var1_5.equals("\u5378\u4e0b")) {
                                y.p.f.a(var4_12);
                                v1 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v1 = false;
                            }
lbl62:
                            // 5 sources

                            if (!v1) break;
                            var1_7 = ca.b();
                            var2_9.a(var1_7[0], var1_7[1]);
                            break;
                        }
                        default: {
                            var2_9.a(var1_3, var1_3);
                        }
                    }
                    var3_10.a(var5_11);
                    game.a.a.flushGraphics();
                    ab.a(30L);
                }
                var3_10.b();
            }
        }
        return false;
    }

    public static String[][] b() {
        String[] stringArray = new String[3];
        String[] stringArray2 = new String[3];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string;
            int n2;
            String[] stringArray3;
            az az2 = y.p.f.V[i2];
            if (i2 > 0 && !bh.c) {
                stringArray[i2] = "\u672a\u5f00\u901a";
                stringArray3 = stringArray2;
                n2 = i2;
                string = "";
            } else {
                stringArray[i2] = az2 == null ? "\u65e0" : az2.g;
                stringArray3 = stringArray2;
                n2 = i2;
                string = az2 == null ? "" : az2.a_();
            }
            stringArray3[n2] = string;
        }
        return new String[][]{stringArray, stringArray2};
    }

    public final void c() {
    }

    public final void d() {
    }
}

