/*
 * Decompiled with CFR 0.152.
 */
import game.GameMIDlet;
import game.a;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class z
extends j {
    private String f = "null";
    private Image g = null;
    private int h = 0;
    private Image i = null;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = (game.a.c << 2) / 5;
    private static String[] o = new String[]{"\u65b0\u7684\u6e38\u620f", "\u7ee7\u7eed\u6e38\u620f", "\u7cfb\u7edf\u8bbe\u7f6e", "\u6e38\u620f\u793e\u533a", "\u6e38\u620f\u5e2e\u52a9", "\u5173\u4e8e\u6e38\u620f", "\u9000\u51fa\u6e38\u620f"};

    public z() {
        super(2);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        game.a.a(graphics, 0xFFFFFF);
        ab.a(graphics, this.g, game.a.d, game.a.e, 3);
        ab.a(graphics, this.i, game.a.d, this.h, 17);
        Graphics graphics2 = graphics;
        z z2 = this;
        int n4 = z2.l + (ba.o.getWidth() << 2);
        int n5 = game.a.d - n4 / 2;
        ax.a(graphics2, n5 - ba.t.getWidth(), z2.n - ba.t.getHeight(), n4 + ba.t.getWidth() + ba.w.getWidth(), ab.b + (ba.t.getHeight() << 1), 15916477);
        if (z2.l == z2.k) {
            graphics2.setColor(0);
            graphics2.drawString(o[z2.j], game.a.d, z2.n, 17);
            z2.m = (z2.m + 1) % 20;
            ab.a(graphics2, ba.o, n5 + ba.o.getWidth() - 2 - z2.m / 5, z2.n + ab.b / 2, 6);
            ab.a(graphics2, ba.o, 2, n5 + 2 + n4 - (ba.o.getWidth() << 1) + z2.m / 5, z2.n + ab.b / 2, 6);
        }
        ab.a(graphics, 1902345, 0xFFFFFF, "\u00a9 2009 \u9ed1\u73cd\u73e0", game.a.d, game.a.c, 33);
        ab.a(graphics, 0, 0xFF0000, this.f, 0, 0, 20);
    }

    public final void a() {
        super.a();
        al.a("/ref.dat");
        bh.b();
        ((z)object2).g = ab.b("/title.png");
        ((z)object2).i = ab.b("/titleLogo.png");
        if (((z)object2).i != null) {
            ((z)object2).h = -((z)object2).i.getHeight();
        }
        ((z)object2).f = GameMIDlet.a.getAppProperty("MIDlet-Version");
        ba.a(1, -1, ba.F);
        ((z)object2).k = ab.a.stringWidth(o[((z)object2).j]);
        Object object = ba.d();
        if (object != null) {
            for (int i2 = 0; i2 < o.length; ++i2) {
                if (!o[i2].equals("\u7ee7\u7eed\u6e38\u620f")) continue;
                ((z)object2).j = i2;
                break;
            }
        }
        if ((object2 = x.b("a_open")) != null && (object = ((x)object2).a(0, false)) != null) {
            ((aq)object).b(0);
            Graphics graphics = game.a.j;
            int n2 = ((aq)object).b().b();
            Object object2 = ((x)object2).a("cg8").a();
            int n3 = 60;
            while (!((aq)object).g()) {
                game.a.a(graphics, 0);
                ab.a(graphics, (Image)object2, 0, 0, 10, 60, 0, game.a.e - 30 - 1, game.a.b, 60, 0);
                ((aq)object).a(graphics, game.a.d, game.a.e + n2 / 2);
                ((aq)object).a();
                game.a.a.flushGraphics();
                ab.a(30L);
            }
            int n4 = 0;
            graphics.setColor(0);
            graphics.fillRect(0, game.a.e - 30, game.a.b, 60);
            game.a.a.flushGraphics();
            while (n3 != game.a.c) {
                n4 = ab.d(n4, 0xFFFFFF);
                n3 = ab.c(n3, game.a.c);
                graphics.setColor(n4);
                graphics.fillRect(0, game.a.e - n3 / 2, game.a.b, n3);
                game.a.a.flushGraphics();
                ab.a(30L);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final boolean c() {
        if (this.h != 0) {
            this.h = ab.c(this.h, 0);
            this.a(game.a.j, 0, 0);
            game.a.a.flushGraphics();
            return false;
        }
        if (this.l != this.k) {
            this.l = ab.c(this.l, this.k);
            this.a(game.a.j, 0, 0);
            game.a.a.flushGraphics();
            return false;
        }
        var1_1 = game.a.a();
        var2_3 = false;
        switch (var1_1) {
            case 52: {
                this.j = (this.j - 1 + z.o.length) % z.o.length;
                this.k = ab.a.stringWidth(z.o[this.j]);
                this.l = 0;
                break;
            }
            case 54: {
                this.j = (this.j + 1 + z.o.length) % z.o.length;
                this.k = ab.a.stringWidth(z.o[this.j]);
                this.l = 0;
                break;
            }
            case -6: 
            case 53: {
                var1_2 /* !! */  = this;
                var2_4 = z.o[var1_2 /* !! */ .j];
                if (!var2_4.equals("\u65b0\u7684\u6e38\u620f")) ** GOTO lbl34
                var1_2 /* !! */ .i();
                var2_4 = new y(1, 26, 25);
                var2_4.l();
                var2_4.d();
                var1_2 /* !! */ .h();
                ** GOTO lbl65
lbl34:
                // 1 sources

                if (!var2_4.equals("\u7ee7\u7eed\u6e38\u620f")) ** GOTO lbl45
                var2_4 = ba.d();
                if (var2_4 == null) {
                    new ax("\u6ca1\u6709\u5b58\u6863", 2000L).d();
                } else {
                    var1_2 /* !! */ .i();
                    var3_5 = new y(1, 1, 1);
                    var3_5.a((bo)var2_4);
                    var3_5.d();
                    var1_2 /* !! */ .h();
                }
                ** GOTO lbl65
lbl45:
                // 1 sources

                if (var2_4.equals("\u9000\u51fa\u6e38\u620f")) {
                    v0 = true;
                } else {
                    if (var2_4.equals("\u5173\u4e8e\u6e38\u620f")) {
                        var2_4 = new h("\u5173\u4e8e", "<<\u53e3\u888b\u795e\u517d\u4e09\u56fd\u5fd7>>\n\u9ed1\u73cd\u73e0\u5de5\u4f5c\u5ba4\u51fa\u54c1\n\u62c9\u9614\u6e38\u620f\u53d1\u884c\n\n\u90ae\u7bb1:\nkefu@lakoo.cn\n\u7535\u8bdd:\n020-38871667\n\n\u5236\u4f5c\u7fa4:\n\u7b56\u5212:\u963f\u8fbe\n\u7a0b\u5e8f:\u6d6e\u4e91\n\u7f8e\u672f:\u6d77\u8fb9\u7684\u6536\u97f3\u673a");
                        var3_6 = new q((bn)var2_4, 0, 0, game.a.b, game.a.c);
                        var3_6.d();
                    } else if (var2_4.equals("\u6e38\u620f\u5e2e\u52a9")) {
                        var2_4 = ab.d("/help.dat");
                        var3_7 = new h("\u5e2e\u52a9", (String)var2_4);
                        var1_2 /* !! */  = new q(var3_7, 0, 0, game.a.b, game.a.c);
                        var1_2 /* !! */ .d();
                    } else if (var2_4.equals("\u7cfb\u7edf\u8bbe\u7f6e")) {
                        ay.h();
                    } else if (var2_4.equals("\u6e38\u620f\u793e\u533a")) {
                        var2_4 = GameMIDlet.a.getAppProperty("cpurl");
                        ab.g((String)(var2_4 == null ? "http://lakoo.cn" : var2_4));
                    }
lbl65:
                    // 9 sources

                    v0 = false;
                }
                var2_3 = v0;
            }
        }
        this.a(game.a.j, 0, 0);
        game.a.a.flushGraphics();
        return var2_3;
    }

    private void h() {
        this.g = ab.b("/title.png");
        this.i = ab.b("/titleLogo.png");
        ba.a(1, -1, ba.F);
    }

    private void i() {
        this.g = null;
        this.i = null;
    }
}

