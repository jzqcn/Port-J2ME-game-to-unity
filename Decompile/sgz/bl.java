/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public abstract class bl {
    public short e = (short)-1;
    public byte f = (byte)-1;
    public String g = "";
    protected String h = "";
    public int i = 0;

    public bl(byte by2) {
        this.f = by2;
    }

    public String a_() {
        return this.h;
    }

    public static final String a(byte by2) {
        switch (by2) {
            case 16: {
                return "\u571f";
            }
            case 8: {
                return "\u706b";
            }
            case 1: {
                return "\u91d1";
            }
            case 4: {
                return "\u6c34";
            }
            case 2: {
                return "\u6728";
            }
            case 32: {
                return "\u795e";
            }
        }
        return "\u65e0\u5c5e\u6027";
    }

    public static final String a(int n2) {
        switch (n2) {
            case 2: {
                return "\u707c\u4f24";
            }
            case 8: {
                return "\u51b0\u51bb";
            }
            case 16: {
                return "\u8bc5\u5492";
            }
            case 1: {
                return "\u51cf\u653b";
            }
            case 32: {
                return "\u6df7\u4e71";
            }
            case 4: {
                return "\u51cf\u9632";
            }
            case 64: {
                return "\u590d\u6d3b";
            }
            case 128: {
                return "\u52a0\u653b";
            }
            case 256: {
                return "\u52a0\u9632";
            }
            case 512: {
                return "\u52a0\u901f";
            }
            case 127: {
                return "\u89e3\u9664\u6240\u6709\u5f02\u5e38\u72b6\u6001";
            }
            case 0: {
                return "\u65e0";
            }
        }
        return "" + n2;
    }

    protected abstract void a(DataInputStream var1);

    public abstract int a(ak var1, ak var2);

    public static bl b(DataInputStream dataInputStream) {
        bl bl2;
        byte by2 = dataInputStream.readByte();
        switch (by2) {
            case 1: {
                bl2 = new bd();
                break;
            }
            case 2: {
                bl2 = new av();
                break;
            }
            case 3: {
                bl2 = new by();
                break;
            }
            case 5: {
                bl2 = new v(5);
                break;
            }
            case 4: {
                bl2 = new v(4);
                break;
            }
            case 6: {
                bl2 = new az();
                break;
            }
            default: {
                return null;
            }
        }
        DataInputStream dataInputStream2 = dataInputStream;
        bl bl3 = bl2;
        bl2.e = dataInputStream2.readShort();
        bl3.g = dataInputStream2.readUTF();
        bl3.h = dataInputStream2.readUTF();
        bl3.i = dataInputStream2.readShort();
        bl2.a(dataInputStream);
        return bl2;
    }

    public static final String b(int n2) {
        switch (n2) {
            case -12: {
                return "\u6062\u590d";
            }
            case -14: {
                return "\u6355\u83b7\u6210\u529f";
            }
            case -16: {
                return "\u6355\u83b7\u5931\u8d25";
            }
        }
        return null;
    }

    public boolean b() {
        return false;
    }

    public static int c(int n2) {
        switch (n2) {
            case 16: {
                return 12160328;
            }
            case 1: {
                return 16315392;
            }
            case 2: {
                return 45108;
            }
            case 8: {
                return 14614564;
            }
            case 4: {
                return 4177135;
            }
        }
        return 0xFFFFFF;
    }

    public static boolean a(byte by2, byte by3) {
        if (by2 == 4 && by3 == 8) {
            return true;
        }
        if (by2 == 8 && by3 == 1) {
            return true;
        }
        if (by2 == 1 && by3 == 2) {
            return true;
        }
        if (by2 == 2 && by3 == 16) {
            return true;
        }
        return by2 == 16 && by3 == 4;
    }

    public static boolean b(byte by2, byte by3) {
        if (by2 == 4 && by3 == 2) {
            return true;
        }
        if (by2 == 8 && by3 == 16) {
            return true;
        }
        if (by2 == 1 && by3 == 4) {
            return true;
        }
        if (by2 == 2 && by3 == 8) {
            return true;
        }
        return by2 == 16 && by3 == 1;
    }
}

