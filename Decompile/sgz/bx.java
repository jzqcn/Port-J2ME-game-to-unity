/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class bx
extends j {
    private static int i = (game.a.b - 8) / 3;
    private static int j = (game.a.b << 3) / 10;
    private static int k = 164;
    private static int l = (game.a.c - k - 81) / 2;
    private static int[][] m = new int[][]{{j, k}, {j - game.a.b / 10, k + l}, {j, k + 2 * l}};
    private static int n = (game.a.b << 1) / 10;
    private static int[][] o = new int[][]{{n, k}, {n + game.a.b / 10, k + l}, {n, k + 2 * l}};
    private static int[] p = new int[]{15834779, 16335426, 11142150, 0xB51111, 16198956, 10885915};
    private static int[] q = new int[]{9888234, 4902651, 221088, 879531, 3259634, 944797};
    private static int[] r = new int[]{103, 105, 71, 72, 53, 59, 91, 92, 93, 76, 96, 73, 106};
    private int[] s = new int[2];
    private int t = 0;
    private int u = 0;
    private boolean v = false;
    private int w = 2;
    private aw x = null;
    private ak[] y = null;
    private aw z = null;
    private ak[] A = null;
    private ac[] B = null;
    private aw[] C = null;
    private boolean D = false;
    private Image E = null;
    private Image F = null;
    private Image[] G = null;
    private int H = 0;
    private int I = 0;
    private int J = 0;
    private boolean K = true;
    private boolean L = false;
    private Image M = null;
    private Image N = null;
    private Image O = null;
    private boolean P = false;
    private x Q = null;
    private x R = null;
    private aq S = null;
    private boolean T = false;
    private int U = -1;
    public int f = 2;
    private int V = 0;
    private static int[] W = ag.o;
    private Vector X = new Vector();
    private Vector Y = new Vector();
    private String Z = null;
    private Vector aa = null;
    private int ab = 0;
    private int ac = 0;
    private int ad = 0;
    public short g = 0;
    private short[] ae = null;
    private int af = 0;
    private static int ag = (73 - (ab.b + 2) - (p.length + ba.e.getHeight() + 4 << 1)) / 4;
    private int ah = 0;
    private static String[] ai;
    public static final String[] h;

    public bx(ak[] akArray, String string, int n2, int n3, boolean bl2, boolean bl3, ak[] akArray2, String string2, short[] sArray, boolean bl4) {
        super(3);
        this.y = akArray;
        this.H = n2;
        this.I = ba.C;
        this.J = n3;
        this.K = bl2;
        this.L = bl4;
        this.A = akArray2;
        boolean bl5 = this.D = akArray2 != null;
        if (string != null && !string.equals("")) {
            this.x = new aw(string);
        }
        if (string2 != null && !string2.equals("")) {
            this.z = new aw(string2);
        }
        this.ae = sArray;
    }

    public final void a() {
        super.a();
        ab.b(game.a.j, game.a.a);
        Object object = y.p.l;
        y.p.h();
        ((bj)object).k();
        ((bj)object).l();
        game.a.d();
        game.a.a(10);
        object = this;
        Object object2 = y.p.f;
        ((bx)object).s[0] = ((am)object2).B;
        ((bx)object).s[1] = ((am)object2).C;
        ((bx)object).w = ((am)object2).x();
        ((bx)object).t = ((aw)object2).M;
        ((bx)object).u = ((aw)object2).E();
        ((bx)object).v = ((aw)object2).F();
        object = this;
        object2 = ai.a("/battle.pak");
        ((bx)object).M = ab.b("/bg" + ((bx)object).H + ".png");
        if (((bx)object).M == null) {
            ((bx)object).M = ab.b("/bg0.png");
        }
        ((bx)object).Q = x.b("a_e0");
        ((bx)object).R = x.b("a_dead");
        ((bx)object).S = ((bx)object).R.a(1, false);
        ((bx)object).E = ((ai)object2).c("/arrow1.png");
        ((bx)object).N = ((ai)object2).c("/bg_battle.png");
        ((ai)object2).c("/crit.png");
        ((bx)object).F = ((ai)object2).c("/aphla.png");
        ((bx)object).G = new Image[9];
        for (int i2 = 0; i2 < ((bx)object).G.length; ++i2) {
            ((bx)object).G[i2] = ((ai)object2).c("zt_" + i2 + ".png");
        }
        ((bx)object).O = ((ai)object2).c("weak.png");
        game.a.a(20);
        this.j();
        this.k();
        game.a.a(60);
        this.h();
        this.B = new ac[this.A.length + this.y.length];
        this.t();
        game.a.a(80);
        ba.a(this.J, -1, ba.F);
        game.a.a(100);
        game.a.e();
        ab.a(game.a.j, game.a.a, this);
        this.i();
    }

    private void h() {
        this.C = new aw[this.A.length + this.y.length + 1 + (this.x == null ? 0 : 1)];
        int n2 = 0;
        int n3 = 0;
        while (n3 < this.A.length) {
            this.C[n2] = this.A[n3];
            ++n3;
            ++n2;
        }
        n3 = 0;
        while (n3 < this.y.length) {
            this.C[n2] = this.y[n3];
            ++n3;
            ++n2;
        }
        this.C[n2] = this.z;
        if (this.x != null) {
            this.C[++n2] = this.x;
        }
    }

    private void i() {
        int n2;
        long l2;
        this.a("\u53ec\u5524!");
        aw aw2 = new aw("a_e3");
        aw2.e();
        x x2 = x.b("a_e4");
        if (this.x == null) {
            Object object = new aw[this.y.length];
            for (int i2 = 0; i2 < ((aw[])object).length; ++i2) {
                object[i2] = new aw(x2);
                object[i2].c(0, 0);
                object[i2].B = this.y[i2].B;
                ((am)object[i2]).C = this.y[i2].C;
            }
            aw[] awArray = object;
            object = this;
            if (awArray != null && awArray.length != 0) {
                while (!bx.b(awArray)) {
                    l2 = System.currentTimeMillis();
                    for (n2 = 0; n2 < awArray.length; ++n2) {
                        if (awArray[n2] == null) continue;
                        awArray[n2].f();
                        if (game.a.a.k >= 15 || awArray[n2].D()) continue;
                        awArray[n2].f();
                    }
                    super.r();
                    ((j)object).a(game.a.j);
                    for (n2 = 0; n2 < awArray.length; ++n2) {
                        if (awArray[n2] == null) continue;
                        awArray[n2].a(game.a.j, awArray[n2].B, awArray[n2].C);
                    }
                    game.a.a.flushGraphics();
                    ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
                }
            }
            for (int i3 = 0; i3 < this.y.length; ++i3) {
                object = this.y[i3];
                if (object == null || ((ak)object).i()) continue;
                ((aw)object).e();
                ba.b(((aw)object).L);
                ((aw)object).a(0, true);
            }
            if (this.L) {
                int n3;
                for (n3 = 1; n3 < this.y.length; ++n3) {
                    for (n2 = n3; n2 < this.y.length; ++n2) {
                        if (this.y[n2].G().k() <= this.y[n2 - 1].G().k()) continue;
                        ak ak2 = this.y[n2 - 1];
                        this.y[n2 - 1] = this.y[n2];
                        this.y[n2] = ak2;
                    }
                }
                for (n3 = 0; n3 < this.y.length; ++n3) {
                    this.y[n3].B = o[n3][0];
                    this.y[n3].C = o[n3][1];
                }
                this.h();
                this.t();
            }
            this.e();
        } else {
            this.z.d(1, -1);
            aw2.c(0, 0);
            aw2.B = this.z.B;
            aw2.C = this.z.C - this.z.E / 2;
            this.Y.addElement(aw2);
            this.x.e();
            this.x.l(0);
            this.x.B = n - game.a.b / 10;
            this.x.C = k + l;
            aw2 = new aw(aw2.L);
            aw2.c(0, 0);
            aw2.B = this.x.B;
            aw2.C = this.x.C - this.x.E / 2;
            this.Y.addElement(aw2);
        }
        Object object = aw2;
        bx bx2 = this;
        if (object != null && (bx2.X.contains(object) || bx2.Y.contains(object))) {
            while (true) {
                l2 = System.currentTimeMillis();
                bx2.r();
                bx2.e();
                if (!bx2.X.contains(object) && !bx2.Y.contains(object)) break;
                ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
            }
        }
        this.z.d(2, 0);
        this.z.d(0, -1);
        if (this.x != null) {
            this.x.d(1, 0);
            this.x.d(0, -1);
        }
        this.a(new aw[]{this.z, this.x});
        object = x2;
        bx2 = this;
        aw[] awArray = new ak[bx2.A.length + (bx2.x == null ? 0 : bx2.y.length)];
        System.arraycopy(bx2.A, 0, awArray, 0, bx2.A.length);
        if (bx2.x != null) {
            System.arraycopy(bx2.y, 0, awArray, bx2.A.length, bx2.y.length);
        }
        for (n2 = 0; n2 < awArray.length; ++n2) {
            ak ak3 = awArray[n2];
            if (ak3 == null) continue;
            ak3.L = ak3.i() ? bx2.R : object;
            ak3.c(0, 0);
        }
        bx2.a(awArray);
        for (n2 = 0; n2 < awArray.length; ++n2) {
            aw aw3 = awArray[n2];
            if (aw3 == null) continue;
            aw3.e();
            ba.b(aw3.L);
            aw3.a(0, true);
        }
        bx2.e();
        ab.a(200L);
        this.a((String)null);
    }

    private void j() {
        if (this.z == null) {
            this.z = new aw(y.p.f.K + "s");
        }
        this.z.e();
        this.z.c(0, -1);
        this.z.B = j + game.a.b / 10;
        this.z.C = k + l;
        if (this.A == null) {
            this.A = y.p.o();
        }
        for (int i2 = 0; i2 < this.A.length; ++i2) {
            ak ak2 = this.A[i2];
            this.A[i2].B = m[i2][0];
            ak2.C = m[i2][1];
            ak2.S = false;
            ak2.i(1);
            ak2.o = 0;
            ak2.n = 0;
        }
    }

    private void k() {
        if (this.x != null) {
            this.x.B = n - game.a.b / 10;
            this.x.C = k + l;
        }
        for (int i2 = 0; i2 < this.y.length; ++i2) {
            ak ak2 = this.y[i2];
            this.y[i2].S = true;
            ak2.B = o[i2][0];
            ak2.C = o[i2][1];
            ak2.i(0);
        }
    }

    public final void b() {
        int n2;
        int n3;
        game.a.d();
        game.a.a(10);
        ba.e();
        this.M = null;
        this.y = null;
        this.R = null;
        this.Q = null;
        game.a.a(30);
        Object object = this;
        Object object2 = y.p.f;
        ((aw)object2).e();
        ((am)object2).B = ((bx)object).s[0];
        ((am)object2).C = ((bx)object).s[1];
        ((aw)object2).a(((bx)object).t, ((bx)object).u, -1, ((bx)object).v, true);
        ((am)object2).i(((bx)object).w);
        if (y.p.g != null) {
            for (n3 = 0; n3 < y.p.g.length; ++n3) {
                y.p.g[n3].B = ((am)object2).B;
                y.p.g[n3].C = ((am)object2).C;
            }
        }
        object2 = object;
        if (y.p.f.b(502)) {
            ak ak2 = ((bx)object2).A[0];
            for (n2 = 1; n2 < ((bx)object2).A.length; ++n2) {
                if (((bx)object2).A[n2].a >= ak2.a) continue;
                ak2 = ((bx)object2).A[n2];
            }
            ak2.a = ak2.c;
        }
        if (y.p.f.b(503)) {
            ak ak3 = ((bx)object2).A[0];
            for (n2 = 1; n2 < ((bx)object2).A.length; ++n2) {
                if (((bx)object2).A[n2].b >= ak3.b) continue;
                ak3 = ((bx)object2).A[n2];
            }
            ak3.b = ak3.d;
        }
        for (n3 = 0; n3 < ((bx)object).A.length; ++n3) {
            ((bx)object).A[n3].C();
        }
        game.a.a(50);
        this.A = null;
        game.a.a(60);
        ba.a(this.I, -1, ba.F);
        game.a.a(70);
        object = y.p.l;
        ((bj)object).a(y.p.b(((bj)object).b));
        game.a.a(80);
        ((bj)object).h();
        game.a.a(90);
        ((bj)object).i();
        game.a.a(100);
        game.a.e();
        super.b();
    }

    public final void a(Graphics graphics, int n2, int n3) {
        if (this.P) {
            game.a.a(graphics);
        }
        if (!this.P) {
            this.c(graphics);
            this.f(graphics);
            this.e(graphics);
        }
        int[] nArray = ab.a(graphics);
        graphics.clipRect(0, 58, game.a.b, game.a.c - 58 - 81);
        this.d(graphics);
        ab.a(graphics, nArray);
        if (this.f == 1) {
            ab.c(graphics, this.F, 0, 0, game.a.b, game.a.c);
        }
    }

    private void c(Graphics graphics) {
        if (this.M != null) {
            ab.a(graphics, this.M, 0, 0, Math.min(this.M.getWidth(), game.a.b), Math.min(this.M.getHeight(), game.a.c - 58 - 81), 0, this.ab, this.ac + 58, 20);
        }
    }

    private void d(Graphics graphics) {
        int n2;
        Graphics graphics2;
        am am2;
        Object object;
        block11: for (int i2 = 0; i2 < this.C.length; ++i2) {
            object = this.C[i2];
            if (object == null) continue;
            if (((am)object).A == 3 && ((ak)object).i()) {
                this.S.a(graphics, ((am)object).B, ((am)object).C, ((am)object).x() == 0);
            } else {
                ((aw)object).a(graphics, ((am)object).B, ((am)object).C);
            }
            if (((am)object).A != 3) continue;
            am2 = (ak)object;
            graphics2 = graphics;
            object = this;
            if (am2 == null || ((ak)am2).n == 0 || ((ak)am2).i()) continue;
            switch (((ak)am2).n) {
                case 1: {
                    n2 = 0;
                    break;
                }
                case 2: {
                    n2 = 1;
                    break;
                }
                case 4: {
                    n2 = 2;
                    break;
                }
                case 8: {
                    n2 = 3;
                    break;
                }
                case 16: {
                    n2 = 4;
                    break;
                }
                case 32: {
                    n2 = 5;
                    break;
                }
                case 128: {
                    n2 = 6;
                    break;
                }
                case 256: {
                    n2 = 7;
                    break;
                }
                case 512: {
                    n2 = 8;
                    break;
                }
                default: {
                    continue block11;
                }
            }
            if (((bx)object).G[n2] == null) continue;
            if (am2.x() == 1) {
                graphics2.drawImage(((bx)object).G[n2], am2.B - am2.D / 2, am2.C - am2.E, 36);
                continue;
            }
            graphics2.drawImage(((bx)object).G[n2], am2.B + am2.D / 2, am2.C - am2.E, 40);
        }
        graphics2 = graphics;
        object = this;
        for (n2 = 0; n2 < ((bx)object).X.size(); ++n2) {
            am2 = (am)((bx)object).X.elementAt(n2);
            am2.a(graphics2, am2.B, am2.C);
        }
        graphics2 = graphics;
        object = this;
        for (n2 = 0; n2 < ((bx)object).Y.size(); ++n2) {
            am2 = (am)((bx)object).Y.elementAt(n2);
            am2.a(graphics2, am2.B, am2.C);
        }
    }

    private void e(Graphics graphics) {
        int n2 = game.a.c - 81;
        this.af = (this.af + 1) % 10;
        ab.c(graphics, this.N, 0, n2, game.a.b, 81);
        ag.a(graphics, W, 0, n2, game.a.b, 81);
        int n3 = 0;
        int n4 = 4;
        while (n3 < 3) {
            int n5 = n2;
            int n6 = n4;
            int n7 = n3;
            Graphics graphics2 = graphics;
            Object object = this;
            if (n7 < ((bx)object).A.length) {
                int n8 = n6 + game.a.b / 6;
                object = ((bx)object).A[n7];
                ab.a(graphics2, 0, 0xFFFFFF, ((am)object).F, n8, n5 += 4, 17);
                n7 = i * 3 / 4;
                ab.a(graphics2, n6 += (i - n7) / 2, n5 += ab.b + 2 + ag, n7, 0, p, ((ak)object).g());
                ab.b(graphics2, ba.e, n8, n5 += p.length + 2, 17);
                ab.b(graphics2, ba.e, ((ak)object).p(), n8 - ba.f / 2, n5, 24);
                ab.b(graphics2, ba.e, ((ak)object).c, n8 + ba.f / 2, n5, 20);
                ab.a(graphics2, n6, n5 += ba.e.getHeight() + ag + 1, n7, 0, q, ((ak)object).h());
                ab.b(graphics2, ba.e, n8, n5 += p.length + 2, 17);
                ab.b(graphics2, ba.e, ((ak)object).k(), n8 - ba.f / 2, n5, 24);
                ab.b(graphics2, ba.e, ((ak)object).d, n8 + ba.f / 2, n5, 20);
                ba.e.getHeight();
            }
            if (n3 == this.U) {
                graphics.setColor(this.af < 5 ? 16755968 : 16776871);
                graphics.drawRect(n4 + i / 16, n2 + 4, i * 15 / 16, 73);
                graphics.drawRect(n4 + i / 16 - 1, n2 + 4 - 1, i * 15 / 16 + 2, 75);
            }
            ++n3;
            n4 += i;
        }
    }

    private void f(Graphics graphics) {
        graphics.setColor(2954256);
        graphics.fillRect(0, 0, game.a.b, 58);
        ag.a(graphics, W, 0, 0, game.a.b, 58);
        ab.a(game.a.j, 0, 0xFFFF00, this.Z, game.a.d, 29 - ab.b / 2, 17);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean c() {
        boolean bl2;
        this.V = 0;
        bx bx2 = this;
        if (bx.d(bx2.y)) {
            void var1_8;
            int n2;
            Object object;
            int n3;
            bx bx3;
            void var1_3;
            void var4_13;
            bx bx4 = bx2;
            bx4.a("\u6218\u6597\u80dc\u5229!");
            if (bx4.x != null) {
                aw[] awArray = new aw[2];
                aw[] awArray2 = awArray;
                awArray[0] = bx4.x;
                awArray2[1] = bx4.z;
                bx4.x.c(2, 0);
            } else {
                aw[] awArray = new aw[1];
                aw[] awArray3 = awArray;
                awArray[0] = bx4.z;
            }
            bx4.z.c(5, 0);
            bx4.a((aw[])var4_13);
            bx4.f = 1;
            int[] nArray = new int[bx4.A.length];
            boolean bl3 = false;
            while (var1_3 < nArray.length) {
                int n4;
                ak ak2 = bx4.A[var1_3];
                bx3 = bx4;
                if (ak2 == null || ak2.i() || ak2.j() == 30) {
                    n4 = 0;
                } else {
                    n3 = 0;
                    for (int i2 = 0; i2 < bx3.y.length; ++i2) {
                        object = bx3.y[i2];
                        if (object == null || ((ak)object).j() + 10 <= ak2.j()) continue;
                        int n5 = ((ak)object).u();
                        if (ak2.j() - 5 > ((ak)object).j()) {
                            n5 -= (ak2.j() - 5 - ((ak)object).j()) * n5 / 5;
                        }
                        n3 += n5;
                    }
                    n3 /= bx3.A.length;
                    if (bh.a) {
                        n3 <<= 1;
                    }
                    n4 = Math.max(0, n3);
                }
                nArray[var1_3] = n4;
                ++var1_3;
            }
            int[] nArray2 = new int[nArray.length];
            int[] nArray3 = new int[bx4.A.length];
            for (n2 = 0; n2 < nArray3.length; ++n2) {
                nArray3[n2] = ab.a.stringWidth(bx4.A[n2].F);
            }
            n2 = ab.a.stringWidth(y.p.f.F);
            int n6 = 0;
            bx3 = bx4;
            int n7 = Math.max(0, bx3.g);
            Graphics graphics = game.a.j;
            int n8 = n7;
            int n9 = Math.max(1, n7 / 10);
            int n10 = Math.max(ba.e.getHeight(), ba.s.getHeight());
            int n11 = Math.max(ab.b, ak.p.length + n10);
            int n12 = game.a.b / 4;
            int n13 = (game.a.c - n11 * 6) / 7;
            game.a.b();
            while (true) {
                int n14;
                long l2 = System.currentTimeMillis();
                int n15 = game.a.a();
                if (n8 > 0) {
                    y.p.o += Math.min(n9, n8);
                    n8 -= n9;
                }
                for (n14 = 0; n14 < nArray2.length; ++n14) {
                    nArray2[n14] = ab.c(nArray2[n14], nArray[n14]);
                    bx4.A[n14].j += nArray[n14] - nArray2[n14];
                }
                n6 = ab.c(n6, 10);
                y.p.f.Z += 10 - n6;
                boolean bl4 = true;
                for (n14 = 0; n14 < nArray2.length; ++n14) {
                    if (nArray[n14] == nArray2[n14]) continue;
                    bl4 = false;
                    break;
                }
                if (bl4) {
                    bx bx5 = bx4;
                    for (n3 = 0; n3 < bx5.A.length; ++n3) {
                        ak ak3 = bx5.A[n3];
                        if (ak3 == null || ak3.j() >= 30 || ak3.j < ak3.k) continue;
                        String string = ak3.F;
                        Object object2 = object = (Object)ak3.l();
                        ak ak4 = ak3;
                        Graphics graphics2 = game.a.j;
                        bx bx6 = bx5;
                        int n16 = Math.max(ab.b + 2, ba.g.getHeight()) * 5 + 8;
                        int n17 = game.a.b;
                        int n18 = (game.a.b - n17) / 2;
                        int n19 = (game.a.c - n16) / 2;
                        for (int i3 = -1; i3 < 10; ++i3) {
                            int n20 = n16;
                            int n21 = n17;
                            int n22 = n19;
                            int n23 = n18;
                            int n24 = i3;
                            Object object3 = object2;
                            ak ak5 = ak4;
                            Graphics graphics3 = graphics2;
                            graphics3.setColor(2455690);
                            graphics3.fillRect(n23, n22, n21, n20);
                            graphics3.setColor(0xFFFF00);
                            int n25 = Math.max(ba.g.getHeight(), ab.b + 2);
                            int n26 = 0;
                            int n27 = n22 + 4 + n25 / 2;
                            block20: for (int i4 = 0; i4 < 10; ++i4) {
                                String string2;
                                switch (i4) {
                                    case 0: {
                                        string2 = ak5.F;
                                        break;
                                    }
                                    case 1: {
                                        string2 = "\u7b49\u7ea7";
                                        n26 = ak5.j();
                                        break;
                                    }
                                    case 2: {
                                        string2 = "\u751f\u547d";
                                        n26 = ak5.c;
                                        break;
                                    }
                                    case 3: {
                                        string2 = "\u5185\u529b";
                                        n26 = ak5.d;
                                        break;
                                    }
                                    case 4: {
                                        string2 = "\u653b\u51fb";
                                        n26 = ak5.e;
                                        break;
                                    }
                                    case 5: {
                                        string2 = "\u9632\u5fa1";
                                        n26 = ak5.f;
                                        break;
                                    }
                                    case 6: {
                                        string2 = "\u654f\u6377";
                                        n26 = ak5.g;
                                        break;
                                    }
                                    case 7: {
                                        string2 = "\u667a\u6167";
                                        n26 = ak5.h;
                                        break;
                                    }
                                    case 8: {
                                        string2 = "\u6210\u957f";
                                        n26 = ak5.v();
                                        break;
                                    }
                                    case 9: {
                                        string2 = "\u4eb2\u5bc6";
                                        n26 = ak5.d() / 100;
                                        break;
                                    }
                                    default: {
                                        continue block20;
                                    }
                                }
                                int n28 = i4 % 2 == 0 ? n23 + 4 + 2 : n23 + n21 / 2;
                                ab.a(graphics3, 0, 0xFFFF00, string2, n28, n27 - ab.b / 2, 20);
                                n28 += ab.a.stringWidth(string2) + 1;
                                if (i4 != 0) {
                                    if (i4 <= n24) {
                                        ab.b(graphics3, ba.e, n26, n28, n27, 6);
                                        ab.a(graphics3, ba.i, 5, n28 += (n26 + "").length() * ba.f + 1, n27, 6);
                                        ab.a(graphics3, ba.g, (int)(i4 == 1 ? true : object3[i4 - 2]), n28 += ba.i.getHeight(), n27, 6, true);
                                    } else {
                                        ab.b(graphics3, ba.e, n26 - (i4 == 1 ? 1 : (int)object3[i4 - 2]), n28, n27, 6);
                                    }
                                }
                                if (i4 % 2 == 0) continue;
                                n27 += n25;
                            }
                            ag.b(graphics3, ag.o, n23, n22, n21, n20);
                            game.a.a.flushGraphics();
                            ab.a(800L);
                        }
                        by by2 = ba.c((int)object2[8]);
                        if (by2 != null) {
                            new ax(ak4.F + "\u4e60\u5f97\u4e86#0000ff" + by2.g + "#!").d();
                        }
                        bx.a(string, ak3, (int)object[9]);
                    }
                    if (y.p.f.X < 30 && y.p.f.Z >= y.p.f.Y) {
                        bu bu2 = y.p.f;
                        if (bu2.X < 30) {
                            bu2.Z = 0;
                            ++bu2.X;
                            bu2.Y = bu2.Y * 12 / 10;
                        }
                    }
                    if (n15 == 53) break;
                }
                ab.c(graphics, bx4.F, 0, 0, game.a.b, game.a.c);
                n15 = n13;
                ab.a(graphics, 0, 0xFFFFFF, "\u91d1\u94b1:" + y.p.o, game.a.b / 3, n15, 17);
                ab.a(graphics, 0, 0xFFFF00, "+" + n7, (game.a.b << 1) / 3, n15, 17);
                ab.a(graphics, 0, 0xFFFFFF, "\u7ecf\u9a8c\u503c:", game.a.b / 3, n15 += n11 + n13, 17);
                ab.a(graphics, 0, 0xFF0000, y.p.f.F, game.a.b / 3, (n15 += n11 + n13) + n11 / 2 - ab.b / 2, 17);
                ab.a(graphics, ba.e, 10, game.a.b / 3 + n2 / 2 + 2, n15 + n11 / 2, 6, true);
                graphics.drawImage(ba.s, game.a.b * 3 / 4, n15 + n10, 40);
                ab.b(graphics, ba.e, y.p.f.X, game.a.b * 3 / 4, n15 + n10, 36);
                ab.a(graphics, game.a.b * 3 / 4 - n12 / 2, n15 + n10, n12, 0, ak.p, y.p.f.Z % y.p.f.Y * 100 / y.p.f.Y);
                n15 += n11 + n13;
                int n29 = 0;
                while (n29 < bx4.A.length) {
                    ak ak6 = bx4.A[n29];
                    if (ak6 != null && !ak6.i() && ak6.j() < 30) {
                        ab.a(graphics, 0, 0xFFFFFF, ak6.F, game.a.b / 3, n15 + n11 / 2 - ab.b / 2, 17);
                        ab.a(graphics, ba.e, nArray[n29], game.a.b / 3 + nArray3[n29] / 2 + 2, n15 + n11 / 2, 6, true);
                        graphics.drawImage(ba.s, game.a.b * 3 / 4, n15 + n10, 40);
                        ab.b(graphics, ba.e, ak6.j(), game.a.b * 3 / 4, n15 + n10, 36);
                        ab.a(graphics, game.a.b * 3 / 4 - n12 / 2, n15 + n10, n12, 0, ak.p, ak6.j % ak6.k * 100 / ak6.k);
                    }
                    ++n29;
                    n15 += n11 + n13;
                }
                game.a.a.flushGraphics();
                l2 = Math.max(5L, 33L - (System.currentTimeMillis() - l2));
                ab.a(l2);
            }
            bl[] blArray = bx4.q();
            if (blArray != null) {
                for (int i5 = 0; i5 < blArray.length; ++i5) {
                    bl bl5 = blArray[i5];
                    if (bl5 == null) continue;
                    y.p.a(bl5, 1);
                    new ax("\u5f97\u5230:" + bl5.g).d();
                }
            }
            if (bx4.aa == null) return true;
            boolean bl6 = false;
            while (var1_8 < bx4.aa.size()) {
                ak ak7 = (ak)bx4.aa.elementAt((int)var1_8);
                bx4.b(ak7);
                ++var1_8;
            }
            return true;
        }
        if (bx.d(bx2.A)) {
            bl2 = bx2.p();
        } else {
            if (bx2.T) {
                bx2.T = false;
                bx bx7 = bx2;
                int n30 = ak.a(bx7.y);
                int n32 = ak.a(bx7.A);
                n32 = 50 - (n32 - n30) * 5 / 100;
                if (ab.d(100) <= n32) {
                    bx2.f = 3;
                    new ax("\u9003\u8dd1\u6210\u529f", 2000L).d();
                    return true;
                }
                new ax("\u9003\u8dd1\u5931\u8d25", 2000L).d();
            }
            bl2 = false;
        }
        if (bl2) {
            return true;
        }
        this.l();
        return false;
    }

    private void l() {
        bx bx2 = this;
        this.U = -1;
        Object object = new p(bx2);
        ((j)object).d();
        for (int i2 = 0; i2 < this.y.length; ++i2) {
            if (this.y[i2] == null || this.y[i2].i()) continue;
            int n2 = i2;
            bx2 = this;
            object = bx2.y[n2];
            if (object == null) continue;
            bx2.a(((am)object).F + "(" + bl.a(((ak)object).m.h) + ")");
            by by2 = ((ak)object).c();
            ak[] akArray = by2.d == 1 && ab.c(100) < 70 && by2.l == 1 ? new ak[]{bx.b(bx2.A)} : bx.a(by2.d == 1 ? bx2.A : bx2.y, by2.l == 1 ? 1 : bx2.A.length);
            object = new ac(bx2, (ak)object, by2, akArray);
            bx2.a((ac)object);
            bx2.o();
            bx2.a((String)null);
        }
        this.n();
    }

    private void m() {
        if (this.ad <= 0) {
            return;
        }
        --this.ad;
        if (this.ad <= 0) {
            this.ab = 0;
            this.ac = 0;
            return;
        }
        this.ab = -this.ab;
        this.ac = -this.ac;
    }

    private void n() {
        this.U = -1;
        for (int i2 = 0; i2 < this.B.length; ++i2) {
            boolean bl2;
            ac ac2 = this.B[i2];
            if (ac2 == null) continue;
            ak ak2 = ac2.a;
            bx bx2 = this;
            if (ak2 == null || ak2.i() || ak2.n == 0 || ak2.o <= 0) {
                bl2 = false;
            } else {
                boolean bl3;
                Object object;
                --ak2.o;
                boolean bl4 = false;
                int n2 = 0;
                switch (ak2.n) {
                    case 16: {
                        n2 = -ak2.d / 10;
                        ak2.d(n2);
                        break;
                    }
                    case 2: {
                        n2 = -ak2.c / 10;
                        ak2.a(n2);
                        break;
                    }
                    case 32: {
                        object = bx.a(ab.c(100) > 50 ? bx2.A : bx2.y);
                        am am2 = object;
                        object = ak2;
                        bx bx3 = bx2;
                        if (object != null && am2 != null) {
                            bx3.a((ak)object, (ak)am2, ba.c(2001), true);
                        }
                        bl4 = true;
                        break;
                    }
                    case 8: {
                        bl4 = true;
                    }
                }
                if (n2 != 0) {
                    object = bx.a(n2, ba.g, ak2.B, ak2.C);
                    bx2.X.addElement(object);
                    bx2.o();
                }
                if (ak2.i()) {
                    object = bx2.R.a(0, ak2.x() == 0);
                    bx2.a((aq)object, 0, ak2.B, ak2.C);
                }
                if (ak2.o <= 0) {
                    ak2.n = 0;
                }
                bl2 = bl3 = bl4;
            }
            if (!bl2) {
                ac2.a();
            }
            this.B[i2] = null;
            bx2 = this;
            if (!(bx.d(bx2.y) ? true : bx.d(bx2.A))) continue;
            return;
        }
    }

    private void o() {
        if (this.X.isEmpty() && this.Y.isEmpty()) {
            return;
        }
        while (true) {
            long l2 = System.currentTimeMillis();
            this.r();
            this.e();
            if (this.X.isEmpty() && this.Y.isEmpty()) break;
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
        }
    }

    private int a(int n2) {
        if (++n2 < 0) {
            n2 = 0;
        }
        while (n2 < this.A.length) {
            if (!this.A[n2].i()) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static bs a(int n2, int n3, int n4, int n5) {
        String string = bl.b(n2);
        return bx.a(string, n3, n4);
    }

    private static bl b(int n2) {
        bm bm2 = new bm(n2);
        q q2 = new q(bm2, game.a.b / 8, game.a.c / 8, game.a.b * 3 / 4, game.a.c * 3 / 4);
        q2.d();
        return bm2.b();
    }

    /*
     * Unable to fully structure code
     */
    private ak[] a(ak[] var1_1, boolean var2_2, int var3_3, bl var4_4) {
        if (var1_1 == null) {
            return null;
        }
        var7_5 = bx.a(var1_1, -1, var2_2);
        if (var7_5 == -1) {
            return null;
        }
        var8_6 = bx.a(var1_1, var7_5, var3_3, var2_2);
        while (true) {
            var5_7 = System.currentTimeMillis();
            var9_8 = game.a.a();
            switch (var9_8) {
                case -7: {
                    return null;
                }
                case 50: {
                    var12_12 = var2_2;
                    var11_10 = var7_5;
                    var10_9 = var1_1;
                    if (var1_1 != null) ** GOTO lbl20
                    v0 = -1;
                    ** GOTO lbl29
lbl20:
                    // 1 sources

                    var13_15 = (var11_10 - 1 + ((ak[])var10_9).length) % ((ak[])var10_9).length;
                    for (var15_20 = 0; var15_20 < ((ak[])var10_9).length; ++var15_20) {
                        var14_18 = var10_9[var13_15];
                        if (var14_18 == null || !var12_12 && var14_18.i()) ** GOTO lbl26
                        v0 = var13_15;
                        ** GOTO lbl29
lbl26:
                        // 1 sources

                        var13_15 = (var13_15 - 1 + ((ak[])var10_9).length) % ((ak[])var10_9).length;
                    }
                    v0 = var11_10;
lbl29:
                    // 3 sources

                    var7_5 = v0;
                    var8_6 = bx.a(var1_1, var7_5, var3_3, var2_2);
                    break;
                }
                case 56: {
                    var7_5 = bx.a(var1_1, var7_5, var2_2);
                    var8_6 = bx.a(var1_1, var7_5, var3_3, var2_2);
                    break;
                }
                case 53: {
                    return var8_6;
                }
            }
            this.r();
            this.a(game.a.j);
            if (var8_6 != null) {
                for (var9_8 = 0; var9_8 < var8_6.length; ++var9_8) {
                    if (var8_6[var9_8] == null) continue;
                    var13_16 = var4_4;
                    var12_13 = var8_6[var9_8];
                    var11_11 = game.a.j;
                    var10_9 = this;
                    if (var10_9.E == null || var12_13 == null) continue;
                    var14_19 = var13_16 != null && var13_16.f == 3 && (bl.a(((by)var13_16).b, var12_13.m.h) != false || bl.b(((by)var13_16).b, var12_13.m.h) != false);
                    var10_9.ah = (var10_9.ah + 1) % 20;
                    var16_21 = var12_13.C - var12_13.E / 2;
                    switch (var12_13.x()) {
                        case 0: {
                            var15_20 = var12_13.B + var12_13.D / 2;
                            if (var14_19 && var10_9.ah < 10) {
                                super.a((Graphics)var11_11, var13_16, var12_13, var15_20, var16_21, 6);
                                break;
                            }
                            var11_11.drawImage(var10_9.E, var15_20, var16_21, 6);
                            break;
                        }
                        case 1: {
                            var15_20 = var12_13.B - var12_13.D / 2;
                            if (var14_19 && var10_9.ah < 10) {
                                super.a((Graphics)var11_11, var13_16, var12_13, var15_20, var16_21, 10);
                                break;
                            }
                            ab.a((Graphics)var11_11, var10_9.E, 2, var15_20, var16_21, 10);
                        }
                    }
                    if (var12_13.A != 3) continue;
                    v1 = var11_11;
                    var11_11 = var12_13;
                    var10_9 = v1;
                    if (var11_11 == null) continue;
                    var12_14 = var11_11.B - 20;
                    var13_17 = var11_11.C - 7;
                    var10_9.setColor(13245467);
                    var10_9.fillRect(var12_14 + 1, var13_17 + 1, 40 * var11_11.g() / 100 - 2, 5);
                    var10_9.setColor(0);
                    var10_9.drawRect(var12_14, var13_17, 39, 6);
                }
                if (var8_6.length == 1 && var8_6[0] != null) {
                    this.a(var8_6[0].F + "[ " + bl.a(var8_6[0].m.h) + " ]");
                }
            }
            game.a.a.flushGraphics();
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - var5_7)));
        }
    }

    private static ak[] a(ak[] akArray, int n2, int n3, boolean bl2) {
        if (akArray == null || n3 <= 0) {
            return null;
        }
        Vector vector = new Vector();
        int n4 = 0;
        for (int i2 = 0; i2 < akArray.length; ++i2) {
            ak ak2 = akArray[n2];
            if (!ak2.i() || bl2) {
                vector.addElement(ak2);
                if (++n4 == n3) break;
            }
            n2 = (n2 + 1) % akArray.length;
        }
        if (vector.size() == 0) {
            return null;
        }
        Object[] objectArray = new ak[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private void a(Graphics graphics, bl bl2, ak ak2, int n2, int n3, int n4) {
        if (this.O == null || bl2 == null || bl2.f != 3 || ak2 == null) {
            return;
        }
        if (bl.a(((by)bl2).b, ak2.m.h)) {
            ab.a(graphics, this.O, 0, 0, this.O.getWidth() / 2, this.O.getHeight(), 0, n2, n3, n4);
            return;
        }
        if (bl.b(((by)bl2).b, ak2.m.h)) {
            ab.a(graphics, this.O, this.O.getWidth() / 2, 0, this.O.getWidth() / 2, this.O.getHeight(), 0, n2, n3, n4);
        }
    }

    private static ak a(ak[] object) {
        if ((object = bx.c((ak[])object)) == null || ((Vector)object).size() == 0) {
            return null;
        }
        int n2 = ab.c(((Vector)object).size());
        return (ak)((Vector)object).elementAt(n2);
    }

    private static ak b(ak[] akArray) {
        if (akArray == null) {
            return null;
        }
        ak ak2 = null;
        for (int i2 = 0; i2 < akArray.length; ++i2) {
            if (akArray[i2] == null || akArray[i2].i()) continue;
            if (ak2 == null) {
                ak2 = akArray[i2];
            }
            if (akArray[i2].j() >= ak2.j()) continue;
            ak2 = akArray[i2];
        }
        return ak2;
    }

    private static ak[] a(ak[] object, int n2) {
        if ((object = bx.c((ak[])object)) == null || ((Vector)object).size() == 0) {
            return null;
        }
        if (n2 >= ((Vector)object).size()) {
            ak[] akArray = new ak[((Vector)object).size()];
            for (int i2 = 0; i2 < akArray.length; ++i2) {
                akArray[i2] = (ak)((Vector)object).elementAt(i2);
            }
            return akArray;
        }
        ak[] akArray = new ak[n2];
        for (int i3 = 0; i3 < akArray.length; ++i3) {
            int n3 = ab.c(((Vector)object).size());
            akArray[i3] = (ak)((Vector)object).elementAt(n3);
            ((Vector)object).removeElementAt(n3);
        }
        return akArray;
    }

    private static Vector c(ak[] akArray) {
        if (akArray == null || akArray.length == 0) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = akArray.length - 1; i2 >= 0; --i2) {
            if (akArray[i2] == null || akArray[i2].i()) continue;
            vector.addElement(akArray[i2]);
        }
        return vector;
    }

    private static int a(ak[] akArray, int n2, boolean bl2) {
        if (akArray == null) {
            return -1;
        }
        n2 = (n2 + 1) % akArray.length;
        for (int i2 = 0; i2 < akArray.length; ++i2) {
            ak ak2 = akArray[n2];
            if (ak2 != null && (bl2 || !ak2.i())) {
                return n2;
            }
            n2 = (n2 + 1) % akArray.length;
        }
        return n2;
    }

    private static boolean d(ak[] akArray) {
        if (akArray == null) {
            return true;
        }
        for (int i2 = 0; i2 < akArray.length; ++i2) {
            if (akArray[i2] == null || akArray[i2].i()) continue;
            return false;
        }
        return true;
    }

    private boolean p() {
        this.f = 2;
        this.a("\u6218\u6597\u5931\u8d25!");
        this.z.c(6, 0);
        this.a(this.z);
        int n2 = bh.a(0);
        if (n2 != 0) {
            for (n2 = 0; n2 < this.y.length; ++n2) {
                if (this.y[n2] == null || this.y[n2].i()) continue;
                this.y[n2].a /= 2;
            }
            for (n2 = 0; n2 < this.A.length; ++n2) {
                for (int i2 = 0; i2 < 2; ++i2) {
                    this.A[n2].l();
                }
                this.A[n2].n();
            }
            return false;
        }
        for (n2 = 0; n2 < this.A.length; ++n2) {
            this.A[n2].a(1);
        }
        return true;
    }

    private static void a(String string, ak ak2, int n2) {
        if (n2 < 0) {
            return;
        }
        g g2 = ba.f(n2);
        if (g2 == null) {
            return;
        }
        Object object = x.b(g2.d);
        if (object == null) {
            return;
        }
        if ((object = ((x)object).a(0, false)) == null) {
            return;
        }
        Graphics graphics = game.a.j;
        aq aq2 = ak2.G();
        int n3 = (game.a.b - 100) / 2;
        int n4 = (game.a.c - 100) / 2;
        Image image = ab.b("/bg_pets.png");
        for (int i2 = 10; i2 >= 0; --i2) {
            if (image != null) {
                graphics.drawImage(image, n3 + 50, n4, 24);
                ab.a(graphics, image, 2, n3 + 50, n4, 20);
            } else {
                graphics.setColor(9727058);
                graphics.fillRect(n3, n4, 100, 100);
            }
            aq2.a(graphics, n3 + 50, n4 + 50 + ak2.E / 2);
            game.a.a.flushGraphics();
            ab.a((long)(i2 * 50));
            if (image != null) {
                graphics.drawImage(image, n3 + 50, n4, 24);
                ab.a(graphics, image, 2, n3 + 50, n4, 20);
            } else {
                graphics.setColor(9727058);
                graphics.fillRect(n3, n4, 100, 100);
            }
            ((aq)object).a(graphics, n3 + 50, n4 + 50 + g2.f / 2);
            game.a.a.flushGraphics();
            ab.a((long)(i2 * 50));
        }
        if (image != null) {
            graphics.drawImage(image, n3 + 50, n4, 24);
            ab.a(graphics, image, 2, n3 + 50, n4, 20);
        } else {
            graphics.setColor(9727058);
            graphics.fillRect(n3, n4, 100, 100);
        }
        ((aq)object).a(graphics, n3 + 50, n4 + 50 + g2.f / 2);
        game.a.a.flushGraphics();
        ab.a(2000L);
        new ax("#00cc00" + string + "#\u8fdb\u5316\u6210#00cc00" + g2.b + "#\u4e86!").d();
    }

    private bl[] q() {
        if (this.ae == null) {
            return null;
        }
        bl[] blArray = new bl[this.ae.length];
        for (int i2 = 0; i2 < this.ae.length; ++i2) {
            blArray[i2] = ba.d(this.ae[i2]);
        }
        return blArray;
    }

    private void a(ak ak2, ak ak3, by by2, boolean bl2) {
        Graphics graphics;
        Object object;
        int n2;
        int n3;
        if (ak2 == null || by2 == null || ak3 == null) {
            return;
        }
        if (ak3.i()) {
            if (this.a(ak2)) {
                this.a("\u76ee\u6807\u6b7b\u4ea1,\u653e\u5f03\u653b\u51fb");
                return;
            }
            ak3 = bx.a(this.A);
        }
        ak2.d(-by2.c);
        boolean bl3 = ak2.o();
        if (bl3) {
            this.P = true;
            x x2 = x.b("a_e1");
            if (x2 != null) {
                aq aq2 = x2.a(0, false);
                this.a(aq2, 0, ak2.B, ak2.C - ak2.E / 2);
            }
            this.P = false;
            this.e();
        }
        int n4 = ak2.B;
        int n5 = ak2.C;
        if (!bl2) {
            int n6;
            int n7;
            if (ak2.L.a(4, ak2.S) != null) {
                ak2.l(4);
            }
            if (ak2.x() == 0) {
                n7 = ak3.B - 50;
                n6 = ak3.C;
            } else {
                n7 = ak3.B + 50;
                n6 = ak3.C;
            }
            n3 = n6;
            n2 = n7;
            ak ak4 = ak2;
            object = this;
            graphics = game.a.j;
            while (ak4.B != n2 || ak4.C != n3) {
                long l2 = System.currentTimeMillis();
                super.r();
                ak4.B = ab.c(ak4.B, n2);
                ak4.C = ab.c(ak4.C, n3);
                super.c(graphics);
                super.d(graphics);
                game.a.a.flushGraphics();
                ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
            }
            super.t();
            this.a(game.a.j);
            game.a.a.flushGraphics();
        }
        n3 = 1;
        n2 = 0;
        boolean bl4 = true;
        object = ak2;
        ((aw)object).a(1, 0, 0, ((aw)object).S, true);
        boolean bl5 = true;
        boolean bl6 = bl3;
        by by3 = by2;
        ak ak5 = ak3;
        ak ak6 = ak2;
        object = this;
        if (ak6 != null && ak5 != null && !ak5.i()) {
            int n8;
            graphics = game.a.j;
            int n9 = -1;
            int n10 = n8 = ak6.G() == null ? 1 : ak6.G().l();
            while (!ak6.B()) {
                long l3 = System.currentTimeMillis();
                super.r();
                super.m();
                if (ak6.D() && n9 != ak6.E() && bl5) {
                    bs bs2;
                    ++((bx)object).V;
                    ak5.c(3, 0);
                    ak5.d(0, -1);
                    n9 = ak6.E();
                    aw aw2 = new aw(((bx)object).Q);
                    aw2.c(0, 0);
                    aw2.B = ak5.B;
                    aw2.C = ak5.C - ak5.E / 2;
                    ((bx)object).Y.addElement(aw2);
                    int n11 = by3.a(ak6, ak5, bl6) / n8;
                    if (n11 >= 0) {
                        ak5.a(-n11);
                        bl5 = true;
                        bs2 = bx.a(-n11, ba.g, ak5.B, ak5.C);
                    } else {
                        bs2 = bx.b(n11, ak5.B, ak5.C, ak6.x());
                    }
                    ((bx)object).X.addElement(bs2);
                    if (bl6) {
                        int n12 = 5;
                        n12 = 0;
                        n12 = 5;
                        Object object2 = object;
                        ((bx)object).ab = 5;
                        ((bx)object2).ac = 0;
                        ((bx)object2).ad = 5;
                    }
                }
                ((j)object).a(graphics);
                game.a.a.flushGraphics();
                ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l3)));
            }
            Object object3 = object;
            ((bx)object).ad = 0;
            ((bx)object3).ab = 0;
            ((bx)object3).ac = 0;
            if (n9 == -1) {
                if (bl5) {
                    bs bs3;
                    int n13 = by3.a(ak6, ak5);
                    if (n13 >= 0) {
                        ak5.a(-n13);
                        bs3 = bx.a(n13, ba.g, ak5.B, ak5.C);
                    } else {
                        bs3 = bx.b(n13, ak5.B, ak5.C, ak6.x());
                    }
                    ((bx)object).X.addElement(bs3);
                } else {
                    object3 = bx.a("\u5931\u8bef", ak5.B, ak5.C);
                    ((bx)object).X.addElement(object3);
                }
            }
            if (ak5.i()) {
                super.a(((bx)object).R, 0, ak5.x() == 0, 0, ak5.B, ak5.C);
            }
        }
        if (!bl2) {
            ak2.B = n4;
            ak2.C = n5;
            this.t();
        }
        if (!ak2.i()) {
            ak2.l(0);
        }
        this.e();
        this.o();
        this.a((String)null);
        this.P = false;
    }

    private static bs a(int n2, Image image, int n3, int n4) {
        bs bs2 = new bs(n2, image);
        new bs(n2, image).B = n3;
        bs2.C = n4;
        bs2.b = bs2.C - 42;
        bs2.a = -3;
        return bs2;
    }

    private static bs b(int n2, int n3, int n4, int n5) {
        String string = bl.b(n2);
        return bx.a(string, n3, n4);
    }

    private static bs a(String object, int n2, int n3) {
        if (object == null) {
            return null;
        }
        object = new bs((String)object, 0xFF0000);
        v0.B = n2;
        ((am)object).C = n3;
        ((bs)object).b = ((am)object).C - 42;
        ((bs)object).a = -3;
        return object;
    }

    private void a(ak ak2, by by2, ak[] akArray) {
        int n2;
        am am2;
        int n3;
        int n4;
        if (ak2 == null || by2 == null || akArray == null || by2.f != 3) {
            return;
        }
        for (int i2 = 0; i2 < akArray.length; ++i2) {
            if (akArray[i2] == null || !akArray[i2].i()) continue;
            akArray[i2] = null;
        }
        aq aq2 = null;
        Object object = x.b("a_m" + by2.a);
        if (object != null) {
            aq2 = ((x)object).a(0, ak2.x() == 0);
            aq2.b(0);
        }
        object = game.a.j;
        int n5 = -1;
        int n6 = n4 = aq2 == null ? 1 : aq2.l();
        while (aq2 != null && !aq2.g()) {
            long l2 = System.currentTimeMillis();
            this.r();
            aq2.a();
            if (game.a.a.k < 15 && !aq2.i()) {
                aq2.a();
            }
            if (aq2.i() && n5 != aq2.c()) {
                ++this.V;
                for (n3 = 0; n3 < akArray.length; ++n3) {
                    am2 = akArray[n3];
                    if (am2 == null || am2.i()) continue;
                    am2.c(3, 0);
                    am2.d(0, -1);
                    n5 = aq2.c();
                    aw aw2 = new aw(this.Q);
                    aw2.a(0, 0, 0, am2.x() == 0);
                    aw2.B = am2.B;
                    aw2.C = am2.C - am2.E / 2;
                    this.Y.addElement(aw2);
                    int n7 = by2.a(ak2, (ak)am2, false) / n4;
                    am2.a(-n7);
                    if (n7 == 0) continue;
                    am2 = bx.a(-n7, ba.g, am2.B, am2.C);
                    this.X.addElement(am2);
                }
            }
            game.a.a((Graphics)object);
            this.m();
            this.d((Graphics)object);
            if (aq2 != null) {
                for (n3 = 0; n3 < akArray.length; ++n3) {
                    if (akArray[n3] == null) continue;
                    aq2.a((Graphics)object, akArray[n3].B, akArray[n3].C);
                }
            }
            game.a.a.flushGraphics();
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
        }
        if (n5 == -1) {
            for (n3 = 0; n3 < akArray.length; ++n3) {
                am2 = akArray[n3];
                if (am2 == null || am2.i()) continue;
                int n8 = by2.a(ak2, (ak)am2, false);
                am2.a(-n8);
                if (n8 == 0) continue;
                bs bs2 = bx.a(-n8, ba.g, am2.B, am2.C);
                this.X.addElement(bs2);
            }
        }
        this.o();
        short[] sArray = new short[akArray.length];
        for (n2 = 0; n2 < akArray.length; ++n2) {
            if (akArray[n2] == null || akArray[n2].i()) continue;
            sArray[n2] = by2.c();
            if (sArray[n2] == 0) continue;
            if (!this.L) {
                sArray[n2] = by2.c();
                if (sArray[n2] == 0) continue;
            }
            akArray[n2].i = 10;
        }
        this.e(akArray);
        for (n2 = 0; n2 < sArray.length; ++n2) {
            if (sArray[n2] == 0 || akArray[n2] == null || akArray[n2].i()) continue;
            akArray[n2].a(sArray[n2], (int)by2.k);
        }
        for (n2 = 0; n2 < akArray.length; ++n2) {
            am2 = akArray[n2];
            if (am2 == null || !am2.i()) continue;
            aq2 = this.R.a(0, am2.x() == 0);
            this.a(aq2, 0, am2.B, am2.C);
        }
    }

    private void a(x object, int n2, boolean bl2, int n3, int n4, int n5) {
        if (object == null) {
            return;
        }
        object = ((x)object).a(0, bl2);
        this.a((aq)object, 0, n4, n5);
    }

    private void a(aq aq2, int n2, int n3, int n4) {
        if (aq2 == null || n2 < 0) {
            return;
        }
        aq2.b(n2);
        while (!aq2.g()) {
            long l2 = System.currentTimeMillis();
            aq2.a();
            if (game.a.a.k < 15 && !aq2.i()) {
                aq2.a();
            }
            this.a(game.a.j);
            aq2.a(game.a.j, n3, n4);
            game.a.a.flushGraphics();
            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
        }
    }

    private void a(aw aw2) {
        if (aw2 == null) {
            return;
        }
        this.a(new aw[]{aw2});
    }

    private void a(aw[] awArray) {
        if (awArray == null || awArray.length == 0) {
            return;
        }
        while (!bx.b(awArray)) {
            this.r();
            this.e();
            ab.a(20L);
        }
    }

    private static boolean b(aw[] awArray) {
        if (awArray == null || awArray.length == 0) {
            return true;
        }
        for (int i2 = awArray.length - 1; i2 >= 0; --i2) {
            aw aw2 = awArray[i2];
            if (aw2 == null || awArray[i2].B() && awArray[i2].I()) continue;
            return false;
        }
        return true;
    }

    private void r() {
        int n2;
        Object object;
        for (int i2 = 0; i2 < this.C.length; ++i2) {
            object = this.C[i2];
            if (object == null) continue;
            ((aw)object).f();
            if (game.a.a.k >= 15 || ((aw)object).D()) continue;
            ((aw)object).f();
        }
        object = this;
        Vector vector = new Vector();
        for (n2 = 0; n2 < ((bx)object).X.size(); ++n2) {
            bs bs2 = (bs)((bx)object).X.elementAt(n2);
            bs2.a();
            if (game.a.a.k < 15) {
                bs2.a();
            }
            if (!bs2.b()) continue;
            vector.addElement(bs2);
        }
        for (n2 = 0; n2 < vector.size(); ++n2) {
            ((bx)object).X.removeElement(vector.elementAt(0));
        }
        this.s();
    }

    private void s() {
        int n2;
        Vector vector = new Vector();
        for (n2 = 0; n2 < this.Y.size(); ++n2) {
            aw aw2 = (aw)this.Y.elementAt(n2);
            aw2.f();
            if (game.a.a.k < 15 && !aw2.D()) {
                aw2.f();
            }
            if (!aw2.B()) continue;
            vector.addElement(aw2);
        }
        for (n2 = 0; n2 < vector.size(); ++n2) {
            this.Y.removeElement(vector.elementAt(0));
        }
    }

    private boolean a(ak ak2) {
        return ab.a(this.A, ak2);
    }

    private void b(ak ak2) {
        if (ak2 == null) {
            return;
        }
        ak2.c(6000);
        int n2 = y.p.a(ak2);
        if (n2 == 0) {
            new ax("\u6355\u83b7" + ak2.F + "\u6210\u529f!").d();
            return;
        }
        new ax(y.c(n2)).d();
        if (n2 == -11) {
            new ax("\u8eab\u4e0a\u7684\u795e\u517d\u5df2\u6ee1,\n\u7528#00cc00" + ak2.F + "#\u66ff\u6362\u8eab\u4e0a\u7684\u795e\u517d,\n\u8fd8\u662f\u653e\u5165\u8bad\u517d\u573a?").d();
            bg bg2 = new bg(ai, false);
            bg2.a();
            block3: while (true) {
                long l2 = System.currentTimeMillis();
                int n3 = game.a.a();
                switch (n3) {
                    case 53: {
                        Object object = bg2.i();
                        if (((String)object).equals("\u8be6\u7ec6\u8d44\u6599")) {
                            object = ak2;
                            if (object == null) break;
                            au au2 = new au((ak)object);
                            object = new q(au2);
                            new q(au2).n = 9727058;
                            ((j)object).d();
                            break;
                        }
                        if (((String)object).equals("\u4e0e\u8eab\u4e0a\u7684\u795e\u517d\u5bf9\u6bd4")) {
                            bx.c(ak2);
                            break;
                        }
                        if (((String)object).equals("\u66ff\u6362")) {
                            if (!this.d(ak2)) break;
                            break block3;
                        }
                        if (((String)object).equals("\u9001\u53bb\u8bad\u517d\u573a")) {
                            boolean bl2;
                            object = ak2;
                            int n4 = y.p.d((ak)object);
                            if (n4 == 0) {
                                new ax(((am)object).F + "\u5df2\u5b58\u5165\u8bad\u517d\u573a").d();
                                bl2 = true;
                            } else {
                                new ax(y.c(n4)).d();
                                bl2 = false;
                            }
                            if (!bl2) break;
                            break block3;
                        }
                        if (!((String)object).equals("\u91ca\u653e")) break;
                        break block3;
                    }
                    default: {
                        bg2.a(n3, n3);
                    }
                }
                bg2.a(game.a.j);
                game.a.a.flushGraphics();
                ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - l2)));
            }
            bg2.b();
        }
    }

    private static void c(ak ak2) {
        a a2 = new a(y.p.i);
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
                    object = new h("\u5bf9\u6bd4", ((ak)object).a(ak2));
                    object = new q((bn)object);
                    ((j)object).d();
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

    private boolean d(ak ak2) {
        boolean bl2;
        a a2 = new a(y.p.i);
        q q2 = new q(a2);
        q2.a();
        block8: while (true) {
            long l2 = System.currentTimeMillis();
            int n2 = game.a.a();
            switch (n2) {
                case -7: {
                    bl2 = false;
                    break block8;
                }
                case 53: {
                    boolean bl3;
                    ak ak3 = a2.b();
                    ak ak4 = ak3;
                    ak ak5 = ak2;
                    ak4 = ak3;
                    if (ak3 == null || ak5 == null) {
                        bl3 = false;
                    } else {
                        boolean bl4;
                        bg bg2 = new bg(new String[]{"\u66ff\u6362" + ak4.F, "\u5bf9\u6bd4", "\u8fd4\u56de"}, true);
                        bg2.a();
                        block9: while (true) {
                            long l3 = System.currentTimeMillis();
                            int n3 = game.a.a();
                            switch (n3) {
                                case -7: {
                                    bl4 = false;
                                    break block9;
                                }
                                case 53: {
                                    Object object = bg2.i();
                                    if (((String)object).equals("\u8fd4\u56de")) {
                                        bl4 = false;
                                        break block9;
                                    }
                                    if (((String)object).equals("\u5bf9\u6bd4")) {
                                        object = new h("\u5bf9\u6bd4", ak4.a(ak5));
                                        object = new q((bn)object);
                                        ((j)object).d();
                                        break;
                                    }
                                    int n4 = y.p.c(ak4);
                                    y.p.i[n4] = ak5;
                                    n4 = y.p.m();
                                    ak5.l = n4 < 3;
                                    bl4 = true;
                                    break block9;
                                }
                                default: {
                                    bg2.a(n3, n3);
                                }
                            }
                            bg2.a(game.a.j);
                            game.a.a.flushGraphics();
                            l3 = Math.max(5L, 33L - (System.currentTimeMillis() - l3));
                            ab.a(l3);
                        }
                        bg2.b();
                        bl3 = bl4;
                    }
                    if (!bl3) break;
                    bl2 = true;
                    break block8;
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
        return bl2;
    }

    private void a(ac ac2) {
        if (ac2 == null || ac2.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.B.length; ++i2) {
            ac ac3 = this.B[i2];
            if (ac3 == null) {
                this.B[i2] = ac2;
                return;
            }
            if (ac3.a == ac2.a) {
                this.B[i2] = ac2;
                return;
            }
            if (ac2.a.t() <= ac3.a.t()) continue;
            for (int i3 = this.B.length - 1; i3 > i2; --i3) {
                this.B[i3] = this.B[i3 - 1];
            }
            this.B[i2] = ac2;
            return;
        }
    }

    private void a(String string) {
        this.Z = string;
        if (string != null) {
            ab.a.stringWidth(string);
        }
    }

    private void e(ak[] akArray) {
        int n2;
        int n3;
        if (akArray == null) {
            return;
        }
        int[] nArray = new int[akArray.length];
        for (n3 = 0; n3 < nArray.length; ++n3) {
            if (akArray[n3] == null) continue;
            nArray[n3] = akArray[n3].B;
        }
        n3 = 0;
        boolean bl2 = false;
        while (n3 == 0) {
            bl2 = !bl2;
            n3 = 1;
            for (n2 = 0; n2 < akArray.length; ++n2) {
                ak ak2 = akArray[n2];
                if (ak2 == null || ak2.s()) continue;
                n3 = 0;
                ak2.B = nArray[n2] + (bl2 ? -2 : 2);
            }
            this.e();
            ab.a(50L);
        }
        for (n2 = 0; n2 < akArray.length; ++n2) {
            if (akArray[n2] == null) continue;
            akArray[n2].B = nArray[n2];
        }
    }

    private void t() {
        if (this.C == null || this.C.length <= 1) {
            return;
        }
        for (int i2 = 1; i2 < this.C.length; ++i2) {
            for (int i3 = this.C.length - 1; i3 >= i2; --i3) {
                if (this.C[i3] == null || this.C[i3 - 1] != null && this.C[i3].C >= this.C[i3 - 1].C) continue;
                aw aw2 = this.C[i3 - 1];
                this.C[i3 - 1] = this.C[i3];
                this.C[i3] = aw2;
            }
        }
    }

    static void a(bx bx2, Graphics graphics) {
        bx2.e(graphics);
    }

    static void a(bx bx2, ac ac2) {
        bx2.a(ac2);
    }

    static ak[] a(bx bx2) {
        return bx2.y;
    }

    static ak[] b(bx bx2) {
        return bx2.A;
    }

    static ak[] a(bx bx2, ak[] akArray, boolean bl2, int n2, bl bl3) {
        return bx2.a(akArray, bl2, n2, bl3);
    }

    static void a(bx bx2, String string) {
        bx2.a(string);
    }

    static boolean a(bx bx2, ak ak2) {
        return bx2.a(ak2);
    }

    static aw c(bx bx2) {
        return bx2.z;
    }

    static void a(bx bx2, aw aw2) {
        bx2.a(aw2);
    }

    static boolean d(bx bx2) {
        return bx2.D;
    }

    static void a(bx bx2, ak ak2, ak[] akArray, by by2) {
        if (ak2 == null || akArray == null || akArray.length == 0 || by2 == null) {
            return;
        }
        bx2.a(by2.g + "(" + bl.a(by2.b) + ")");
        if (by2.m == 1) {
            bx2.a(ak2, akArray[0], by2, false);
            return;
        }
        if (bx.d(akArray)) {
            if (bx2.a(ak2)) {
                bx2.a("\u76ee\u6807\u6b7b\u4ea1,\u653e\u5f03\u653b\u51fb");
                return;
            }
            akArray = by2.d == 1 && ab.c(100) < 70 && by2.l == 1 ? new ak[]{bx.b(bx2.A)} : bx.a(by2.d == 1 ? bx2.A : bx2.y, by2.l == 1 ? 1 : bx2.A.length);
        }
        ak2.d(-by2.c);
        int n2 = ak2.B;
        int n3 = ak2.C;
        int n4 = 2;
        ak ak3 = ak2;
        if (ak3.L != null && ak3.L.a(2, false) != null) {
            ak2.c(2, 0);
        } else {
            ak2.c(1, 0);
        }
        bx2.a((aw)ak2);
        bx2.a(ak2, by2, akArray);
        bx2.e();
        ak2.B = n2;
        ak2.C = n3;
        ak2.l(0);
        bx2.t();
        bx2.e();
        bx2.a((String)null);
    }

    static String b(bx bx2, String string) {
        bx2.Z = null;
        return null;
    }

    static void e(bx bx2) {
        bx2.r();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static boolean c(bx var0, String var1_2) {
        block40: {
            block38: {
                block41: {
                    block39: {
                        block36: {
                            block37: {
                                block34: {
                                    if (var1_2 == null) ** GOTO lbl184
                                    if (!var1_2.equals("\u6307\u4ee4")) break block34;
                                    var0.U = var0.a(-1);
                                    do lbl-1000:
                                    // 3 sources

                                    {
                                        block35: {
                                            block33: {
                                                var2_5 = var0.U;
                                                var1_2 = var0;
                                                var3_12 = var1_2.A[var2_5];
                                                super.a(var3_12.F);
                                                var4_15 = new t((bx)var1_2, var3_12);
                                                var5_18 = game.a.h;
                                                var6_21 = game.a.c - 58 - 81;
                                                var7_25 = (game.a.b - var5_18) / 2;
                                                var7_24 = new q(var4_15, var7_25, 58, var5_18, var6_21);
                                                var7_24.d();
                                                if (var7_24.h() == 1) {
                                                    if (var3_12 != null) {
                                                        for (var8_30 = 0; var8_30 < var1_2.B.length && (var7_24 = var1_2.B[var8_30]) != null; ++var8_30) {
                                                            if (var3_12 != var7_24.a) continue;
                                                            var1_2.B[var8_30] = null;
                                                            for (var18_9 = var8_30; var18_9 < var1_2.B.length - 1; ++var18_9) {
                                                                var1_2.B[var18_9] = var1_2.B[var18_9 + 1];
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    v0 = true;
                                                } else {
                                                    super.a((String)null);
                                                    v0 = var1_3 = false;
                                                }
                                                if (!v0) break block35;
                                                var2_5 = var0.U;
                                                var1_4 = var0;
                                                if (--var2_5 >= var1_4.A.length - 1) {
                                                    var2_5 = var1_4.A.length - 1;
                                                }
                                                while (var2_5 >= 0) {
                                                    if (!var1_4.A[var2_5].i()) {
                                                        v1 = var2_5;
                                                        break block33;
                                                    }
                                                    --var2_5;
                                                }
                                                v1 = var0.U = -1;
                                            }
                                            if (var0.U != -1) ** GOTO lbl-1000
                                            ** GOTO lbl184
                                        }
                                        var0.U = var0.a(var0.U);
                                    } while (var0.U != -1);
                                    return true;
                                }
                                if (!var1_2.equals("\u9003\u8dd1")) break block36;
                                if (var0.K) break block37;
                                new ax("\u65e0\u6cd5\u9003\u8dd1", 2000L).d();
                                ** GOTO lbl184
                            }
                            var0.T = true;
                            return true;
                        }
                        if (!var1_2.equals("\u7269\u54c1")) break block38;
                        var1_2 = var0;
                        var2_6 = bx.b(1);
                        if (var2_6 != null) break block39;
                        v2 = false;
                        break block40;
                    }
                    var3_13 = super.a(var1_2.A, var2_6.b(), ((bd)var2_6).a == 2 ? var1_2.A.length : 1, null);
                    if (var3_13 != null) break block41;
                    v2 = false;
                    break block40;
                }
                y.p.b(var2_6, 1);
                var7_26 = (bd)var2_6;
                var6_22 = var3_13;
                var5_19 = var1_2.z;
                var4_16 = var1_2;
                if (var5_19 != null && var6_22 != null && ((ak[])var6_22).length != 0 && var7_26 != null) {
                    super.a(var7_26.g);
                    var5_19.c(4, 0);
                    super.a(var5_19);
                    var3_13 = var6_22;
                    var1_2 = var7_26;
                    var7_26 = var5_19;
                    var0 = var4_16;
                    if (var7_26 != null && var1_2 != null && var3_13 != null) {
                        var7_26 = x.b("a_e5");
                        var8_31 = null;
                        if (var7_26 != null) {
                            var8_31 = var7_26.a(0, false);
                            var8_31.b(0);
                        }
                        while (var8_31 != null && !var8_31.g()) {
                            var18_10 = System.currentTimeMillis();
                            super.r();
                            var8_31.a();
                            if (game.a.a.k < 15 && !var8_31.i()) {
                                var8_31.a();
                            }
                            var7_26 = game.a.j;
                            var0.a((Graphics)var7_26);
                            for (var9_33 = 0; var9_33 < var3_13.length; ++var9_33) {
                                if (var3_13[var9_33] == null) continue;
                                var8_31.a((Graphics)var7_26, var3_13[var9_33].B, var3_13[var9_33].C - var3_13[var9_33].E / 2);
                            }
                            game.a.a.flushGraphics();
                            ab.a(Math.max(5L, 33L - (System.currentTimeMillis() - var18_10)));
                        }
                        var0.e();
                        for (var7_27 = 0; var7_27 < var3_13.length; ++var7_27) {
                            var6_22 = var3_13[var7_27];
                            if (var6_22 == null) continue;
                            var9_33 = var1_2.a(null, (ak)var6_22);
                            var6_22 = var9_33 >= 0 ? bx.a(var9_33, ba.g, var6_22.B, var6_22.C) : bx.a(var9_33, var6_22.B, var6_22.C, var6_22.x());
                            var0.X.addElement(var6_22);
                        }
                        for (var7_27 = 0; var7_27 < var3_13.length; ++var7_27) {
                            if (var3_13[var7_27] == null || var3_13[var7_27].i()) continue;
                            var3_13[var7_27].d(0, -1);
                        }
                        super.o();
                    }
                    var4_16.e();
                    var5_19.l(0);
                    var4_16.e();
                    super.a(var5_19.F);
                }
                return ((bd)var2_6).b;
            }
            if (!var1_2.equals("\u6355\u6349")) ** GOTO lbl178
            var1_2 = var0;
            if (var1_2.x != null) {
                new ax("\u65e0\u6cd5\u6355\u6349\u6709\u4e3b\u4eba\u7684\u795e\u517d!").d();
                v2 = false;
            } else if (!var1_2.L) {
                new ax("\u602a\u7269\u5904\u4e8e\u6781\u5ea6\u5174\u594b\u72b6\u6001,\u65e0\u6cd5\u6355\u6349!").d();
                v2 = false;
            } else {
                var2_7 = bx.b(2);
                if (var2_7 == null) {
                    v2 = false;
                } else {
                    var3_14 /* !! */  = super.a(var1_2.y, false, 1, null);
                    if (var3_14 /* !! */  == null) {
                        v2 = false;
                    } else {
                        y.p.b(var2_7, 1);
                        var7_28 = (av)var2_7;
                        var6_23 = var3_14 /* !! */ [0];
                        var5_20 = var1_2.z;
                        var4_17 = var1_2;
                        if (var5_20 != null && var6_23 != null && var7_28 != null) {
                            super.a(var7_28.g);
                            var0_1 = var6_23.a(var7_28);
                            var5_20.c(4, 0);
                            super.a(var5_20);
                            var8_32 = var6_23;
                            var7_29 = var0_1;
                            var3_14 /* !! */  = var5_20;
                            var1_2 = var4_17;
                            if (var3_14 /* !! */  != null && var8_32 != null) {
                                var18_11 = x.b("a_e6");
                                super.a(var18_11, 0, false, 0, var8_32.B, var8_32.C);
                                var19_34 = var7_29 >= 0 ? bx.a(var7_29, ba.g, var8_32.B, var8_32.C) : bx.a(var7_29, var8_32.B, var8_32.C, var8_32.x());
                                var1_2.X.addElement(var19_34);
                                super.o();
                            }
                            var4_17.e();
                            var5_20.l(0);
                            var4_17.e();
                            if (var0_1 == -14) {
                                var6_23.C();
                                var3_14 /* !! */  = var6_23;
                                var1_2 = var4_17;
                                if (var3_14 /* !! */  != null) {
                                    if (var1_2.aa == null) {
                                        var1_2.aa = new Vector();
                                    }
                                    var1_2.aa.addElement(var3_14 /* !! */ );
                                }
                                for (var7_29 = 0; var7_29 < var4_17.y.length; ++var7_29) {
                                    if (var4_17.y[var7_29] == null || var4_17.y[var7_29] != var6_23) continue;
                                    var4_17.y[var7_29] = null;
                                    break;
                                }
                            }
                            super.a(var5_20.F);
                        }
                        return true;
lbl178:
                        // 1 sources

                        if (var1_2.equals("\u5f85\u673a")) {
                            return true;
                        }
                        if (var1_2.equals("\u5546\u5e97")) {
                            var1_2 = new aa(bx.r);
                            var2_8 = new q((bn)var1_2);
                            var2_8.d();
                        }
lbl184:
                        // 6 sources

                        v2 = false;
                    }
                }
            }
        }
        return v2;
    }

    static void b(bx bx2, Graphics graphics) {
        bx2.c(graphics);
    }

    static void c(bx bx2, Graphics graphics) {
        bx2.d(graphics);
    }

    static void d(bx bx2, Graphics graphics) {
        bx2.f(graphics);
    }

    static {
        String[] stringArray = new String[]{"\u4e0b\u8fbe\u6307\u4ee4", "\u7269\u54c1", "\u6355\u83b7", "\u9003\u8dd1"};
        ai = new String[]{"\u8be6\u7ec6\u8d44\u6599", "\u4e0e\u8eab\u4e0a\u7684\u795e\u517d\u5bf9\u6bd4", "\u66ff\u6362", "\u9001\u53bb\u8bad\u517d\u573a", "\u91ca\u653e"};
        h = new String[]{"\u5546\u5e97", "\u7269\u54c1", "\u6307\u4ee4", "\u6355\u6349", "\u9003\u8dd1"};
    }
}

