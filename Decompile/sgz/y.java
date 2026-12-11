/*
 * Decompiled with CFR 0.152.
 */
import game.GameMIDlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class y
extends j {
    private short[] v = new short[3];
    public bu f = null;
    public aw[] g = null;
    public boolean h = true;
    public ak[] i = null;
    private byte[] w = null;
    public be[] j = null;
    private byte[] x = new byte[256];
    private byte[][] y = null;
    public as[] k = new as[100];
    public bj l = null;
    private int z = -1;
    private int A = 0;
    private int B = -1;
    private int C = 0;
    private int D = 0;
    public Vector m = new Vector();
    public Vector n = new Vector();
    private static int E = 99999;
    public int o = 0;
    public static y p = null;
    private boolean F = false;
    public s q = null;
    public s[] r = null;
    private String G = null;
    private int H = 0;
    public byte s = 0;
    private byte I = 1;
    private byte J = 1;
    public short t = 0;
    private byte K = 0;
    public boolean u = false;
    private static String[] L = new String[]{"\u795e\u517d", "\u56fe\u9274", "\u7269\u54c1", "\u4eba\u7269", "\u5b58\u6863", "\u4efb\u52a1", "\u914d\u65b9", "\u7cfb\u7edf"};
    private static String[] M = new String[]{"\u97f3\u91cf", "\u8fd4\u56de\u6807\u9898", "\u8fd4\u56de\u6e38\u620f"};
    private static String[] N = new String[]{"\u53d6\u6d88", "\u786e\u5b9a"};
    private static String[] O = new String[]{"\u67e5\u770b", "\u51fa\u6218/\u4f11\u6218", "\u8fd4\u56de"};
    private static String[] P = new String[]{"\u7ba1\u7406\u8bad\u517d\u573a", "\u5b58\u5165", "\u8fd4\u56de"};
    private static String[] Q = new String[]{"\u67e5\u770b", "\u5b58\u5165", "\u8fd4\u56de"};
    private static String[] R = new String[]{"\u67e5\u770b", "\u53d6\u51fa", "\u8fd4\u56de"};

    public y(int n2, int n3, int n4) {
        super(1);
        this.a(1, n3, n4);
        p = this;
        this.p();
        n2 = Math.min(50, ba.D.length);
        this.j = new be[n2];
        for (n3 = 0; n3 < n2; ++n3) {
            this.j[n3] = new be();
            this.j[n3].b = ba.D[n3];
        }
    }

    private void p() {
        this.a = 3;
        this.b = 5;
    }

    public final void a(int n2, int n3, int n4) {
        this.F = true;
        this.A = 0;
        this.z = n2;
        this.C = n3;
        this.D = n4;
    }

    public final void a(int n2, int n3) {
        this.F = true;
        this.A = 1;
        this.z = n2;
        this.B = n3;
    }

    public final void a() {
        super.a();
        this.q();
    }

    public final void h() {
        if (this.l != null) {
            byte[] byArray = this.l.j();
            if (byArray != null) {
                int n2 = ab.a((int)byArray[0]);
                if (this.y != null) {
                    for (int i2 = this.y.length - 1; i2 >= 0; --i2) {
                        if (ab.a((int)this.y[i2][0]) != n2) continue;
                        this.y[i2] = byArray;
                        return;
                    }
                }
                if (this.y == null) {
                    this.y = new byte[1][];
                    this.y[0] = byArray;
                    return;
                }
                byte[][] byArrayArray = new byte[this.y.length + 1][];
                for (n2 = 0; n2 < this.y.length; ++n2) {
                    byArrayArray[n2] = this.y[n2];
                }
                byArrayArray[byArrayArray.length - 1] = byArray;
                this.y = byArrayArray;
            }
        }
    }

    private void q() {
        Object object;
        ((y)object).F = false;
        ((j)object).g();
        ab.a(game.a.j, game.a.a);
        ba.d = false;
        ((y)object).G = null;
        ((y)object).h();
        game.a.a(10);
        ((y)object).l = null;
        System.gc();
        ab.a(100L);
        game.a.d();
        ((y)object).l = new bj(((y)object).z);
        ((y)object).l.g();
        ((y)object).l.m();
        game.a.a(20);
        ((y)object).l.h();
        game.a.a(30);
        Object object2 = ((y)object).b(((y)object).z);
        ((y)object).l.a((byte[])object2);
        game.a.a(40);
        ((y)object).l.i();
        game.a.a(50);
        ((y)object).f.a(false);
        switch (((y)object).A) {
            case 0: {
                ((y)object).f.B = ((y)object).C << 4;
                ((y)object).f.C = ((y)object).D << 4;
                break;
            }
            case 1: {
                w w2 = ((y)object).l.a(((y)object).B);
                object2 = w2;
                if (w2 != null) {
                    ((y)object).f.B = object2.B;
                    ((y)object).f.C = object2.C;
                    break;
                }
                ((y)object).f.B = 0;
                ((y)object).f.C = 0;
            }
        }
        if (((y)object).g != null && ((y)object).h) {
            for (int i2 = ((y)object).g.length - 1; i2 >= 0; --i2) {
                ((y)object).g[i2].B = ((y)object).f.B;
                ((y)object).g[i2].C = ((y)object).f.C;
            }
        }
        game.a.a(60);
        ba.b = 1;
        ba.c = ((y)object).f;
        ((y)object).l.a(((y)object).f);
        game.a.a(70);
        game.a.a(80);
        game.a.b();
        ((y)object).c(-2, false);
        game.a.a(100);
        ab.a(game.a.j, game.a.a, (j)object);
        game.a.b();
        ((y)object).c(-1, true);
        game.a.b();
        ((y)object).p();
        y y2 = object;
        ((y)object).z = -1;
        y2.C = -1;
        y2.D = -1;
        game.a.e();
        y2 = object;
        if ((y2.K & 1) == 0 && y2.o >= 20000) {
            object = "\u91d1\u94b1\u8fbe\u5230\u4e8620000";
            y2.t = (short)(y2.t + 100);
            y2.K = (byte)(y2.K | 1);
            if (bg.a((String)object + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + y2.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", true)) {
                bk.a(GameMIDlet.a, game.a.a, (String)object, "8401", String.valueOf(y2.t), (String)object);
            }
        }
        if ((y2.K & 2) == 0 && y2.n() >= 10) {
            object = "\u56fe\u9274\u4e2d\u6536\u96c6\u4e8610\u53ea\u795e\u517d";
            y2.t = (short)(y2.t + 50);
            y2.K = (byte)(y2.K | 2);
            if (bg.a((String)object + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + y2.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", true)) {
                bk.a(GameMIDlet.a, game.a.a, (String)object, "8401", String.valueOf(y2.t), (String)object);
            }
        }
        if ((y2.K & 4) == 0 && y2.n() >= 20) {
            object = "\u56fe\u9274\u4e2d\u6536\u96c6\u4e8620\u53ea\u795e\u517d";
            y2.t = (short)(y2.t + 100);
            y2.K = (byte)(y2.K | 4);
            if (bg.a((String)object + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + y2.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", true)) {
                bk.a(GameMIDlet.a, game.a.a, (String)object, "8401", String.valueOf(y2.t), (String)object);
            }
        }
        if ((y2.K & 8) == 0 && y2.n() >= 30) {
            object = "\u56fe\u9274\u4e2d\u6536\u96c6\u4e8630\u53ea\u795e\u517d";
            y2.t = (short)(y2.t + 100);
            y2.K = (byte)(y2.K | 8);
            if (bg.a((String)object + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + y2.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", true)) {
                bk.a(GameMIDlet.a, game.a.a, (String)object, "8401", String.valueOf(y2.t), (String)object);
            }
        }
        if ((y2.K & 0x10) == 0 && y2.n() >= 40) {
            object = "\u56fe\u9274\u4e2d\u6536\u96c6\u4e8640\u53ea\u795e\u517d";
            y2.t = (short)(y2.t + 100);
            y2.K = (byte)(y2.K | 0x10);
            if (bg.a((String)object + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + y2.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", true)) {
                bk.a(GameMIDlet.a, game.a.a, (String)object, "8401", String.valueOf(y2.t), (String)object);
            }
        }
        if ((y2.K & 0x20) == 0 && y2.n() >= 40) {
            object = "\u56fe\u9274\u4e2d\u6536\u96c6\u4e8650\u53ea\u795e\u517d";
            y2.t = (short)(y2.t + 150);
            y2.K = (byte)(y2.K | 0x20);
            if (bg.a((String)object + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + y2.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", true)) {
                bk.a(GameMIDlet.a, game.a.a, (String)object, "8401", String.valueOf(y2.t), (String)object);
            }
        }
    }

    public final boolean c() {
        int n2;
        if (this.u) {
            game.a.b();
            return true;
        }
        int n3 = game.a.a();
        int n4 = n2 = game.a.c();
        n2 = n3;
        j j2 = this;
        switch (n4) {
            case 50: {
                ((y)j2).k(3);
                break;
            }
            case 52: {
                ((y)j2).k(1);
                break;
            }
            case 54: {
                ((y)j2).k(0);
                break;
            }
            case 56: {
                ((y)j2).k(2);
                break;
            }
            case 42: {
                y.r();
                break;
            }
            case 35: {
                y.s();
                break;
            }
            case 48: {
                ((y)j2).x();
                break;
            }
            case 55: {
                y.v();
                break;
            }
            case 49: {
                y.t();
                break;
            }
            case 51: {
                y.u();
                break;
            }
            case 57: {
                ((y)j2).w();
            }
        }
        switch (n2) {
            case 53: {
                int[] nArray = ((y)j2).f.y();
                w w2 = ((y)j2).l.a(nArray[0], nArray[1], true);
                if (w2 == null || !w2.x || w2.j != 1) break;
                int n5 = w2.M;
                boolean bl2 = w2.F();
                if (!w2.J && w2.M >= 0 && w2.M <= 5) {
                    byte by2 = am.j(((y)j2).f.x());
                    w2.i(by2);
                    w2.a(false);
                }
                super.a(w2);
                if (w2.J || w2.M < 0 || w2.M > 5) break;
                w2.a(n5, 0, -1, bl2);
                break;
            }
            case -6: {
                Object object = new ao(ab.b("/menu_main.png"), L);
                new ao(ab.b("/menu_main.png"), L).a.a = 6834237;
                q q2 = new q((bn)object, (game.a.b - 122) / 2, (game.a.c - 172) / 2, 122, 172);
                new q((bn)object, (game.a.b - 122) / 2, (game.a.c - 172) / 2, 122, 172).f = ab.b("/bg_menu.png");
                q2.n = 9727058;
                q2.d();
                if (((ao)object).b() != 0) break;
                ao ao2 = object;
                f f2 = ao2.a.g();
                object = f2 == null ? null : ((c)f2).a;
                if (((String)object).equals("\u795e\u517d")) {
                    super.x();
                    break;
                }
                if (((String)object).equals("\u5b58\u6863")) {
                    ba.a((y)j2);
                    new ax("\u5b58\u6863\u6210\u529f", 2000L).d();
                    break;
                }
                if (((String)object).equals("\u7269\u54c1")) {
                    y.r();
                    break;
                }
                if (((String)object).equals("\u4eba\u7269")) {
                    y.v();
                    break;
                }
                if (((String)object).equals("\u56fe\u9274")) {
                    y.u();
                    break;
                }
                if (((String)object).equals("\u4efb\u52a1")) {
                    y.s();
                    break;
                }
                if (((String)object).equals("\u914d\u65b9")) {
                    y.t();
                    break;
                }
                if (!((String)object).equals("\u7cfb\u7edf")) break;
                super.w();
                break;
            }
            case -7: {
                j2 = new q(new bh(), 0, 0, game.a.b, game.a.c);
                new q(new bh(), 0, 0, game.a.b, game.a.c).a = 0;
                j2.d();
            }
        }
        this.l.e();
        this.a(game.a.j, 0, 0);
        game.a.a.flushGraphics();
        return false;
    }

    private static void r() {
        q q2 = new q(new bc());
        new q(new bc()).f = ab.b("/bg_menu.png");
        q2.d();
    }

    private static void s() {
        Object object = new m();
        object = new q((bn)object);
        ((j)object).d();
    }

    private static void t() {
        Object object = new r();
        object = new q((bn)object);
        ((j)object).d();
    }

    private static void u() {
        Object object = new l();
        object = new q((bn)object);
        v0.f = ab.b("/bg_menu.png");
        ((j)object).d();
    }

    private static void v() {
        q q2 = new q(new ca());
        q2.b = 0;
        new q(new ca()).a = 0;
        q2.f = ab.b("/bg_menu.png");
        q2.d();
    }

    private void w() {
        Object object = new bg(M, true);
        ((j)object).d();
        if (((ag)object).h() == 1 || ((bg)object).i().equals("\u8fd4\u56de\u6e38\u620f")) {
            return;
        }
        if (((String)(object = ((bg)object).i())).equals("\u97f3\u91cf")) {
            ay.h();
            return;
        }
        if (((String)object).equals("\u8fd4\u56de\u6807\u9898")) {
            object = new bg("\u786e\u5b9a\u8fd4\u56de\u6807\u9898?", N, true);
            ((j)object).d();
            if (((ag)object).h() != 1 && ((bg)object).i().equals("\u786e\u5b9a")) {
                this.u = true;
            }
        }
    }

    private void x() {
        a a2 = new a(this.i);
        q q2 = new q(a2);
        new q(a2).f = ab.b("/bg_menu.png");
        q2.a();
        block4: while (true) {
            long l2 = System.currentTimeMillis();
            int n2 = game.a.a();
            switch (n2) {
                case -7: {
                    break block4;
                }
                case 53: {
                    ak ak2;
                    Object object = new bg(O, true);
                    ((j)object).d();
                    if (((ag)object).h() != 0 || (ak2 = a2.b()) == null) break;
                    if (((String)(object = ((bg)object).i())).equals("\u67e5\u770b")) {
                        object = new q(new au(ak2, this.i));
                        new q(new au(ak2, this.i)).n = 9727058;
                        ((j)object).d();
                        break;
                    }
                    if (!((String)object).equals("\u51fa\u6218/\u4f11\u6218")) break;
                    int n3 = this.m();
                    if (ak2.l && n3 <= 1) {
                        new ax("\u81f3\u5c11\u9700\u8981\u4e00\u53ea\u795e\u517d\u51fa\u6218!").d();
                        break;
                    }
                    if (!ak2.l && n3 >= 3) {
                        new ax("\u81f3\u591a\u53ea\u80fd\u6709\u4e09\u53ea\u795e\u517d\u51fa\u6218!").d();
                        break;
                    }
                    ak2.l = !ak2.l;
                    break;
                }
                default: {
                    q2.a(n2, n2);
                }
            }
            q2.a(game.a.j);
            game.a.a.flushGraphics();
            l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
            ab.a(l2);
        }
        q2.b();
    }

    public final void i() {
        bg bg2 = new bg(P, true);
        bg2.a();
        block8: while (true) {
            long l2 = System.currentTimeMillis();
            int n2 = game.a.a();
            switch (n2) {
                case -7: {
                    break block8;
                }
                case 53: {
                    Object object = bg2.i();
                    if (((String)object).equals("\u7ba1\u7406\u8bad\u517d\u573a")) {
                        object = this.B();
                        ak[] akArray = object;
                        object = this;
                        a a2 = new a(akArray);
                        q q2 = new q(a2);
                        new q(a2).f = ab.b("/bg_menu.png");
                        q2.a();
                        block9: while (true) {
                            long l3 = System.currentTimeMillis();
                            int n3 = game.a.a();
                            switch (n3) {
                                case -7: {
                                    break block9;
                                }
                                case 53: {
                                    Object object2 = a2.b();
                                    if (object2 == null) break;
                                    Object object3 = new bg(R, true);
                                    ((j)object3).d();
                                    if (((ag)object3).h() != 0) break;
                                    if (((String)(object3 = ((bg)object3).i())).equals("\u67e5\u770b")) {
                                        object2 = new q(new au((ak)object2));
                                        v0.n = 9727058;
                                        ((j)object2).d();
                                        break;
                                    }
                                    if (!((String)object3).equals("\u53d6\u51fa")) break;
                                    ak[] akArray2 = akArray;
                                    a a3 = a2;
                                    object2 = object;
                                    object3 = object2;
                                    int n4 = ((y)object2).a((ak)object3);
                                    if (n4 == 0) {
                                        super.c((ak)object3, akArray2);
                                        a3.a((ak)object3);
                                        new ax(((ak)object3).b() + "\u6210\u529f\u53d6\u51fa").d();
                                        break;
                                    }
                                    new ax("\u8bf7\u66ff\u6362\u8eab\u4e0a\u7684\u795e\u517d").d();
                                    Object object4 = new a(((y)object2).i);
                                    q q3 = new q((bn)object4);
                                    q3.d();
                                    if (q3.h() != 0 || (object4 = ((a)object4).b()) == null) break;
                                    ((y)object2).b((ak)object4);
                                    super.c((ak)object3, akArray2);
                                    a3.a((ak)object3);
                                    ((y)object2).a((ak)object3);
                                    ((y)object2).d((ak)object4);
                                    a3.b((ak)object4);
                                    new ax("#990000" + ((am)object4).F + "#\u66ff\u6362\u6210#00cc00" + ((am)object3).F + "#\u4e86!").d();
                                    break;
                                }
                                default: {
                                    q2.a(n3, n3);
                                }
                            }
                            q2.a(game.a.j);
                            game.a.a.flushGraphics();
                            l3 = Math.max(5L, 33L - (System.currentTimeMillis() - l3));
                            ab.a(l3);
                        }
                        q2.b();
                        break;
                    }
                    if (!((String)object).equals("\u5b58\u5165")) break block8;
                    this.y();
                    break;
                }
                default: {
                    bg2.a(n2, n2);
                }
            }
            bg2.a(game.a.j);
            game.a.a.flushGraphics();
            l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
            ab.a(l2);
        }
        bg2.b();
    }

    private void y() {
        a a2 = new a(this.i);
        q q2 = new q(a2);
        new q(a2).f = ab.b("/bg_menu.png");
        q2.a();
        block4: while (true) {
            long l2 = System.currentTimeMillis();
            int n2 = game.a.a();
            switch (n2) {
                case -7: {
                    break block4;
                }
                case 53: {
                    Object object = a2.b();
                    if (object == null) break;
                    Object object2 = new bg(Q, true);
                    ((j)object2).d();
                    if (((ag)object2).h() != 0) break;
                    if (((String)(object2 = ((bg)object2).i())).equals("\u67e5\u770b")) {
                        object = new q(new au((ak)object));
                        v0.n = 9727058;
                        ((j)object).d();
                        break;
                    }
                    if (!((String)object2).equals("\u5b58\u5165")) break;
                    if (this.i != null && this.i.length == 1) {
                        new ax("\u81f3\u5c11\u9700\u8981\u643a\u5e26\u4e00\u53ea\u795e\u517d").d();
                        break;
                    }
                    ((ak)object).l = false;
                    this.b((ak)object);
                    this.d((ak)object);
                    a2.a((ak)object);
                    new ax(((ak)object).b() + "\u5df2\u5b58\u5165\u8bad\u517d\u573a").d();
                    break;
                }
                default: {
                    q2.a(n2, n2);
                }
            }
            q2.a(game.a.j);
            game.a.a.flushGraphics();
            l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
            ab.a(l2);
        }
        q2.b();
    }

    private void z() {
        if (this.l == null) {
            return;
        }
        Object object = this.f.y();
        w w2 = this.l.b(object[0], object[1]);
        object = w2;
        if (w2 != null && object.H && object.x) {
            this.G = object.F;
            this.H = ab.a.stringWidth(object.F);
            return;
        }
        this.G = null;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void k(int var1_1) {
        var2_2 = this.f;
        var3_3 = var2_2.x();
        if (var3_3 != var1_1 || !this.l.b(var2_2)) {
            var2_2.i(var1_1);
            var2_2.a(false);
            this.z();
            return;
        }
        var2_2.a(true);
        var4_4 = 16;
        while (true) {
            block29: {
                block32: {
                    block31: {
                        block30: {
                            var5_6 = System.currentTimeMillis();
                            var2_2.a(var1_1, 4);
                            var4_4 -= 4;
                            if (this.h && this.g != null && this.g.length > 0) {
                                for (var9_17 = 0; var9_17 < this.g.length; ++var9_17) {
                                    var7_7 /* !! */  = var9_17 == 0 ? var2_2 : this.g[var9_17 - 1];
                                    if (am.a(var7_7 /* !! */ , var8_13 = this.g[var9_17]) <= 16) continue;
                                    var8_13.i(var7_7 /* !! */ .I);
                                    var8_13.a(true);
                                    var8_13.a(var8_13.x(), 4);
                                }
                            }
                            this.l.b();
                            this.l.e();
                            this.a(game.a.j, 0, 0);
                            game.a.a.flushGraphics();
                            if (var4_4 > 0) break block29;
                            var4_5 = this;
                            if (var4_5.f.T) ** GOTO lbl-1000
                            var7_8 = ab.c(100);
                            if (var7_8 != 0 && var7_8 <= var4_5.l.m + 1) break block30;
                            v0 = false;
                            break block31;
                        }
                        if (var4_5.l.p.size() == 0) ** GOTO lbl-1000
                        var8_14 = ab.b(var4_5.l.n, (int)var4_5.l.o);
                        var10_21 = new g[var8_14];
                        var11_22 = new byte[var8_14];
                        var12_24 = new short[var8_14];
                        for (var13_26 = 0; var13_26 < var10_21.length; ++var13_26) {
                            var9_17 = ab.c(var4_5.l.p.size());
                            var9_18 = (aj)var4_5.l.p.elementAt(var9_17);
                            var10_21[var13_26] = var9_18.a;
                            var11_22[var13_26] = (byte)ab.b(var9_18.c[0], (int)var9_18.c[1]);
                            var7_9 = var9_18;
                            var8_14 = ab.c(100);
                            var12_24[var13_26] = var8_14 < var7_9.e ? (int)var7_9.a.t : -1;
                        }
                        var13_27 = ba.a(var10_21, var11_22);
                        if (var13_27 != null) {
                            var4_5.G = null;
                            var7_10 = new bx(var13_27, null, var4_5.l.l, 4, true, false, null, null, var12_24, true);
                            var7_10.d();
                            if (var7_10.f == 2) {
                                new bv("\u51fa\u6765\u6df7\uff0c\u8fdf\u65e9\u8981\u8fd8\u7684\u3002\u795e\u4ed9\u4e5f\u6709\u73a9\u5b8c\u7684\u4e00\u5929\uff0c\u91cd\u65b0\u8bfb\u53d6\u8fdb\u5ea6\u5427\u3002").d();
                                var7_10 = var4_5;
                                var7_10.a(var7_10.v[0], (int)var7_10.v[1], (int)var7_10.v[2]);
                                super.q();
                            }
                            v0 = true;
                        } else lbl-1000:
                        // 3 sources

                        {
                            v0 = false;
                        }
                    }
                    if (this.F) {
                        this.q();
                        return;
                    }
                    var4_5 = this;
                    if (var4_5.l == null || var4_5.l.a == null) break block32;
                    for (var8_15 = 0; var8_15 < var4_5.l.a.length; ++var8_15) {
                        block34: {
                            block33: {
                                var7_11 = var4_5.l.a[var8_15];
                                if (var7_11 == null || var7_11.k != 2 || var7_11.o) continue;
                                var10_21 = var7_11;
                                var9_19 = var4_5;
                                if (var10_21 != null && var10_21.q != 0) break block33;
                                v1 = false;
                                break block34;
                            }
                            var11_23 = var9_19.f.z();
                            var12_25 = var9_19.f.A();
                            var9_20 = var10_21.z();
                            var13_28 = var10_21.A();
                            switch (var10_21.x()) {
                                case 2: {
                                    if (var11_23 == var9_20 && var12_25 > var13_28 && var12_25 <= var13_28 + var10_21.q) {
                                        v1 = true;
                                        break;
                                    }
                                    ** GOTO lbl100
                                }
                                case 3: {
                                    if (var11_23 == var9_20 && var12_25 < var13_28 && var12_25 >= var13_28 - var10_21.q) {
                                        v1 = true;
                                        break;
                                    }
                                    ** GOTO lbl100
                                }
                                case 1: {
                                    if (var12_25 == var13_28 && var11_23 < var9_20 && var11_23 >= var9_20 - var10_21.q) {
                                        v1 = true;
                                        break;
                                    }
                                    ** GOTO lbl100
                                }
                                case 0: {
                                    if (var12_25 == var13_28 && var11_23 > var9_20 && var11_23 <= var9_20 + var10_21.q) {
                                        v1 = true;
                                        break;
                                    }
                                }
lbl100:
                                // 6 sources

                                default: {
                                    v1 = false;
                                }
                            }
                        }
                        if (!v1) continue;
                        var4_5.a(var7_11);
                    }
                }
                this.z();
                this.f.I = this.f.x();
                if (this.g != null) {
                    for (var9_17 = 0; var9_17 < this.g.length; ++var9_17) {
                        this.g[var9_17].I = this.g[var9_17].x();
                    }
                }
                var4_5 = this;
                if (var4_5.l.a != null) {
                    for (var8_16 = var4_5.l.a.length - 1; var8_16 >= 0; --var8_16) {
                        var7_12 = var4_5.l.a[var8_16];
                        if (!var7_12.x || var7_12.j != 2 || (var7_12.B > var4_5.f.B || Math.abs(var7_12.B - var4_5.f.B) > var7_12.b << 4) && (var7_12.B < var4_5.f.B || Math.abs(var7_12.B - var4_5.f.B) > var7_12.a << 4) || (var7_12.C > var4_5.f.C || Math.abs(var7_12.C - var4_5.f.C) > var7_12.d << 4) && (var7_12.C < var4_5.f.C || Math.abs(var7_12.C - var4_5.f.C) > var7_12.c << 4)) continue;
                        var4_5.a(var7_12);
                        v2 = true;
                        break;
                    }
                } else {
                    v2 = false;
                }
                var9_17 = am.k(game.a.c());
                if (var9_17 == 4 || var9_17 == var3_3 && !this.l.b(var2_2)) {
                    var2_2.i(var9_17);
                    var2_2.a(false);
                    break;
                }
                if (var9_17 != var3_3) {
                    var2_2.i(var9_17);
                    var2_2.a(false);
                    break;
                }
                var4_4 = 16;
            }
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - var5_6)));
        }
        this.f.a(false);
        if (this.h && this.g != null) {
            for (var9_17 = 0; var9_17 < this.g.length; ++var9_17) {
                this.g[var9_17].a(false);
            }
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int n4;
        if (this.l != null) {
            this.l.a(graphics);
        }
        if (!ba.d) {
            Graphics graphics2 = graphics;
            y y2 = this;
            if (y2.G != null && y2.G.trim().length() != 0) {
                int n5 = y2.H + ba.t.getWidth() + ba.w.getWidth() + 10;
                n4 = ab.b + (ba.t.getHeight() << 1);
                int n6 = game.a.d - n5 / 2;
                int n7 = game.a.c / 20;
                ax.a(graphics2, n6, n7, n5, n4, 15916477);
                graphics2.setColor(0);
                graphics2.drawString(y2.G, n6 + ba.t.getWidth() + 4, n7 + ba.t.getHeight(), 20);
            }
            graphics2 = graphics;
            y2 = this;
            for (n4 = y2.m.size() - 1; n4 >= 0; --n4) {
                am am2 = (am)y2.m.elementAt(n4);
                am2.a(graphics2, am2.B, am2.C);
            }
        }
        Graphics graphics3 = graphics;
        y y3 = this;
        for (n4 = 0; n4 < y3.n.size(); ++n4) {
            ag ag2 = (ag)y3.n.elementAt(n4);
            ag2.a(graphics3);
        }
    }

    private boolean a(w w2) {
        if (w2 == null || !w2.x) {
            return false;
        }
        if (w2.k == 2 && w2.H) {
            int[] nArray;
            if (w2.o) {
                new k(w2.F, w2.s, ab.b("/head" + w2.U + ".png"), 36).d();
                return true;
            }
            Object object = x.b("a_r128");
            int n2 = w2.C - 24 - this.l.e + this.l.g;
            int n3 = w2.B - this.l.d + this.l.f + 8;
            int n4 = 0;
            int n5 = 0;
            n4 = 1;
            Object object2 = object;
            object = this;
            if (object2 != null) {
                object2 = ((x)object2).a(1, false);
                super.a((aq)object2, 0, n3, n2);
            }
            object2 = w2;
            object = this;
            n4 = ((y)object).f.z();
            n5 = ((y)object).f.A();
            switch (((am)object2).x()) {
                case 2: {
                    int[] nArray2 = new int[2];
                    nArray2[0] = n4;
                    nArray = nArray2;
                    nArray2[1] = n5 - 1;
                    break;
                }
                case 3: {
                    int[] nArray3 = new int[2];
                    nArray3[0] = n4;
                    nArray = nArray3;
                    nArray3[1] = n5 + 1;
                    break;
                }
                case 1: {
                    int[] nArray4 = new int[2];
                    nArray4[0] = n4 + 1;
                    nArray = nArray4;
                    nArray4[1] = n5;
                    break;
                }
                case 0: {
                    int[] nArray5 = new int[2];
                    nArray5[0] = n4 - 1;
                    nArray = nArray5;
                    nArray5[1] = n5;
                    break;
                }
                default: {
                    int[] nArray6 = new int[2];
                    nArray6[0] = n4;
                    nArray = nArray6;
                    nArray6[1] = n5;
                }
            }
            object = nArray;
            this.a(w2, (int)object[0], (int)object[1]);
            new k(w2.F, w2.r, ab.b("/head" + w2.U + ".png"), 36).d();
            object = new int[w2.m.length];
            for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
                object[i2] = 70;
            }
            ak[] akArray = ba.a(w2.m, w2.n, (int[])object);
            if (akArray != null) {
                this.G = null;
                object = w2;
                object = w2;
                object = w2;
                object = new bx(akArray, w2.p, ((w)object).l & 0xFF, ((w)object).l >> 16 & 0xFF, (((w)object).l >> 24 & 1) != 0, w2.c(), null, null, null, false);
                new bx(akArray, w2.p, ((w)object).l & 0xFF, ((w)object).l >> 16 & 0xFF, (((w)object).l >> 24 & 1) != 0, w2.c(), null, null, null, false).g = w2.t;
                ((j)object).d();
                w2.o = true;
                if (((bx)object).f == 2 && !w2.c()) {
                    new bv("\u51fa\u6765\u6df7\uff0c\u8fdf\u65e9\u8981\u8fd8\u7684\u3002\u795e\u4ed9\u4e5f\u6709\u73a9\u5b8c\u7684\u4e00\u5929\uff0c\u91cd\u65b0\u8bfb\u53d6\u8fdb\u5ea6\u5427\u3002").d();
                    this.u = true;
                } else {
                    this.a(game.a.j);
                    game.a.a.flushGraphics();
                    new k(w2.F, w2.s, ab.b("/head" + w2.U + ".png"), 36).d();
                }
                return true;
            }
            w2.o = true;
            return false;
        }
        if (w2.k == 3) {
            w w3 = w2;
            y y2 = this;
            Object object = game.a.j;
            if (!bh.b && w3.w && !bh.a(4)) {
                new ax("\u771f\u53ef\u60dc\uff0c\u5b9d\u7bb1\u91cc\u7684\u4e1c\u897f\u90fd\u662f\u6781\u5947\u73cd\u8d35\u7684\uff01").d();
            } else {
                w3.l(1);
                y2.a(w3, 0);
                w3.l(3);
                y2.a((Graphics)object);
                game.a.a.flushGraphics();
                StringBuffer stringBuffer = new StringBuffer();
                if (w3.u == -1) {
                    y2.a(w3.v);
                    stringBuffer.append("\u5f97\u5230\u91d1\u94b1" + w3.v);
                } else {
                    object = ba.d(w3.u);
                    if (object == null) {
                        stringBuffer.append("\u65e0");
                    } else {
                        y2.a((bl)object, (int)w3.v);
                        stringBuffer.append("\u5f97\u5230");
                        stringBuffer.append(((bl)object).g);
                        stringBuffer.append(w3.v);
                        stringBuffer.append("\u4e2a");
                    }
                }
                new ax(stringBuffer.toString(), 3000L).d();
                w3.x = false;
            }
        } else if (w2.k == 1) {
            return this.c((int)w2.z, true);
        }
        return false;
    }

    private void a(aq aq2, int n2, int n3, int n4) {
        if (aq2 == null || n2 < 0) {
            return;
        }
        aq2.b(n2);
        while (!aq2.g()) {
            long l2 = System.currentTimeMillis();
            aq2.a();
            this.a(game.a.j);
            aq2.a(game.a.j, n3 + this.l.f, n4 + this.l.g);
            game.a.a.flushGraphics();
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
        }
    }

    private void a(aw aw2, int n2) {
        if (aw2 == null) {
            return;
        }
        while (!aw2.B()) {
            long l2 = System.currentTimeMillis();
            aw2.f();
            this.a(game.a.j);
            game.a.a.flushGraphics();
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
        }
    }

    private void a(aw aw2, int n2, int n3) {
        byte[] byArray = this.l.b(aw2.z(), aw2.A(), n2, n3);
        if (byArray == null) {
            aw2.B = n2 << 4;
            aw2.C = n3 << 4;
            return;
        }
        aw2.a(true);
        for (n2 = 0; n2 < byArray.length; ++n2) {
            if (aw2.x() != byArray[n2]) {
                aw2.i(byArray[n2]);
                aw2.a(true);
            }
            for (n3 = 0; n3 < 8; ++n3) {
                aw2.a(aw2.x(), 2);
                this.l.e();
                this.a(game.a.j);
                game.a.a.flushGraphics();
            }
        }
        aw2.a(false);
    }

    private boolean c(int n2, boolean bl2) {
        boolean bl3;
        Object object = this.l.a(n2, this);
        if (object == null || ((bb)object).a()) {
            return false;
        }
        this.a = 0;
        boolean bl4 = bl2;
        bb bb2 = object;
        object = this;
        if (bb2 == null) {
            bl3 = false;
        } else {
            ((y)object).G = null;
            while (!bb2.a()) {
                long l2 = System.currentTimeMillis();
                bb2.a(game.a.a());
                if (((y)object).u) break;
                if (bl4) {
                    ((y)object).a(game.a.j, 0, 0);
                    ((y)object).l.a();
                    ((y)object).l.f();
                    ((y)object).l.b();
                }
                game.a.a.flushGraphics();
                ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
            }
            bl3 = true;
        }
        boolean bl5 = bl3;
        this.a = 3;
        if (this.F) {
            this.q();
        }
        return bl5;
    }

    public final bo j() {
        bo bo2 = new bo();
        new bo().g = this.o;
        bo2.a = this.l.b;
        bo2.e = this.l.c;
        bo2.b = this.f.z();
        bo2.c = this.f.A();
        bo2.d = this.f.x();
        bo2.f = ab.a();
        bo2.h = this.y;
        bo2.n = this.k;
        bo2.i = this.x;
        bo2.j = this.f;
        bo2.k = this.g;
        bo2.l = this.i;
        bo2.o = this.q;
        bo2.p = this.r;
        bo2.q = this.s;
        bo2.m = this.w;
        bo2.r = this.j;
        bo2.s = this.I;
        bo2.t = this.J;
        bo2.u = this.v;
        bo2.v = this.t;
        bo2.w = this.K;
        return bo2;
    }

    public final void a(int n2) {
        this.o = ab.c(this.o, n2, E, 0);
    }

    public final byte[] b(int n2) {
        if (this.y == null) {
            return null;
        }
        for (int i2 = this.y.length - 1; i2 >= 0; --i2) {
            if (ab.a((int)this.y[i2][0]) != n2) continue;
            return this.y[i2];
        }
        return null;
    }

    private void A() {
        if (this.f != null) {
            this.f.e();
        }
        if (this.g != null) {
            for (int i2 = 0; i2 < this.g.length; ++i2) {
                this.g[i2].e();
            }
        }
    }

    public static am a(am[] amArray, int n2) {
        if (amArray == null) {
            return null;
        }
        for (int i2 = amArray.length - 1; i2 >= 0; --i2) {
            am am2 = amArray[i2];
            if (am2.z != n2) continue;
            return am2;
        }
        return null;
    }

    public final int b(int n2, int n3) {
        if (n2 == -1) {
            return 0;
        }
        bl bl2 = ba.d(n2);
        if (bl2 == null) {
            return -1;
        }
        if (n3 > 0) {
            int n4 = this.c(n2, n3);
            if (n4 == 0) {
                this.d(n2, n3);
                return 0;
            }
            return n4;
        }
        if (n3 < 0) {
            int n5 = this.d(n2, -n3);
            if (n5 == 0) {
                this.c(n2, -n3);
                return 0;
            }
            return n5;
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(int n2, int n3, int n4) {
        switch (n3) {
            case 1: {
                as as2;
                n3 = n4;
                if (n3 < 0) {
                    return;
                }
                bl bl2 = ba.d(n2);
                if (bl2 == null) {
                    return;
                }
                n4 = -1;
                for (int i2 = 0; i2 < this.k.length; ++i2) {
                    if (this.k[i2] == null) {
                        n4 = i2;
                        continue;
                    }
                    if (this.k[i2].a != bl2) continue;
                    if (n3 == 0) {
                        this.k[i2] = null;
                        return;
                    }
                    this.k[i2].b = n3;
                    return;
                }
                if (n4 == -1) {
                    if (n3 != 0) return;
                    return;
                }
                this.k[n4] = as2 = new as(bl2, n3);
                return;
            }
            case 0: {
                if (n2 == -1) {
                    this.o = ab.c(this.o, n4, E, 0);
                    return;
                }
                if (n4 > 0) {
                    this.c(n2, n4);
                    return;
                }
                if (n4 >= 0) return;
                this.d(n2, -n4);
            }
        }
    }

    public static final String c(int n2) {
        switch (n2) {
            case -3: {
                return "\u80cc\u5305\u5df2\u6ee1";
            }
            case -1: {
                return "\u7269\u54c1\u51fa\u9519";
            }
            case -4: {
                return "\u6570\u91cf\u51fa\u9519";
            }
            case -2: {
                return "\u6570\u91cf\u8fc7\u591a";
            }
            case -10: {
                return "\u795e\u517d\u4e3a\u7a7a";
            }
            case -11: {
                return "\u8eab\u4e0a\u7684\u795e\u517d\u6570\u5df2\u6ee1";
            }
            case -12: {
                return "\u8bad\u517d\u573a\u7684\u795e\u517d\u6570\u5df2\u6ee1";
            }
        }
        return "" + n2;
    }

    public final int c(int n2, int n3) {
        bl bl2 = ba.d(n2);
        if (bl2 == null) {
            return -1;
        }
        return this.a(bl2, n3);
    }

    public final int a(bl bl2, int n2) {
        as as2;
        if (n2 == 0) {
            return 0;
        }
        if (n2 < 0) {
            return -4;
        }
        if (n2 >= 99) {
            return -2;
        }
        if (bl2 == null) {
            return -1;
        }
        int n3 = -1;
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            if (this.k[i2] == null) {
                n3 = i2;
                continue;
            }
            if (this.k[i2].a != bl2) continue;
            if (this.k[i2].b + n2 > 99) {
                return -2;
            }
            this.k[i2].b += n2;
            return 0;
        }
        if (n3 == -1) {
            return -3;
        }
        this.k[n3] = as2 = new as(bl2, n2);
        return 0;
    }

    public final boolean k() {
        int n2 = 0;
        for (int i2 = this.k.length - 1; i2 >= 0; --i2) {
            if (this.k[i2] != null) continue;
            ++n2;
        }
        return n2 == 0;
    }

    public final int d(int n2, int n3) {
        bl bl2 = ba.d(n2);
        return this.b(bl2, n3);
    }

    public final int b(bl bl2, int n2) {
        if (n2 == 0) {
            return 0;
        }
        if (n2 < 0) {
            return -4;
        }
        if (bl2 == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            if (this.k[i2] == null || this.k[i2].a != bl2) continue;
            if (this.k[i2].b < n2) {
                return -2;
            }
            this.k[i2].b -= n2;
            if (this.k[i2].b == 0) {
                this.k[i2] = null;
            }
            return 0;
        }
        return -1;
    }

    public final int a(as as2) {
        if (as2 == null) {
            return -1;
        }
        for (int i2 = this.k.length - 1; i2 >= 0; --i2) {
            if (this.k[i2] != as2) continue;
            this.k[i2] = null;
            return 0;
        }
        return -2;
    }

    public final void l() {
        bu[] buArray = ba.a();
        this.f = buArray[0];
        this.A();
    }

    public final void a(bo bo2) {
        this.o = bo2.g;
        this.l = null;
        this.z = bo2.a;
        this.C = bo2.b;
        this.D = bo2.c;
        this.A = 0;
        this.y = bo2.h;
        this.k = bo2.n;
        this.x = bo2.i;
        this.f = bo2.j;
        this.g = bo2.k;
        this.A();
        this.f.a(false);
        if (this.g != null) {
            for (int i2 = 0; i2 < this.g.length; ++i2) {
                this.g[i2].i(this.f.x());
                this.g[i2].a(false);
            }
        }
        this.i = bo2.l;
        this.q = bo2.o;
        this.r = bo2.p;
        this.s = bo2.q;
        this.w = bo2.m;
        this.j = bo2.r;
        this.I = bo2.s;
        this.J = bo2.t;
        this.v = bo2.u;
        this.t = bo2.v;
        this.K = bo2.w;
    }

    public final int d(int n2) {
        if (n2 < 0 || n2 > 255) {
            return 0;
        }
        return ab.a((int)this.x[n2]);
    }

    public final void a(int n2, byte by2) {
        if (n2 < 0 || n2 >= this.x.length) {
            return;
        }
        this.x[n2] = ab.b(by2);
    }

    public final void b(int n2, byte by2) {
        if (n2 < 0 || n2 >= this.x.length) {
            return;
        }
        this.x[n2] = (byte)ab.c(this.x[n2], by2, 127, -128);
    }

    public final Vector e(int n2) {
        Vector vector = new Vector();
        for (int i2 = this.k.length - 1; i2 >= 0; --i2) {
            as as2 = this.k[i2];
            if (as2 == null || as2.a.f != n2 || as2.b <= 0) continue;
            vector.addElement(as2);
        }
        return vector;
    }

    public final int f(int n2) {
        bl bl2 = ba.d(740);
        if (bl2 == null) {
            return 0;
        }
        int n3 = 0;
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            if (this.k[i2] == null || this.k[i2].a != bl2) continue;
            n3 += this.k[i2].b;
        }
        return n3;
    }

    public final int e(int n2, int n3) {
        Object object = ba.f(n2);
        if (object == null) {
            return -10;
        }
        object = ((g)object).a(n3);
        return this.a((ak)object);
    }

    public final int a(ak ak2) {
        int n2;
        if (ak2 == null) {
            return -10;
        }
        if (this.i != null && this.i.length >= 6) {
            return -11;
        }
        this.i = y.b(ak2, this.i);
        ak ak3 = ak2;
        y y2 = this;
        if (ak3 != null) {
            short s2 = ak3.m.a;
            for (int i2 = 0; i2 < y2.j.length; ++i2) {
                if (y2.j[i2].b.a != s2) continue;
                y2.j[i2].a = true;
            }
        }
        ak2.l = (n2 = this.m()) < 3;
        return 0;
    }

    public final int b(ak ak2) {
        if (ak2 == null || this.i == null) {
            return -10;
        }
        this.i = y.a(ak2, this.i);
        return 0;
    }

    private static ak[] a(ak akArray, ak[] akArray2) {
        if (akArray == null || akArray2 == null) {
            return null;
        }
        for (int i2 = 0; i2 < akArray2.length; ++i2) {
            if (akArray2[i2] != akArray) continue;
            if (akArray2.length == 1) {
                return null;
            }
            akArray = new ak[akArray2.length - 1];
            System.arraycopy(akArray2, 0, akArray, 0, i2);
            System.arraycopy(akArray2, i2 + 1, akArray, i2, akArray2.length - i2 - 1);
            return akArray;
        }
        return akArray2;
    }

    private static ak[] b(ak ak2, ak[] akArray) {
        if (akArray == null) {
            ak[] akArray2 = new ak[1];
            akArray = akArray2;
            akArray2[0] = ak2;
        } else {
            ak[] akArray3 = new ak[akArray.length + 1];
            System.arraycopy(akArray, 0, akArray3, 0, akArray.length);
            akArray3[akArray3.length - 1] = ak2;
            akArray = akArray3;
        }
        return akArray;
    }

    private ak[] B() {
        if (((y)((Object)byteArrayInputStream)).w == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(((y)((Object)byteArrayInputStream)).w);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        ak[] akArray = null;
        try {
            int n2 = dataInputStream.readShort();
            if (n2 > 0) {
                akArray = new ak[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    akArray[i2] = new ak(null);
                    akArray[i2].a(dataInputStream);
                }
            }
            ak[] akArray2 = akArray;
            return akArray2;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
        finally {
            ab.a(byteArrayInputStream);
            ab.a(dataInputStream);
        }
    }

    private void a(ak[] akArray) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            if (akArray == null) {
                dataOutputStream.writeShort(0);
            } else {
                dataOutputStream.writeShort(akArray.length);
                for (int i2 = 0; i2 < akArray.length; ++i2) {
                    akArray[i2].a(dataOutputStream);
                }
            }
            this.w = byteArrayOutputStream.toByteArray();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
        finally {
            ab.a(dataOutputStream);
            ab.a(byteArrayOutputStream);
        }
    }

    public final int c(ak ak2) {
        if (ak2 == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            if (this.i[i2] != ak2) continue;
            return i2;
        }
        return -1;
    }

    public final int d(ak ak2) {
        if (ak2 == null) {
            return -10;
        }
        ak[] akArray = this.B();
        if (akArray != null && akArray.length >= 50) {
            return -12;
        }
        ak2.l = false;
        akArray = y.b(ak2, akArray);
        this.a(akArray);
        return 0;
    }

    private int c(ak ak2, ak[] akArray) {
        if (ak2 == null || akArray == null) {
            return -10;
        }
        akArray = y.a(ak2, akArray);
        this.a(akArray);
        return 0;
    }

    public final int m() {
        if (this.i == null) {
            return 0;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            if (!this.i[i2].l) continue;
            ++n2;
        }
        return n2;
    }

    public final int n() {
        int n2 = 0;
        for (int i2 = 0; i2 < this.j.length; ++i2) {
            if (!this.j[i2].a) continue;
            ++n2;
        }
        return n2;
    }

    public final g a(g g2) {
        int n2;
        int n3 = 0;
        if (g2 != null) {
            for (n2 = 0; n2 < this.j.length; ++n2) {
                if (this.j[n2].b != g2 || !this.j[n2].a) continue;
                n3 = n2;
                break;
            }
        }
        n3 = (n3 + 1) % this.j.length;
        for (n2 = 0; n2 < this.j.length; ++n2) {
            if (this.j[n3].a) {
                return this.j[n3].b;
            }
            n3 = (n3 + 1) % this.j.length;
        }
        return null;
    }

    public final g b(g g2) {
        int n2;
        int n3 = 0;
        if (g2 != null) {
            for (n2 = 0; n2 < this.j.length; ++n2) {
                if (this.j[n2].b != g2 || !this.j[n2].a) continue;
                n3 = n2;
                break;
            }
        }
        n3 = (n3 - 1 + this.j.length) % this.j.length;
        for (n2 = 0; n2 < this.j.length; ++n2) {
            if (this.j[n3].a) {
                return this.j[n3].b;
            }
            n3 = (n3 - 1 + this.j.length) % this.j.length;
        }
        return null;
    }

    public final ak[] o() {
        if (this.i == null) {
            return null;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            if (!this.i[i2].l) continue;
            ++n2;
        }
        if (n2 == 0) {
            return null;
        }
        ak[] akArray = new ak[n2];
        n2 = 0;
        for (int i3 = 0; i3 < this.i.length; ++i3) {
            if (!this.i[i3].l) continue;
            akArray[n2] = this.i[i3];
            ++n2;
        }
        return akArray;
    }

    public static ak[] a(ak[] akArray, ak[] akArray2) {
        int n2;
        if (akArray == null) {
            return null;
        }
        if (akArray2 == null || akArray2.length == 0) {
            return akArray;
        }
        Vector vector = new Vector();
        block0: for (int i2 = 0; i2 < akArray.length; ++i2) {
            ak ak2 = akArray[i2];
            if (ak2 == null) continue;
            for (n2 = 0; n2 < akArray2.length; ++n2) {
                if (akArray2[n2] != null && akArray2[n2] == ak2) continue block0;
            }
            vector.addElement(ak2);
        }
        if (vector.size() == 0) {
            return null;
        }
        ak[] akArray3 = new ak[vector.size()];
        for (n2 = 0; n2 < akArray3.length; ++n2) {
            akArray3[n2] = (ak)vector.elementAt(n2);
        }
        return akArray3;
    }

    public final void a(s s2) {
        if (s2 == null) {
            return;
        }
        if (s2.d) {
            this.q = s2;
            return;
        }
        if (this.r == null) {
            this.r = new s[1];
            this.r[0] = s2;
            return;
        }
        for (int i2 = 0; i2 < this.r.length; ++i2) {
            if (this.r[i2].a != s2.a) continue;
            return;
        }
        s[] sArray = new s[this.r.length + 1];
        System.arraycopy(this.r, 0, sArray, 0, this.r.length);
        sArray[sArray.length - 1] = s2;
        this.r = sArray;
    }

    public final s g(int n2) {
        s s2 = null;
        if (this.q != null && this.q.a == n2) {
            s2 = this.q;
            this.q = null;
        } else if (this.r != null) {
            for (int i2 = 0; i2 < this.r.length; ++i2) {
                if (this.r[i2].a != n2) continue;
                s2 = this.r[i2];
                if (this.r.length == 1) {
                    this.r = null;
                    break;
                }
                s[] sArray = new s[this.r.length - 1];
                System.arraycopy(this.r, 0, sArray, 0, i2);
                System.arraycopy(this.r, i2 + 1, sArray, i2, this.r.length - i2 - 1);
                this.r = sArray;
                break;
            }
        }
        return s2;
    }

    public final boolean a(aw aw2) {
        if (aw2 == null) {
            return false;
        }
        if (this.g != null) {
            for (int i2 = 0; i2 < this.g.length; ++i2) {
                if (this.g[i2].z != aw2.z) continue;
                return false;
            }
        }
        aw2.e();
        aw2.B = this.f.B;
        aw2.C = this.f.C;
        aw2.i(2);
        aw2.a(false);
        if (this.g == null) {
            this.g = new aw[1];
            this.g[0] = aw2;
        } else {
            aw[] awArray = new aw[this.g.length + 1];
            System.arraycopy(this.g, 0, awArray, 0, this.g.length);
            awArray[awArray.length - 1] = aw2;
            this.g = awArray;
        }
        return true;
    }

    public final boolean h(int n2) {
        if (this.g == null) {
            return false;
        }
        for (int i2 = 0; i2 < this.g.length; ++i2) {
            if (this.g[i2].z != n2) continue;
            this.g[i2].C();
            if (this.g.length == 1) {
                this.g = null;
            } else {
                aw[] awArray = new aw[this.g.length - 1];
                System.arraycopy(this.g, 0, awArray, 0, i2);
                System.arraycopy(this.g, i2 + 1, awArray, i2, this.g.length - i2 - 1);
                this.g = awArray;
            }
            return true;
        }
        return false;
    }

    public final boolean c(g g2) {
        if (g2 == null || this.j == null) {
            return false;
        }
        for (int i2 = this.j.length - 1; i2 >= 0; --i2) {
            if (this.j[i2].b != g2) continue;
            return this.j[i2].a;
        }
        return false;
    }

    public final boolean i(int n2) {
        return (this.I & 1 << n2 - 1) != 0;
    }

    public final void a(int n2, boolean bl2) {
        this.I = (byte)(this.I | 1 << n2 - 1);
    }

    public final boolean j(int n2) {
        return (this.J & 1 << n2) != 0;
    }

    public final void b(int n2, boolean bl2) {
        if (bl2) {
            this.J = (byte)(this.J | 1 << n2);
            return;
        }
        this.J = (byte)(this.J & ~(1 << n2));
    }

    public final boolean e(ak ak2) {
        return ab.a(this.i, ak2);
    }

    public final void c(int n2, int n3, int n4) {
        this.v = new short[]{(short)n2, (short)n3, (short)n4};
    }
}

