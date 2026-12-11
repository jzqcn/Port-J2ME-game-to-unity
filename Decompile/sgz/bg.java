/*
 * Decompiled with CFR 0.152.
 */
import game.a;
import javax.microedition.lcdui.Graphics;

public final class bg
extends ag {
    private static int f = 5851198;
    private static int p = 3021840;
    private int q = 0;
    private int r = 12;
    private int s = 16770123;
    private boolean t = true;
    private String[][] u = null;
    private int v = 0;
    private boolean w = false;
    private int x = 0;
    private int y = 0;
    private int z = 0;
    private String A = null;
    private int B = 0;
    private int C = 0;
    private int D = 0;
    private int E = 0;

    public bg(String string, String[] stringArray, boolean bl2) {
        this(string, stringArray, 4, 1, true);
    }

    public bg(String string, String[] stringArray, int n2, int n3, boolean bl2) {
        if (string != null && string.trim().length() != 0) {
            this.A = string;
        }
        this.t = bl2;
        this.a = 4;
        this.b = n3;
        this.n = 2455690;
        this.m = 0;
        this.a(stringArray);
    }

    public bg(String[] stringArray, boolean bl2) {
        this(stringArray, 4, bl2 ? 1 : 0, bl2);
    }

    public bg(String[] stringArray, int n2, int n3, boolean bl2) {
        this.t = bl2;
        this.a = 4;
        this.b = n3;
        this.n = 2455690;
        this.m = 0;
        this.a(stringArray);
    }

    public static boolean a(String object, boolean bl2) {
        String[] stringArray = new String[]{"\u786e\u5b9a", "\u53d6\u6d88"};
        object = object == null ? new bg(stringArray, 4, bl2 ? 1 : 0, bl2) : new bg((String)object, stringArray, 4, bl2 ? 1 : 0, bl2);
        ((j)object).d();
        return ((ag)object).h() == 0 && ((bg)object).i().equals("\u786e\u5b9a");
    }

    private void a(String[] stringArray) {
        int n2;
        int n3;
        if (stringArray == null) {
            return;
        }
        int n4 = (game.a.c << 2) / 5;
        if (this.A != null) {
            n4 = (n4 << 1) / 5;
        }
        int n5 = 0;
        int n6 = (game.a.b << 2) / 5;
        this.u = new String[stringArray.length][];
        int n7 = 0;
        for (n3 = 0; n3 < stringArray.length; ++n3) {
            this.u[n3] = ab.a(stringArray[n3], ab.a, n6 - 2 * this.r);
            n5 += this.u[n3].length;
            for (n2 = 0; n2 < this.u[n3].length; ++n2) {
                n7 = Math.max(n7, ab.a.stringWidth(this.u[n3][n2]));
            }
        }
        if (this.A == null) {
            n6 = Math.min(n6, n7 + 2 * this.r);
        }
        if (this.A != null) {
            this.B = ab.a(this.A, n6);
            this.D = ((game.a.c << 2) * 3 / 25 - Math.max(ba.o.getHeight(), ba.e.getHeight())) / ab.b;
        }
        this.v = n5;
        n2 = n4 / ab.b;
        if (n5 > n2) {
            n3 = n2 * ab.b;
            this.w = true;
            n6 += 10;
        } else {
            n3 = n5 * ab.b;
            this.w = false;
        }
        int n8 = this.A == null ? 0 : (game.a.c << 2) * 3 / 25;
        this.i = n6 + 8;
        this.j = (n3 += n8) + 8;
        this.c = (game.a.b - this.i) / 2;
        this.d = (game.a.c - this.j) / 2;
        this.q = Math.min(n2, n5);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.E = (this.E + 1) % 20;
        int[] nArray = ab.a(graphics);
        graphics.clipRect(this.c, this.d, this.i, this.j);
        this.b(graphics, n2, n3);
        if (this.v == 0) {
            return;
        }
        int n4 = ab.b * this.u[this.x].length;
        int n5 = this.c + this.r;
        int n6 = this.d + 4;
        int n7 = this.i - 2 * this.r;
        if (this.A != null) {
            graphics.setColor(73513);
            graphics.fillRect(n2, n6, this.i, (game.a.c << 2) * 3 / 25);
            ab.a(graphics, this.A, 0xFFFFFF, n6 - this.C * ab.b, this.c + this.r, n6, this.i - 2 * this.r, ab.b * this.D, true);
            n6 += (game.a.c << 2) * 3 / 25 + 1;
            if (this.B / this.D > 0) {
                ab.b(graphics, ba.e, this.C / this.D + 1, n2 + this.i / 2 - ba.f / 2, n6 - 1, 40);
                ab.b(graphics, ba.e, n2 + this.i / 2, n6 - 1, 33);
                ab.b(graphics, ba.e, this.B / this.D + 1, n2 + this.i / 2 + ba.f / 2, n6 - 1, 36);
                graphics.drawImage(ba.o, n2 + this.i / 2 - ba.f / 2 - ("" + (this.C + 1)).length() * ba.f - 4 - this.E / 5, n6 - 1, 40);
                ab.a(graphics, ba.o, 2, n2 + this.i / 2 + ba.f / 2 + ("" + this.B / this.D + 1).length() * ba.f + this.E / 5, n6 - 1, 36);
            }
        }
        int n8 = this.y;
        int n9 = this.z;
        int n10 = n6;
        int n11 = 0;
        while (n11 < this.q) {
            if (n8 == this.x && n9 == 0) {
                graphics.setColor(73511);
                graphics.fillRect(n5, n6, n7 - 1, n4);
            }
            if (n8 == this.x) {
                graphics.setColor(this.s);
            } else {
                graphics.setColor(this.m);
            }
            graphics.drawString(this.u[n8][n9], n2 + this.i / 2, n6, 17);
            if (++n9 >= this.u[n8].length) {
                n9 = 0;
                ++n8;
            }
            ++n11;
            n6 += ab.b;
        }
        if (this.w) {
            n11 = this.a(this.y);
            ab.a(graphics, this.v, n11 + this.z, this.q, this.c + this.i - 6, n10, this.j - 4 - n10 + n3);
        }
        this.c(graphics);
        ab.a(graphics, nArray);
    }

    public final boolean a(int n2, int n3) {
        switch (n2) {
            case -7: {
                if (!this.t) break;
                this.k = 1;
                return true;
            }
            case 50: {
                v0.x = (this.x - 1 + this.u.length) % this.u.length;
                this.k();
                break;
            }
            case 56: {
                v1.x = (this.x + 1) % this.u.length;
                this.k();
                break;
            }
            case 52: {
                if (this.B <= this.D) break;
                this.C = (this.C / this.D - 1 + this.B / this.D + 1) % (this.B / this.D + 1) * this.D;
                break;
            }
            case 54: {
                if (this.B <= this.D) break;
                this.C = (this.C / this.D + 1 + this.B / this.D + 1) % (this.B / this.D + 1) * this.D;
                break;
            }
            case -6: 
            case 53: {
                this.k = 0;
                return true;
            }
        }
        return false;
    }

    private void k() {
        int n2;
        if (this.x < this.y || this.x == this.y && this.z != 0) {
            this.y = this.x;
            this.z = 0;
            return;
        }
        int n3 = this.x;
        int n4 = this.z;
        int n5 = this.y;
        bg bg2 = this;
        if (n5 < 0 || n5 >= bg2.u.length || n3 < 0 || n3 >= bg2.u.length || n4 < 0 || n4 >= bg2.u[n5].length) {
            n2 = -1;
        } else if (n5 == n3) {
            n2 = 0;
        } else {
            n4 = bg2.u[n5].length - n4;
            ++n5;
            while (n5 < n3) {
                n4 += bg2.u[n5].length;
                ++n5;
            }
            n2 = n4 = n4 + bg2.u[n3].length;
        }
        if (n2 <= this.q) {
            return;
        }
        this.y = this.x + 1;
        for (int i2 = this.q; i2 > 0; i2 -= this.u[this.y].length) {
            --this.y;
            if (i2 >= this.u[this.y].length) {
                this.z = 0;
                continue;
            }
            this.z = this.u[this.y].length - i2;
            break;
        }
    }

    private int a(int n2) {
        if (this.u == null || n2 < 0 || n2 >= this.u.length) {
            return 0;
        }
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 += this.u[i2].length;
        }
        return n3;
    }

    public final String i() {
        if (this.x < 0 || this.u == null || this.x >= this.u.length) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < this.u[this.x].length; ++i2) {
            stringBuffer.append(this.u[this.x][i2]);
        }
        return stringBuffer.toString();
    }

    public final int j() {
        return this.x;
    }
}

