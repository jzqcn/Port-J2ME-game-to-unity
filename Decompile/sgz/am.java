/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public abstract class am {
    private static byte a = 1;
    private static byte b = (byte)2;
    private static byte[] c = new byte[]{3, 0, 2, 1};
    public short z = (short)-1;
    public byte A = (byte)-1;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public int E = 0;
    public String F = null;
    protected int G = 4;
    public boolean H = true;
    public int I = 4;

    public am(byte by2) {
        this.A = by2;
    }

    public final void i(int n2) {
        if (n2 < 0 || n2 > 3) {
            return;
        }
        this.G = n2;
    }

    public final int x() {
        return this.G;
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 2: {
                this.C += n3;
                return;
            }
            case 3: {
                this.C -= n3;
                return;
            }
            case 1: {
                this.B -= n3;
                return;
            }
            case 0: {
                this.B += n3;
            }
        }
    }

    public final int[] y() {
        am am2 = this;
        int n2 = am2.B / 16;
        am2 = this;
        int n3 = am2.C / 16;
        switch (this.G) {
            case 2: {
                break;
            }
            case 3: {
                --n3;
                break;
            }
            case 1: {
                break;
            }
            case 0: {
                ++n2;
            }
        }
        return new int[]{--n2, ++n3};
    }

    public final int z() {
        return this.B / 16;
    }

    public final int A() {
        return this.C / 16;
    }

    public abstract void a(Graphics var1, int var2, int var3);

    public static byte j(int n2) {
        switch (n2) {
            case 2: {
                return 3;
            }
            case 3: {
                return 2;
            }
            case 1: {
                return 0;
            }
            case 0: {
                return 1;
            }
        }
        return 4;
    }

    public static int b(int n2, int n3) {
        int n4;
        for (n4 = 0; n4 < c.length && n2 != c[n4]; ++n4) {
        }
        if (n4 >= c.length) {
            return 4;
        }
        if (n3 == a) {
            n4 = (n4 + 1) % c.length;
            return c[n4];
        }
        if (n3 == b) {
            n4 = (n4 - 1 + c.length) % c.length;
            return c[n4];
        }
        return 4;
    }

    public static int a(am am2, am am3) {
        if (am2 == null || am3 == null) {
            return 0;
        }
        int n2 = ab.a(am2.B, am2.C, am3.B, am3.C);
        return n2;
    }

    public static int k(int n2) {
        switch (n2) {
            case 50: {
                return 3;
            }
            case 56: {
                return 2;
            }
            case 52: {
                return 1;
            }
            case 54: {
                return 0;
            }
        }
        return 4;
    }
}

