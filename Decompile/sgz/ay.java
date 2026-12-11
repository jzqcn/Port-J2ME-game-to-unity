/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ay
extends j {
    private static String[] f = new String[]{"startup", "logo1"};
    private static int g = ab.b - 5;

    public ay() {
        super(4);
    }

    public final void a(Graphics graphics, int n2, int n3) {
    }

    public final boolean c() {
        Object object;
        for (int i2 = 0; i2 < f.length; ++i2) {
            object = ab.b("/" + f[i2] + ".png");
            if (object == null) continue;
            game.a.j.setColor(0xFFFFFF);
            game.a.j.fillRect(0, 0, game.a.b, game.a.c);
            game.a.j.drawImage((Image)object, game.a.d, game.a.e, 3);
            game.a.a.flushGraphics();
            ab.a(2000L);
        }
        game.a.d();
        game.a.a(10);
        object = x.b("a_r128");
        ba.a((x)object);
        ba.B = new aw(x.b("a_r130"));
        game.a.a(20);
        object = ai.a("/c.pak");
        ag.g = ((ai)object).c("/border.png");
        ba.e = ((ai)object).c("num.png");
        ba.f = ba.e.getWidth() / 13;
        ba.g = ((ai)object).c("num_big.png");
        ba.h = ba.g.getWidth() / 13;
        ba.i = ((ai)object).c("/arrow0.png");
        ba.m = ((ai)object).c("me.png");
        ba.l = ((ai)object).c("in.png");
        ba.k = ((ai)object).c("r.png");
        ba.n = ((ai)object).c("o.png");
        ba.j = ((ai)object).c("/select.png");
        ba.p = ((ai)object).c("/hp.png");
        ba.q = ((ai)object).c("/mp.png");
        ba.r = ((ai)object).c("/exp.png");
        ba.s = ((ai)object).c("/level.png");
        ba.z = ((ai)object).c("/battle.png");
        ba.A = ((ai)object).c("/dialog1.png");
        ba.o = ((ai)object).c("/bigarrow.png");
        ba.t = ((ai)object).c("/alert_b1.png");
        ba.u = ((ai)object).c("/alert_b2.png");
        ba.v = ((ai)object).c("/alert_b3.png");
        ba.w = ((ai)object).c("/alert_b4.png");
        ba.x = ((ai)object).c("/alert_b5.png");
        ba.y = ((ai)object).c("/alert_b6.png");
        game.a.a(30);
        ba.b();
        game.a.a(40);
        game.a.a(80);
        ba.D = ba.c();
        game.a.a(100);
        ab.a(1000L);
        game.a.a(game.a.j);
        game.a.a.flushGraphics();
        ay.h();
        game.a.e();
        return true;
    }

    public static void h() {
        int n2 = (ab.b + 2 << 1) + 8;
        int n3 = (game.a.b - 100) / 2;
        int n4 = (game.a.c - n2) / 2;
        int n5 = 0;
        int n6 = ba.F;
        Graphics graphics = game.a.j;
        while (true) {
            n5 = (n5 + 1) % 20;
            long l2 = System.currentTimeMillis();
            int n7 = game.a.a();
            switch (n7) {
                case -7: {
                    return;
                }
                case 52: {
                    n6 = (n6 - 1 + ba.E.length) % ba.E.length;
                    break;
                }
                case 54: {
                    n6 = (n6 + 1 + ba.E.length) % ba.E.length;
                    break;
                }
                case 53: {
                    ba.F = n6;
                    ba.e(ba.F);
                    return;
                }
            }
            int n8 = n4 + 4;
            graphics.setColor(9666913);
            graphics.fillRect(n3, n8, 100, ab.b + 2);
            ab.a(graphics, 0, 0xFFFFFF, "\u97f3\u91cf", n3 + 50, n8, 17);
            graphics.setColor(12955798);
            graphics.fillRect(n3, n8 += ab.b + 2, 100, ab.b + 2);
            n7 = n3 + (100 - 7 * (ba.E.length - 1) - 2) / 2;
            n8 += ab.b - 2;
            int n9 = 0;
            while (n9 < ba.E.length - 1) {
                int n10 = g * ba.E[n9 + 1] / 100;
                if (n6 > n9) {
                    graphics.setColor(65280);
                    graphics.fillRect(n7, n8 - n10, 5, n10);
                }
                graphics.setColor(0);
                graphics.drawRect(n7, n8 - n10, 5, n10);
                ++n9;
                n7 += 7;
            }
            n8 -= ab.b - 2;
            ab.a(graphics, ba.o, 0, n3 + 4 + 5 - n5 / 4, n8 += (ab.b - 2) / 2, 6);
            ab.a(graphics, ba.o, 2, n3 + 100 - 4 - 5 + n5 / 4, n8, 10);
            ag.a(graphics, ag.o, n3, n4, 100, n2);
            game.a.a.flushGraphics();
            l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
            ab.a(l2);
        }
    }
}

