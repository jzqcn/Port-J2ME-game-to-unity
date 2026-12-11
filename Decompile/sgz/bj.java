/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class bj {
    public w[] a = null;
    private boolean q = false;
    private aw r = null;
    public int b = -1;
    public String c = null;
    private int s = 1;
    private int t = 0;
    private int u = 0;
    public int d = 0;
    public int e = 0;
    private int v = -999;
    private int w = -999;
    private boolean x = true;
    private int y = 0;
    private int z = 0;
    private static Image A = Image.createImage(game.a.b, game.a.c);
    private static Graphics B = A.getGraphics();
    private byte[] C = null;
    private byte[] D = null;
    private ar[] E = null;
    private byte[] F = null;
    private byte[] G = null;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    private int H = 0;
    public int j = 0;
    private int I = 0;
    public int k = 0;
    public int l = 0;
    public byte m = (byte)10;
    public byte n = 1;
    public byte o = (byte)3;
    public Vector p = new Vector();

    public bj(int n2) {
        this.b = n2;
    }

    public final void a() {
        int n2;
        if (y.p.h && y.p.g != null) {
            for (n2 = y.p.g.length - 1; n2 >= 0; --n2) {
                y.p.g[n2].f();
            }
        }
        if (y.p.f != null) {
            y.p.f.f();
        }
        if (this.a != null) {
            for (n2 = this.a.length - 1; n2 >= 0; --n2) {
                this.a[n2].f();
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void a(Graphics var1_1) {
        var2_2 = this;
        if (var2_2.h == 0) ** GOTO lbl-1000
        if (var2_2.I < var2_2.j) {
            ++var2_2.I;
            var3_4 = game.a.j;
            switch (var2_2.h) {
                case 2: {
                    game.a.a(var3_4, var2_2.k);
                    break;
                }
                case 1: {
                    var3_4.translate(-var3_4.getTranslateX(), -var3_4.getTranslateY());
                    var3_4.translate(ab.d(var2_2.k), ab.d(var2_2.k));
                }
            }
            if (var2_2.I >= var2_2.j) {
                var2_2.H = 0;
            }
            v0 = true;
        } else if (var2_2.H < var2_2.i) {
            ++var2_2.H;
            if (var2_2.H >= var2_2.i) {
                var2_2.I = 0;
            }
            v0 = false;
        } else lbl-1000:
        // 2 sources

        {
            v0 = false;
        }
        if (v0) {
            return;
        }
        if (ba.d) {
            game.a.a(var1_1, 0);
            return;
        }
        var3_4 = var1_1;
        var2_2 = this;
        if (bj.A != null) {
            var4_6 = bj.A.getWidth();
            var5_9 = bj.A.getHeight();
            var6_11 = var2_2.d - var2_2.v;
            var7_14 = var2_2.e - var2_2.w;
            if (var2_2.x || Math.abs(var6_11) >= var4_6 || Math.abs(var7_14) >= var5_9) {
                var6_12 = bj.A.getGraphics();
                var6_12.setColor(0);
                var6_12.fillRect(0, 0, var4_6, var5_9);
                var2_2.a(var6_12, var2_2.d, var2_2.e, var4_6, var5_9, 0, 0);
                var2_2.y = 0;
                var2_2.z = 0;
                var3_4.drawImage(bj.A, 0, 0, 20);
                var2_2.x = false;
            } else {
                v1 = var6_11;
                v2 = var7_14;
                var8_15 = var5_9;
                var7_14 = var4_6;
                var6_11 = v2;
                var5_9 = v1;
                var4_7 = var2_2;
                var9_16 = var4_7.d;
                var10_17 = var4_7.e;
                if (var5_9 > 0 && var4_7.y + var5_9 > var7_14) {
                    var11_18 = var7_14 - var4_7.y;
                    var4_7.y = var7_14;
                    var4_7.d -= var5_9 - var11_18;
                    var6_11 = var4_7.b(var6_11, var8_15, var11_18);
                    var5_9 -= var11_18;
                    var4_7.y = 0;
                } else if (var5_9 < 0 && var4_7.y + var5_9 < 0) {
                    var11_18 = -var4_7.y;
                    var4_7.y = 0;
                    var4_7.d -= var5_9 - var11_18;
                    var6_11 = var4_7.b(var6_11, var8_15, var11_18);
                    var5_9 -= var11_18;
                    var4_7.y = var7_14;
                } else {
                    var4_7.y += var5_9;
                    var6_11 = var4_7.b(var6_11, var8_15, var5_9);
                    var5_9 = 0;
                }
                var4_7.y += var5_9;
                var4_7.z += var6_11;
                var4_7.d = var9_16;
                var4_7.e = var10_17;
                var4_7.a(var4_7.y, var4_7.z, var5_9, var6_11, var4_7.d, var4_7.e);
                ab.a(var3_4, bj.A, 0, 0, var2_2.y, var2_2.z, 0, game.a.b, game.a.c, 40);
                ab.a(var3_4, bj.A, var2_2.y, 0, game.a.b - var2_2.y, var2_2.z, 0, 0, game.a.c, 36);
                ab.a(var3_4, bj.A, 0, var2_2.z, var2_2.y, game.a.c - var2_2.z, 0, game.a.b, 0, 24);
                ab.a(var3_4, bj.A, var2_2.y, var2_2.z, game.a.b - var2_2.y, game.a.c - var2_2.z, 0, 0, 0, 20);
            }
            var2_2.v = var2_2.d;
            var2_2.w = var2_2.e;
            var5_10 = var3_4;
            var11_19 = var4_8 = var2_2;
            for (var15_22 = 0; var15_22 < var11_19.C.length; ++var15_22) {
                var11_19.C[var15_22] = 0;
            }
            var6_13 = Math.max(0, var4_8.d / 16);
            var7_14 = Math.max(0, var4_8.e / 16);
            var8_15 = Math.min(var4_8.u, var6_13 + game.a.b / 16 + 1);
            var9_16 = Math.min(var4_8.t, var7_14 + game.a.c / 16 + 8);
            var10_17 = 2 * var4_8.t * var4_8.u;
            var12_24 = (var7_14 << 4) - var4_8.e + 16 + var4_8.g;
            var13_25 = var7_14;
            while (var13_25 < var9_16) {
                var7_14 = (var6_13 << 4) - var4_8.d + var4_8.f;
                var14_26 = var6_13;
                while (var14_26 < var8_15) {
                    var11_20 = var10_17 + (var13_25 * var4_8.u + var14_26 << 1);
                    var2_3 = ab.a((int)var4_8.D[var11_20]);
                    if (var2_3 != 255 && var2_3 < var4_8.E.length && var4_8.E[var2_3].g > 16) {
                        var3_5 = var4_8.D[var11_20 + 1];
                        if (var4_8.E[var2_3].c != null) {
                            block38: {
                                var17_28 = var4_8.E[var2_3].g;
                                var16_27 = var13_25;
                                var15_22 = var14_26;
                                var11_21 = var4_8;
                                var18_29 = var17_28;
                                var19_31 = 1;
                                while (var18_29 > 16) {
                                    var17_28 = var16_27 - var19_31;
                                    var21_33 = var15_22;
                                    var20_32 = var11_21;
                                    if (var21_33 < 0 || var21_33 >= var20_32.u || var17_28 < 0 || var17_28 >= var20_32.t) {
                                        v3 = false;
                                    } else {
                                        var22_34 = (var17_28 * var20_32.u + var21_33) / 8;
                                        var17_28 = (var17_28 * var20_32.u + var21_33) % 8;
                                        v3 = var22_34 < 0 || var22_34 >= var20_32.C.length ? false : (var20_32.C[var22_34] & 1 << var17_28) != 0;
                                    }
                                    if (v3) {
                                        v4 = true;
                                        break block38;
                                    }
                                    var18_29 -= 16;
                                    ++var19_31;
                                }
                                v4 = false;
                            }
                            if (v4) {
                                block39: {
                                    var15_22 = var3_5;
                                    var11_21 = var4_8.E[var2_3];
                                    if (var11_21.k == null || var11_21.k.length < 3) {
                                        v5 = 0;
                                    } else {
                                        for (var16_27 = 0; var16_27 < var11_21.k.length; var16_27 += 3) {
                                            if (var11_21.k[var16_27] != var15_22) continue;
                                            v5 = var11_21.k[var16_27 + 2];
                                            break block39;
                                        }
                                        v5 = 0;
                                    }
                                }
                                var4_8.E[var2_3].a(var5_10, var3_5 += v5, 1, var7_14, var12_24);
                                var4_8.d(var14_26, var13_25);
                            }
                        }
                    }
                    ++var14_26;
                    var7_14 += 16;
                }
                var18_29 = var4_8.e;
                var17_28 = var4_8.d;
                var16_27 = var13_25;
                var15_23 = var5_10;
                var11_19 = var4_8;
                var19_30 = y.p;
                if (var11_19.a != null) {
                    for (var21_33 = var11_19.a.length - 1; var21_33 >= 0; --var21_33) {
                        var20_32 = var11_19.a[var21_33];
                        if (var20_32 == null || !var20_32.H || !(var20_32.G() != null & var20_32.A() == var16_27)) continue;
                        var20_32.a(var15_23, var20_32.B - var17_28 + 8 + var11_19.f, var20_32.C - var18_29 + 16 + var11_19.g);
                        var11_19.d(var20_32.z(), var16_27);
                        var11_19.d(var20_32.z() - 1, var16_27);
                        var11_19.d(var20_32.z() + 1, var16_27);
                    }
                }
                if (var19_30.h && var19_30.g != null) {
                    for (var21_33 = var19_30.g.length - 1; var21_33 >= 0; --var21_33) {
                        var20_32 = var19_30.g[var21_33];
                        if (var20_32 == null || var20_32.A() != var16_27) continue;
                        var20_32.a(var15_23, var20_32.B - var17_28 + 8 + var11_19.f, var20_32.C - var18_29 + 16 + var11_19.g);
                        var11_19.d(var20_32.z(), var16_27);
                        var11_19.d(var20_32.z() - 1, var16_27);
                        var11_19.d(var20_32.z() + 1, var16_27);
                    }
                }
                if (var19_30.f != null && (var20_32 = var19_30.f) != null && var20_32.A() == var16_27) {
                    var20_32.a(var15_23, var20_32.B - var17_28 + 8 + var11_19.f, var20_32.C - var18_29 + 16 + var11_19.g);
                    var11_19.d(var20_32.z(), var16_27);
                    var11_19.d(var20_32.z() - 1, var16_27);
                    var11_19.d(var20_32.z() + 1, var16_27);
                }
                ++var13_25;
                var12_24 += 16;
            }
        }
        var3_4 = var1_1;
        var2_2 = this;
        if (var2_2.r != null) {
            var2_2.r.a(var3_4, var2_2.r.B - var2_2.d, var2_2.r.C - var2_2.e);
        }
    }

    private void d(int n2, int n3) {
        if (n2 < 0 || n2 >= this.u || n3 < 0 || n3 >= this.t) {
            return;
        }
        int n4 = (n3 * this.u + n2) / 8;
        n2 = (n3 * this.u + n2) % 8;
        if (n4 < 0 || n4 >= this.C.length) {
            return;
        }
        int n5 = n4;
        this.C[n5] = (byte)(this.C[n5] | 1 << n2);
    }

    private int b(int n2, int n3, int n4) {
        int n5;
        if (n2 > 0 && this.z + n2 > n3) {
            n5 = n3 - this.z;
            this.z = n3;
            this.e -= n2 - n5;
            this.a(this.y, this.z, n4, n5, this.d, this.e);
            this.z = 0;
        } else if (n2 < 0 && this.z + n2 < 0) {
            n5 = -this.z;
            this.z = 0;
            this.e -= n2 - n5;
            this.a(this.y, this.z, n4, n5, this.d, this.e);
            this.z = n3;
        } else {
            n5 = n2;
            this.z += n2;
            this.a(this.y, this.z, n4, n2, this.d, this.e);
        }
        return n2 - n5;
    }

    private void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8;
        int n9;
        int n10 = A.getWidth();
        int n11 = A.getHeight();
        if (n4 != 0) {
            if (n4 > 0) {
                B.setColor(0);
                B.fillRect(n2 - n4, 0, n4, n11);
                n9 = n6 + n10 - n4;
                n8 = n11 - n3;
                int n12 = n2 - n4;
                this.a(B, n9, n7, n4, n8, n12, n3);
                n8 = n7 + n11 - n3;
                this.a(B, n9, n8, n4, n3, n12, 0);
            } else {
                B.setColor(0);
                B.fillRect(n2, 0, -n4, n11);
                n4 = -n4;
                n8 = n11 - n3;
                this.a(B, n6, n7, n4, n8, n2, n3);
                n8 = n7 + n11 - n3;
                this.a(B, n6, n8, n4, n3, n2, 0);
            }
        }
        if (n5 != 0) {
            if (n5 > 0) {
                B.setColor(0);
                B.fillRect(0, n3 - n5, n10, n5);
                n8 = n7 + n11 - n5;
                n4 = n10 - n2;
                this.a(B, n6, n8, n4, n5, n2, n3 -= n5);
                n9 = n6 + n10 - n2;
                this.a(B, n9, n8, n2, n5, 0, n3);
                return;
            }
            B.setColor(0);
            B.fillRect(0, n3, n10, -n5);
            n4 = n10 - n2;
            n8 = -n5;
            this.a(B, n6, n7, n4, n8, n2, n3);
            n9 = n6 + n4;
            this.a(B, n9, n7, n2, n8, 0, n3);
        }
    }

    private void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (n4 == 0 || n5 == 0) {
            return;
        }
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n6, n7, n4, n5);
        int n8 = n2 / 16;
        int n9 = n3 / 16;
        int n10 = n2 + n4;
        int n11 = n3 + n5 + 144;
        for (int i2 = 0; i2 < this.s; ++i2) {
            int n12 = i2 * 2 * this.u * this.t;
            for (int i3 = n9 << 4; i3 < n11; i3 += 16) {
                for (int i4 = n8 << 4; i4 < n10; i4 += 16) {
                    n4 = i4 / 16;
                    n5 = i3 / 16;
                    if (n4 < 0 || n4 >= this.u || n5 < 0 || n5 >= this.t) continue;
                    n4 = n12 + (n5 * this.u + n4 << 1);
                    int n13 = ab.a((int)this.D[n4]);
                    byte by2 = this.D[n4 + 1];
                    if (n13 == 255 || n13 >= this.E.length) continue;
                    n4 = i4 - n2 + n6 + this.f;
                    n5 = i3 - n3 + n7 + 16 + this.g;
                    this.E[n13].a(graphics, by2, 1, n4, n5);
                }
            }
        }
        ab.a(graphics, nArray);
    }

    public final void a(am am2) {
        if (am2 == null) {
            return;
        }
        bj bj2 = this;
        this.d = ab.b(am2.B + 8 - game.a.d, (bj2.u << 4) - game.a.b, 0);
        bj2 = this;
        this.e = ab.b(am2.C - 8 - game.a.e, (bj2.t << 4) - game.a.c, 0);
    }

    public final void b() {
        switch (ba.b) {
            case 1: {
                this.a(ba.c);
            }
        }
    }

    public final int c() {
        return this.u << 4;
    }

    public final int d() {
        return this.t << 4;
    }

    public final void e() {
        bj bj2 = this;
        if (bj2.a != null && bj2.a.length != 0) {
            for (int i2 = 0; i2 < bj2.a.length; ++i2) {
                w w2 = bj2.a[i2];
                w2.a();
            }
        }
        this.a();
        this.f();
    }

    public final void f() {
        if (this.r == null) {
            return;
        }
        this.r.f();
        bj bj2 = this;
        if (this.r.B > bj2.u << 4) {
            if (this.r != null) {
                this.r.B = this.d - 10;
                bj2 = this;
                this.r.C = ab.b(this.e + game.a.c / 4, Math.min(this.e + game.a.c * 3 / 4, bj2.t << 4));
            }
            return;
        }
        ++this.r.B;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void g() {
        DataInputStream dataInputStream;
        ByteArrayInputStream byteArrayInputStream;
        block10: {
            block9: {
                byteArrayInputStream = null;
                dataInputStream = null;
                try {
                    if (this.F == null) {
                        this.F = ab.a("/" + this.b + ".m");
                    }
                    if (this.F == null) {
                        ab.a(null);
                        break block9;
                    }
                    byteArrayInputStream = new ByteArrayInputStream(this.F);
                    dataInputStream = new DataInputStream(byteArrayInputStream);
                    this.c = dataInputStream.readUTF();
                    dataInputStream.readByte();
                    this.q = dataInputStream.readByte() == 0;
                    int n2 = dataInputStream.readInt();
                    dataInputStream.readInt();
                    dataInputStream.skip(n2);
                    this.a(dataInputStream);
                    this.a = bj.b(dataInputStream);
                    if (this.q) {
                        this.r = new aw("a_cloud");
                        this.r.B = this.u << 4;
                    }
                    ab.a(byteArrayInputStream);
                    break block10;
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                    return;
                }
            }
            ab.a(null);
            return;
        }
        ab.a(dataInputStream);
        return;
        finally {
            ab.a(byteArrayInputStream);
            ab.a(dataInputStream);
        }
    }

    public final void h() {
        ai ai2 = null;
        boolean bl2 = false;
        for (int i2 = 0; i2 < 2; ++i2) {
            ai2 = ai.a("/m" + i2 + ".pak");
            bl2 = true;
            for (int i3 = 0; i3 < this.E.length; ++i3) {
                Object object;
                if (this.E[i3].c != null) continue;
                bl2 = false;
                Object object2 = ai2;
                ar ar2 = this.E[i3];
                ai ai3 = object2;
                String string = ar2.j;
                Object object3 = ar2.b;
                object2 = ar2.a;
                if (object3 == null || ((String)object3).length() == 0) {
                    object = null;
                } else {
                    Object object4;
                    block16: {
                        String string2 = string;
                        String string3 = object3;
                        if (((bj)object2).E == null || string3 == null || string3.trim().length() == 0) {
                            object4 = null;
                        } else {
                            for (int i4 = 0; i4 < ((bj)object2).E.length; ++i4) {
                                if (((bj)object2).E[i4] == null || ((bj)object2).E[i4].b == null || ((bj)object2).E[i4].c == null || !((bj)object2).E[i4].b.equals(string3)) continue;
                                String string4 = ((bj)object2).E[i4].j;
                                if ((string2 != null && string2.trim().length() != 0 || string4 != null && string4.trim().length() != 0) && (string2 == null || string4 == null || !string4.equals(string2))) continue;
                                object4 = ((bj)object2).E[i4].c;
                                break block16;
                            }
                            object4 = object2 = null;
                        }
                    }
                    if (object4 != null) {
                        object = object2;
                    } else if (string == null || string.trim().length() == 0) {
                        object = ai3 != null ? ai3.c((String)object3 + ".png") : ab.b("/" + (String)object3 + ".png");
                    } else if (ai3 != null) {
                        byte[] byArray = ai3.b((String)object3 + ".png");
                        object2 = byArray;
                        if (byArray == null) {
                            object = null;
                        } else {
                            object3 = new byte[((Object)object2).length];
                            System.arraycopy(object2, 0, object3, 0, ((Object)object2).length);
                            object2 = ab.a("/" + string + ".pl");
                            object = ab.a((byte[])object3, (byte[])object2);
                        }
                    } else {
                        object = this.E[i3].c = ab.a("/" + (String)object3 + ".png", "/" + string + ".pl");
                    }
                }
                if (ar2.c == null) continue;
                int n2 = ar2.i >> 4 & 0xF;
                if (n2 == 1 || n2 == 4) {
                    ar2.l = ar2.c.getHeight() / 16;
                    ar2.m = ar2.c.getWidth() / ar2.g;
                    continue;
                }
                ar2.l = ar2.c.getWidth() / 16;
                ar2.m = ar2.c.getHeight() / ar2.g;
            }
            if (bl2) break;
        }
        this.x = true;
    }

    private void a(DataInputStream dataInputStream) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        Object object;
        if (dataInputStream == null) {
            return;
        }
        this.s = dataInputStream.readByte();
        this.u = ab.a((int)dataInputStream.readByte());
        this.t = ab.a((int)dataInputStream.readByte());
        bj bj2 = this;
        this.f = Math.max(0, (game.a.b - (bj2.u << 4)) / 2);
        bj2 = this;
        this.g = Math.max(0, (game.a.c - (bj2.t << 4)) / 2);
        int n7 = ab.a((int)dataInputStream.readByte());
        this.E = new ar[n7];
        n7 = 0;
        for (int i2 = 0; i2 < this.E.length; ++i2) {
            this.E[i2] = new ar(this);
            this.E[i2].d = n7;
            DataInputStream dataInputStream2 = dataInputStream;
            object = this.E[i2];
            this.E[i2].b = dataInputStream2.readUTF();
            ((ar)object).e = ab.a((int)dataInputStream2.readByte());
            ((ar)object).f = dataInputStream2.readShort();
            ((ar)object).g = dataInputStream2.readShort();
            ((ar)object).i = dataInputStream2.readByte();
            n6 = ((ar)object).i & 0xF;
            n4 = n5 = ((ar)object).i >> 4 & 0xF;
            n3 = n6;
            block0 : switch (n3) {
                case 2: {
                    switch (n4) {
                        case 1: {
                            n3 = 7;
                            break block0;
                        }
                        case 2: {
                            n3 = 1;
                            break block0;
                        }
                        case 4: {
                            n3 = 4;
                            break block0;
                        }
                    }
                    n3 = 2;
                    break;
                }
                case 1: {
                    switch (n4) {
                        case 1: {
                            n3 = 4;
                            break block0;
                        }
                        case 2: {
                            n3 = 2;
                            break block0;
                        }
                        case 4: {
                            n3 = 7;
                            break block0;
                        }
                    }
                    n3 = 1;
                    break;
                }
                default: {
                    switch (n4) {
                        case 1: {
                            n3 = 5;
                            break block0;
                        }
                        case 2: {
                            n3 = 3;
                            break block0;
                        }
                        case 4: {
                            n3 = 6;
                            break block0;
                        }
                    }
                    n3 = 0;
                }
            }
            ((ar)object).h = n3;
            ((ar)object).j = dataInputStream2.readUTF();
            n2 = ab.a((int)dataInputStream2.readByte());
            if (n2 > 0) {
                ((ar)object).k = new byte[n2 * 3];
                for (n3 = 0; n3 < n2; ++n3) {
                    ((ar)object).k[n3 * 3] = dataInputStream2.readByte();
                    ((ar)object).k[n3 * 3 + 1] = dataInputStream2.readByte();
                    ((ar)object).k[n3 * 3 + 2] = 0;
                }
            }
            n7 += this.E[i2].e;
        }
        this.D = new byte[(this.t * this.u << 1) * this.s];
        for (n4 = 0; n4 < this.s; ++n4) {
            n3 = n4 * this.t * this.u << 1;
            for (int i3 = 0; i3 < this.t; ++i3) {
                for (int i4 = 0; i4 < this.u; ++i4) {
                    byte[] byArray;
                    int n8 = n7 = (int)dataInputStream.readByte();
                    object = this;
                    n6 = ab.a(n8);
                    if (n6 != 255) {
                        for (n2 = 0; n2 < ((bj)object).E.length; ++n2) {
                            if (n6 < ((bj)object).E[n2].d || n6 >= ((bj)object).E[n2].d + ((bj)object).E[n2].e) continue;
                            n5 = n6 - ((bj)object).E[n2].d;
                            byte[] byArray2 = new byte[2];
                            byArray2[0] = (byte)n2;
                            byArray = byArray2;
                            byArray2[1] = ab.b(n5);
                            break;
                        }
                    } else {
                        byte[] byArray3 = new byte[2];
                        byArray3[0] = -1;
                        byArray = byArray3;
                        byArray3[1] = -1;
                    }
                    byte[] byArray4 = byArray;
                    this.D[n3 + (i3 * this.u + i4 << 1)] = byArray4[0];
                    this.D[n3 + (i3 * this.u + i4 << 1) + 1] = byArray4[1];
                }
            }
        }
        this.G = new byte[this.t * this.u / 8 + (this.t * this.u % 8 != 0 ? 1 : 0)];
        for (n4 = 0; n4 < this.G.length; ++n4) {
            this.G[n4] = dataInputStream.readByte();
        }
        this.C = new byte[this.G.length];
    }

    private static w[] b(DataInputStream dataInputStream) {
        if (dataInputStream == null || dataInputStream.available() == 0) {
            return null;
        }
        int n2 = dataInputStream.readShort();
        if (n2 <= 0) {
            return null;
        }
        w[] wArray = new w[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            wArray[i2] = new w();
            wArray[i2].a(dataInputStream);
        }
        return wArray;
    }

    public final boolean b(am object) {
        if (object == null) {
            return false;
        }
        object = ((am)object).y();
        return this.a((int)object[0], (int)object[1]);
    }

    public final boolean a(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n3 >= this.t || n2 >= this.u) {
            return false;
        }
        w w2 = this.a(n2, n3, false);
        if (w2 != null && !w2.W) {
            return false;
        }
        int n4 = (n3 * this.u + n2) / 8;
        n2 = (n3 * this.u + n2) % 8;
        if (n4 < 0 || n4 >= this.G.length) {
            return true;
        }
        return (this.G[n4] & 1 << n2) == 0;
    }

    public final w b(int n2, int n3) {
        return this.a(n2, n3, false);
    }

    public final w a(int n2, int n3, boolean bl2) {
        if (this.a == null || this.a.length <= 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            w w2 = this.a[i2];
            if (w2.z() != n2 || w2.A() != n3 || bl2 && !w2.x) continue;
            return w2;
        }
        return null;
    }

    public final void i() {
        if (this.r != null) {
            this.r.S = true;
            this.r.e();
            this.r.l(0);
        }
        if (this.a != null) {
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                w w2 = this.a[i2];
                if (!w2.H && (w2.k != 2 || !w2.x)) continue;
                w2.e();
                w2.a(w2.O, w2.P, w2.Q, w2.R);
            }
        }
    }

    public final w a(int n2) {
        am am2 = y.a(((bj)((Object)am2)).a, n2);
        if (am2 != null) {
            return (w)am2;
        }
        return null;
    }

    public final bu b(int n2) {
        if (y.p.f != null && y.p.f.z == n2) {
            return y.p.f;
        }
        return this.a(n2);
    }

    public static byte[] a(int n2, int n3, int n4, int n5) {
        if (n2 == n4 && n3 == n5) {
            return null;
        }
        int n6 = n2;
        int n7 = n3;
        int n8 = 0;
        byte[] byArray = new byte[ab.a(n2, n4) + ab.a(n3, n5)];
        while (n6 != n4 || n7 != n5) {
            if (ab.a(n6, n4) >= ab.a(n7, n5)) {
                byArray[n8] = n4 > n6 ? (byte)0 : 1;
                n6 += n4 > n6 ? 1 : -1;
            } else {
                byArray[n8] = n5 > n7 ? 2 : 3;
                n7 += n5 > n7 ? 1 : -1;
            }
            ++n8;
        }
        return byArray;
    }

    public final byte[] b(int n2, int n3, int n4, int n5) {
        if (n2 == n4 && n3 == n5) {
            return null;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Object object = new int[]{n2, n3, ab.a(n2, n3, n4, n5), 4};
        vector2.addElement(object);
        do {
            Vector vector3 = vector2;
            Vector vector4 = vector;
            int n6 = n5;
            int n7 = n4;
            int n8 = n3;
            int n9 = n2;
            int n10 = object[1];
            int n11 = object[0];
            object = this;
            int n12 = n10 - 1;
            super.a(n11, n12, n9, n8, n7, n6, vector4, vector3, 2);
            n12 = n10 + 1;
            super.a(n11, n12, n9, n8, n7, n6, vector4, vector3, 3);
            n12 = n11 - 1;
            super.a(n12, n10, n9, n8, n7, n6, vector4, vector3, 0);
            n12 = n11 + 1;
            super.a(n12, n10, n9, n8, n7, n6, vector4, vector3, 1);
            int[] nArray = bj.a(vector);
            object = nArray;
            if (nArray == null) {
                return null;
            }
            vector.removeElement(object);
            vector2.addElement(object);
        } while (object[0] != n4 || object[1] != n5);
        return this.a(vector2, (int[])object, n2, n3);
    }

    private void a(int n2, int n3, int n4, int n5, int n6, int n7, Vector vector, Vector vector2, int n8) {
        if (!((bj)object).a(n2, n3)) {
            return;
        }
        int[] nArray = bj.a(n2, n3, vector);
        Object object = nArray;
        if (nArray != null) {
            return;
        }
        int[] nArray2 = bj.a(n2, n3, vector2);
        object = nArray2;
        if (nArray2 != null) {
            return;
        }
        int[] nArray3 = new int[4];
        object = nArray3;
        nArray3[0] = n2;
        object[1] = n3;
        object[2] = ab.a(n2, n3, n4, n5) + ab.a(n2, n3, n6, n7);
        object[3] = n8;
        vector.addElement(object);
    }

    private static int[] a(Vector vector) {
        if (vector.size() == 0) {
            return null;
        }
        int[] nArray = (int[])vector.elementAt(0);
        for (int i2 = 1; i2 < vector.size(); ++i2) {
            int[] nArray2 = (int[])vector.elementAt(i2);
            if (nArray2[2] >= nArray[2]) continue;
            nArray = nArray2;
        }
        return nArray;
    }

    private byte[] a(Vector vector, int[] nArray, int n2, int n3) {
        if (nArray == null || nArray[0] == n2 && nArray[1] == n3) {
            return null;
        }
        Object object = bj.c(nArray[0], nArray[1], nArray[3]);
        Vector vector2 = new Vector();
        vector2.addElement(new Integer(am.j(nArray[3])));
        while (object[0] != n2 || object[1] != n3) {
            nArray = bj.a((int)object[0], (int)object[1], vector);
            if (nArray == null) {
                return null;
            }
            object = bj.c(nArray[0], nArray[1], nArray[3]);
            vector2.addElement(new Integer(am.j(nArray[3])));
        }
        object = new byte[vector2.size()];
        for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
            object[i2] = ((Integer)vector2.elementAt(((Object)object).length - 1 - i2)).byteValue();
        }
        return object;
    }

    private static int[] a(int n2, int n3, Vector vector) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            int[] nArray = (int[])vector.elementAt(i2);
            if (nArray[0] != n2 || nArray[1] != n3) continue;
            return nArray;
        }
        return null;
    }

    private static int[] c(int n2, int n3, int n4) {
        switch (n4) {
            case 2: {
                return new int[]{n2, n3 + 1};
            }
            case 3: {
                return new int[]{n2, n3 - 1};
            }
            case 1: {
                return new int[]{n2 - 1, n3};
            }
            case 0: {
                return new int[]{n2 + 1, n3};
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final bb a(int n2, y y2) {
        bb bb2;
        DataInputStream dataInputStream;
        ByteArrayInputStream byteArrayInputStream;
        block16: {
            block15: {
                block14: {
                    block13: {
                        byteArrayInputStream = null;
                        dataInputStream = null;
                        try {
                            if (((bj)((Object)iOException2)).F == null) {
                                ab.a(null);
                                break block13;
                            }
                            byteArrayInputStream = new ByteArrayInputStream(((bj)((Object)iOException2)).F);
                            dataInputStream = new DataInputStream(byteArrayInputStream);
                            dataInputStream.readUTF();
                            dataInputStream.readByte();
                            dataInputStream.readByte();
                            dataInputStream.skip(8L);
                            int n3 = ab.a((int)dataInputStream.readByte());
                            if (n3 <= 0) {
                                ab.a(dataInputStream);
                                break block14;
                            }
                            int n4 = 0;
                            boolean bl2 = false;
                            for (int i2 = 0; i2 < n3; ++i2) {
                                byte by2 = dataInputStream.readByte();
                                int n5 = dataInputStream.readInt();
                                if (bl2) continue;
                                if (n2 == by2) {
                                    bl2 = true;
                                    continue;
                                }
                                n4 += n5;
                            }
                            if (!bl2) {
                                ab.a(dataInputStream);
                                break block15;
                            }
                            dataInputStream.skip(n4);
                            bb bb3 = bb.a(dataInputStream, null);
                            bb.a = y2;
                            bb2 = bb3;
                            ab.a(dataInputStream);
                            break block16;
                        }
                        catch (IOException iOException) {
                            IOException iOException2 = iOException;
                            iOException.printStackTrace();
                            return null;
                        }
                    }
                    ab.a(null);
                    return null;
                }
                ab.a(byteArrayInputStream);
                return null;
            }
            ab.a(byteArrayInputStream);
            return null;
        }
        ab.a(byteArrayInputStream);
        return bb2;
        finally {
            ab.a(dataInputStream);
            ab.a(byteArrayInputStream);
        }
    }

    public final void c(int n2, int n3) {
        int[] nArray = ab.b(this.d, this.e, n2, n3);
        this.d = nArray[0];
        this.e = nArray[1];
    }

    public final void a(int n2, int n3, int n4) {
        if (n2 != this.d) {
            this.d = ab.a(this.d, n2, n4);
        }
        if (n3 != this.e) {
            this.e = ab.a(this.e, n3, n4);
        }
    }

    public final byte[] j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(ab.b(this.b));
            int n2 = this.a == null ? 0 : this.a.length;
            dataOutputStream.writeByte(n2);
            if (n2 > 0) {
                for (int i2 = 0; i2 < this.a.length; ++i2) {
                    w w2 = this.a[i2];
                    dataOutputStream.writeByte(w2.z);
                    dataOutputStream.write(w2.b());
                }
            }
            byte[] byArray = byteArrayOutputStream.toByteArray();
            return byArray;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
        finally {
            ab.a(byteArrayOutputStream);
            ab.a(dataOutputStream);
        }
    }

    public final void a(byte[] object) {
        if (object == null) {
            return;
        }
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        try {
            dataInputStream.readByte();
            int n2 = ab.a(dataInputStream.readByte());
            if (n2 < 0) {
                return;
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = dataInputStream.readByte();
                w w2 = this.a(by2);
                if (w2 == null) continue;
                DataInputStream dataInputStream2 = dataInputStream;
                try {
                    short s2 = dataInputStream2.readShort();
                    w2.B = s2 << 4;
                    s2 = dataInputStream2.readShort();
                    w2.C = s2 << 4;
                    s2 = dataInputStream2.readByte();
                    w2.H = (s2 & 4) != 0;
                    w2.W = (s2 & 2) != 0;
                    w2.x = (s2 & 1) != 0;
                    w2.i(dataInputStream2.readByte());
                    w2.O = dataInputStream2.readByte();
                    w2.j = dataInputStream2.readByte();
                    w2.K = dataInputStream2.readUTF();
                    w2.P = dataInputStream2.readByte();
                    w2.R = dataInputStream2.readBoolean();
                    w2.U = dataInputStream2.readByte();
                    w2.y = dataInputStream2.readByte();
                    if (w2.k != 2) continue;
                    w2.o = dataInputStream2.readBoolean();
                    continue;
                }
                catch (IOException iOException) {
                    IOException iOException2 = iOException;
                    iOException.printStackTrace();
                }
            }
            return;
        }
        catch (IOException iOException) {
            IOException iOException3 = iOException;
            iOException.printStackTrace();
            return;
        }
        finally {
            ab.a((InputStream)object);
            ab.a(dataInputStream);
        }
    }

    public final void k() {
        if (this.E != null) {
            for (int i2 = this.E.length - 1; i2 >= 0; --i2) {
                ar ar2 = this.E[i2];
                this.E[i2].c = null;
            }
        }
    }

    public final void l() {
        if (this.r != null) {
            this.r.C();
        }
        if (this.a != null) {
            for (int i2 = this.a.length - 1; i2 >= 0; --i2) {
                this.a[i2].C();
            }
        }
    }

    public final void m() {
        InputStream inputStream = "".getClass().getResourceAsStream("/mms.dat");
        if (inputStream == null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            int n2 = dataInputStream.readByte();
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = dataInputStream.readByte();
                this.n = dataInputStream.readByte();
                this.n = (byte)ab.b(this.n, 3, 1);
                this.o = dataInputStream.readByte();
                this.o = (byte)ab.b(this.o, 3, 1);
                this.m = dataInputStream.readByte();
                this.l = dataInputStream.readByte();
                int n3 = dataInputStream.readByte();
                for (int i3 = 0; i3 < n3; ++i3) {
                    Object object = dataInputStream;
                    aj aj2 = new aj();
                    new aj().b = ((DataInputStream)object).readShort();
                    aj2.a = ba.f(aj2.b);
                    aj2.c[0] = ((DataInputStream)object).readByte();
                    aj2.c[1] = ((DataInputStream)object).readByte();
                    aj2.d = ((DataInputStream)object).readByte();
                    aj2.e = ((DataInputStream)object).readByte();
                    object = aj2;
                    if (by2 != this.b || ((aj)object).d <= 0 || ((aj)object).a == null) continue;
                    this.p.addElement(object);
                }
                if (by2 == this.b) break;
            }
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        finally {
            ab.a(dataInputStream);
            ab.a(inputStream);
        }
    }
}

