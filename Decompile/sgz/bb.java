/*
 * Decompiled with CFR 0.152.
 */
import game.GameMIDlet;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Image;

public final class bb {
    private int b = -1;
    private Object c = null;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private int k = -1;
    private int l = 0;
    private bb[] m = null;
    private int n = 0;
    private String o = null;
    private String p = null;
    private int q = 2;
    private bb r = null;
    public static y a = null;
    private static String[] s = new String[]{"\u4fdd\u5b58", "\u8fd4\u56de"};
    private static String[] t = new String[]{"\u8d2d\u4e70", "\u5356\u51fa", "\u79bb\u5f00"};

    private bb(int n2) {
        this.b = n2;
    }

    public static bb a(DataInputStream object, bb bb2) {
        if (object == null) {
            return null;
        }
        try {
            bb bb3;
            byte by2 = ((DataInputStream)object).readByte();
            switch (by2) {
                case 4: {
                    bb3 = new bb(4);
                    new bb(4).m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 1: {
                    bb3 = new bb(1);
                    new bb(1).o = ((DataInputStream)object).readUTF();
                    bb3.i = ab.a((int)((DataInputStream)object).readByte());
                    bb3.h = ((DataInputStream)object).readByte();
                    if ((bb3.h & 1) != 0) {
                        bb3.p = ((DataInputStream)object).readUTF();
                    }
                    if ((bb3.h & 2) != 0) {
                        bb3.j = ((DataInputStream)object).readByte();
                    }
                    break;
                }
                case 2: {
                    bb3 = new bb(2);
                    new bb(2).o = ((DataInputStream)object).readUTF();
                    int n2 = ((DataInputStream)object).readByte();
                    bb[] bbArray = null;
                    if (n2 > 0) {
                        bbArray = new bb[n2];
                        for (int i2 = 0; i2 < n2; ++i2) {
                            bbArray[i2] = bb.a((DataInputStream)object, bb3);
                        }
                    }
                    bb3.m = bbArray;
                    break;
                }
                case 3: {
                    bb3 = new bb(3);
                    new bb(3).o = ((DataInputStream)object).readUTF();
                    int n3 = ((DataInputStream)object).readShort();
                    if (n3 > 0) {
                        bb3.m = new bb[n3];
                        for (int i3 = 0; i3 < n3; ++i3) {
                            bb3.m[i3] = bb.a((DataInputStream)object, bb3);
                        }
                    }
                    break;
                }
                case 5: {
                    bb3 = new bb(5);
                    new bb(5).h = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.d = ((DataInputStream)object).readShort();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.i = ((DataInputStream)object).readShort();
                    break;
                }
                case 7: {
                    bb3 = new bb(7);
                    new bb(7).j = ((DataInputStream)object).readByte();
                    if ((bb3.j >> 4 & 0xF) == 2) {
                        bb3.h = ((DataInputStream)object).readByte();
                    }
                    switch (bb3.j & 0xF) {
                        case 2: {
                            bb3.i = ((DataInputStream)object).readShort();
                            bb3.k = ((DataInputStream)object).readByte();
                            break;
                        }
                        case 1: {
                            bb3.d = ((DataInputStream)object).readShort();
                            bb3.e = ((DataInputStream)object).readShort();
                        }
                    }
                    break;
                }
                case 8: {
                    bb bb4;
                    byte by3 = by2 = ((DataInputStream)object).readByte();
                    bb bb5 = new bb(8);
                    new bb(8).j = by3;
                    bb3 = bb4 = bb5;
                    break;
                }
                case 6: {
                    bb bb6;
                    byte by4;
                    by2 = ((DataInputStream)object).readByte();
                    byte by5 = by4 = ((DataInputStream)object).readByte();
                    byte by6 = by2;
                    bb3 = new bb(6);
                    new bb(6).j = by6;
                    bb3.k = by5;
                    bb3 = bb6 = bb3;
                    break;
                }
                case 9: {
                    bb3 = new bb(9);
                    new bb(9).d = ((DataInputStream)object).readShort();
                    bb3.e = ((DataInputStream)object).readByte();
                    if (bb3.e == 0) {
                        bb3.f = ((DataInputStream)object).readShort();
                        bb3.g = ((DataInputStream)object).readShort();
                        break;
                    }
                    bb3.h = ab.a(((DataInputStream)object).readByte());
                    break;
                }
                case 10: {
                    bb3 = new bb(10);
                    new bb(10).h = ((DataInputStream)object).readShort();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.g = ((DataInputStream)object).readShort();
                    bb3.d = ((DataInputStream)object).readBoolean() ? 1 : 0;
                    bb3.e = ((DataInputStream)object).readBoolean() ? 1 : 0;
                    int n4 = ((DataInputStream)object).readShort();
                    if (n4 > 0) {
                        bb3.m = new bb[n4];
                        for (int i4 = 0; i4 < n4; ++i4) {
                            bb3.m[i4] = bb.a((DataInputStream)object, bb3);
                        }
                    }
                    break;
                }
                case 12: {
                    bb3 = new bb(12);
                    new bb(12).j = ab.a((int)((DataInputStream)object).readByte());
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.d = ((DataInputStream)object).readByte();
                    break;
                }
                case 14: {
                    bb3 = new bb(14);
                    new bb(14).h = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.g = ((DataInputStream)object).readShort();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.f = ((DataInputStream)object).readByte();
                    if (bb3.f == 1) {
                        bb3.d = ((DataInputStream)object).readShort();
                        bb3.e = ((DataInputStream)object).readShort();
                    }
                    bb3.o = ((DataInputStream)object).readUTF();
                    bb3.j |= ((DataInputStream)object).readByte() << 8;
                    break;
                }
                case 15: {
                    bb3 = new bb(15);
                    new bb(15).h = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.k = ((DataInputStream)object).readByte();
                    break;
                }
                case 16: {
                    bb3 = new bb(16);
                    byte by7 = ((DataInputStream)object).readByte();
                    bb3.j = by7;
                    switch (by7) {
                        case 0: {
                            bb3.k = ab.a((int)((DataInputStream)object).readByte());
                            break;
                        }
                        case 1: {
                            bb3.h = ((DataInputStream)object).readShort();
                            bb3.k = ab.a((int)((DataInputStream)object).readByte());
                        }
                    }
                    bb3.f = ((DataInputStream)object).readByte();
                    bb3.d = ((DataInputStream)object).readShort();
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 17: {
                    bb3 = new bb(17);
                    int n5 = ((DataInputStream)object).readShort();
                    if (n5 >= 0) {
                        bb3.m = new bb[n5];
                        for (int i5 = 0; i5 < n5; ++i5) {
                            bb3.m[i5] = bb.a((DataInputStream)object, bb3);
                        }
                    }
                    break;
                }
                case 18: {
                    bb3 = new bb(18);
                    int n6 = ((DataInputStream)object).readShort();
                    if (n6 >= 0) {
                        bb3.m = new bb[n6];
                        for (int i6 = 0; i6 < n6; ++i6) {
                            bb3.m[i6] = bb.a((DataInputStream)object, bb3);
                        }
                    }
                    break;
                }
                case 19: {
                    bb3 = new bb(19);
                    new bb(19).m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 20: {
                    bb3 = new bb(20);
                    new bb(20).m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 24: {
                    object = new bb(24);
                    bb3 = object;
                    break;
                }
                case 25: {
                    bb3 = new bb(25);
                    byte by8 = ((DataInputStream)object).readByte();
                    bb3.j = by8;
                    int n7 = ab.a((int)((DataInputStream)object).readByte());
                    if (n7 > 0) {
                        bb3.m = new bb[n7];
                        for (int i7 = 0; i7 < n7; ++i7) {
                            bb3.m[i7] = bb.a((DataInputStream)object, bb3);
                        }
                    }
                    break;
                }
                case 26: {
                    bb3 = new bb(26);
                    new bb(26).o = ((DataInputStream)object).readUTF();
                    bb3.j = ((DataInputStream)object).readByte();
                    break;
                }
                case 28: {
                    bb3 = new bb(28);
                    break;
                }
                case 27: {
                    bb3 = new bb(27);
                    new bb(27).m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 31: {
                    bb3 = new bb(31);
                    new bb(31).d = ((DataInputStream)object).readShort();
                    bb3.e = ((DataInputStream)object).readShort();
                    bb3.f = ((DataInputStream)object).readShort();
                    bb3.d |= ((DataInputStream)object).readByte() << 16;
                    bb3.e |= ((DataInputStream)object).readByte() << 16;
                    bb3.f |= ((DataInputStream)object).readByte() << 16;
                    bb3.o = ((DataInputStream)object).readUTF();
                    int n8 = bb3.g = ((DataInputStream)object).readBoolean() ? 1 : 0;
                    if (bb3.g == 1) {
                        bb3.h = ((DataInputStream)object).readShort();
                        bb3.i = ((DataInputStream)object).readShort();
                        bb3.j = ((DataInputStream)object).readShort();
                        bb3.h |= ((DataInputStream)object).readByte() << 16;
                        bb3.i |= ((DataInputStream)object).readByte() << 16;
                        bb3.j |= ((DataInputStream)object).readByte() << 16;
                        bb3.p = ((DataInputStream)object).readUTF();
                    }
                    bb3.g |= ((DataInputStream)object).readByte() << 8;
                    bb3.g |= ((DataInputStream)object).readByte() << 16;
                    bb3.g |= ((DataInputStream)object).readByte() << 24;
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 32: {
                    bb3 = new bb(32);
                    new bb(32).h = ((DataInputStream)object).readShort();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.d = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    break;
                }
                case 34: {
                    bb3 = new bb(34);
                    new bb(34).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    break;
                }
                case 35: {
                    bb3 = new bb(35);
                    new bb(35).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    break;
                }
                case 36: {
                    bb3 = new bb(36);
                    new bb(36).h = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.i = ((DataInputStream)object).readShort();
                    break;
                }
                case 37: {
                    bb3 = new bb(37);
                    new bb(37).j = ((DataInputStream)object).readByte();
                    break;
                }
                case 38: {
                    bb3 = new bb(38);
                    new bb(38).h = ((DataInputStream)object).readShort();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.j = ((DataInputStream)object).readByte();
                    break;
                }
                case 39: {
                    bb3 = new bb(39);
                    new bb(39).o = ((DataInputStream)object).readUTF();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.d = ((DataInputStream)object).readShort();
                    bb3.f = ((DataInputStream)object).readByte();
                    break;
                }
                case 40: {
                    bb3 = new bb(40);
                    int n9 = ((DataInputStream)object).readShort();
                    if (n9 > 0) {
                        int[] nArray = new int[n9];
                        for (int i8 = 0; i8 < n9; ++i8) {
                            nArray[i8] = ((DataInputStream)object).readShort();
                        }
                        bb3.c = nArray;
                    }
                    break;
                }
                case 42: {
                    bb3 = new bb(42);
                    new bb(42).j = (byte)(((DataInputStream)object).readBoolean() ? 1 : 0);
                    break;
                }
                case 43: {
                    bb3 = new bb(43);
                    new bb(43).h = ((DataInputStream)object).readShort();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 44: {
                    bb3 = new bb(44);
                    break;
                }
                case 45: {
                    bb3 = new bb(45);
                    break;
                }
                case 46: {
                    bb3 = new bb(46);
                    break;
                }
                case 47: {
                    bb3 = new bb(47);
                    break;
                }
                case 48: {
                    bb3 = new bb(48);
                    new bb(48).h = ((DataInputStream)object).readShort();
                    bb3.o = ((DataInputStream)object).readUTF();
                    bb3.p = ((DataInputStream)object).readUTF();
                    break;
                }
                case 50: {
                    object = new bb(50);
                    bb3 = object;
                    break;
                }
                case 51: {
                    bb3 = new bb(51);
                    break;
                }
                case 52: {
                    bb3 = new bb(52);
                    break;
                }
                case 53: {
                    bb3 = new bb(53);
                    new bb(53).h = ((DataInputStream)object).readShort();
                    break;
                }
                case 54: {
                    bb3 = new bb(54);
                    new bb(54).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.f = ((DataInputStream)object).readByte();
                    bb3.h = ((DataInputStream)object).readByte();
                    break;
                }
                case 55: {
                    bb3 = new bb(55);
                    new bb(55).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.d = ((DataInputStream)object).readInt();
                    break;
                }
                case 56: {
                    bb3 = new bb(56);
                    break;
                }
                case 57: {
                    bb3 = new bb(57);
                    new bb(57).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.f = ((DataInputStream)object).readByte();
                    break;
                }
                case 58: {
                    bb3 = new bb(58);
                    break;
                }
                case 60: {
                    bb3 = new bb(60);
                    new bb(60).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.f = ((DataInputStream)object).readByte();
                    break;
                }
                case 62: {
                    bb3 = new bb(62);
                    new bb(62).o = ((DataInputStream)object).readUTF();
                    bb3.p = ((DataInputStream)object).readUTF();
                    bb3.d = ((DataInputStream)object).readByte();
                    if (bb3.d == 1) {
                        bb3.e = ((DataInputStream)object).readByte();
                        bb3.f = ((DataInputStream)object).readByte();
                    }
                    break;
                }
                case 63: {
                    bb3 = new bb(63);
                    new bb(63).j = ((DataInputStream)object).readByte();
                    bb3.d = ((DataInputStream)object).readBoolean() ? 1 : 0;
                    break;
                }
                case 64: {
                    bb3 = new bb(64);
                    new bb(64).j = ((DataInputStream)object).readByte();
                    bb3.k = ((DataInputStream)object).readByte();
                    bb3.f = ((DataInputStream)object).readByte();
                    bb3.h = ((DataInputStream)object).readByte();
                    bb3.i = ((DataInputStream)object).readByte();
                    bb3.d = ((DataInputStream)object).readByte();
                    bb3.g = ((DataInputStream)object).readByte();
                    break;
                }
                case 65: {
                    bb3 = new bb(65);
                    new bb(65).j = ab.a((int)((DataInputStream)object).readByte());
                    bb3.k = ((DataInputStream)object).readByte();
                    break;
                }
                case 66: {
                    bb3 = new bb(66);
                    new bb(66).m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 67: {
                    bb3 = new bb(67);
                    new bb(67).h = ((DataInputStream)object).readShort();
                    break;
                }
                case 68: {
                    bb3 = new bb(68);
                    break;
                }
                case 69: {
                    bb3 = new bb(69);
                    new bb(69).h = ((DataInputStream)object).readShort();
                    bb3.i = ((DataInputStream)object).readShort();
                    bb3.d = ((DataInputStream)object).readShort();
                    bb3.g = ((DataInputStream)object).readShort();
                    break;
                }
                case 70: {
                    bb3 = new bb(70);
                    break;
                }
                case 71: {
                    bb3 = new bb(71);
                    new bb(71).j = ((DataInputStream)object).readByte();
                    break;
                }
                case 49: {
                    bb3 = new bb(49);
                    new bb(49).o = ((DataInputStream)object).readUTF();
                    bb3.j = ((DataInputStream)object).readByte();
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 72: {
                    bb3 = new bb(72);
                    new bb(72).d = ((DataInputStream)object).readByte();
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 73: {
                    bb3 = new bb(73);
                    new bb(73).d = ((DataInputStream)object).readShort();
                    bb3.e = ((DataInputStream)object).readByte();
                    bb3.f = ((DataInputStream)object).readByte();
                    break;
                }
                case 74: {
                    object = new bb(74);
                    bb3 = object;
                    break;
                }
                case 75: {
                    bb3 = new bb(75);
                    break;
                }
                case 76: {
                    bb3 = new bb(76);
                    new bb(76).m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 77: {
                    bb3 = new bb(77);
                    new bb(77).d = ((DataInputStream)object).readByte();
                    bb3.e = ((DataInputStream)object).readShort();
                    bb3.f = ((DataInputStream)object).readShort();
                    bb3.g = ((DataInputStream)object).readShort();
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 81: {
                    bb3 = new bb(81);
                    new bb(81).d = ((DataInputStream)object).readByte();
                    bb3.e = ((DataInputStream)object).readShort();
                    bb3.f = ((DataInputStream)object).readShort();
                    bb3.g = ((DataInputStream)object).readShort();
                    bb3.m = bb.b((DataInputStream)object, bb3);
                    break;
                }
                case 78: {
                    bb3 = new bb(78);
                    new bb(78).d = ((DataInputStream)object).readByte();
                    bb3.e = ((DataInputStream)object).readBoolean() ? 1 : 0;
                    bb3.o = ((DataInputStream)object).readUTF();
                    bb3.p = ((DataInputStream)object).readUTF();
                    break;
                }
                case 79: {
                    bb3 = new bb(79);
                    new bb(79).d = ((DataInputStream)object).readByte();
                    break;
                }
                case 80: {
                    bb3 = new bb(80);
                    new bb(80).d = ((DataInputStream)object).readByte();
                    break;
                }
                default: {
                    return null;
                }
            }
            bb3.r = bb2;
            return bb3;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return null;
        }
    }

    private void b() {
        if (bb.a.g == null) {
            v0.q = 1;
            return;
        }
        bu bu2 = bb.a.f;
        boolean bl2 = true;
        for (int i2 = 0; i2 < bb.a.g.length; ++i2) {
            int n2;
            aw aw2 = bb.a.g[i2];
            if (aw2.B != bu2.B) {
                bl2 = false;
                int n3 = n2 = aw2.B < bu2.B ? 0 : 1;
                if (aw2.x() != n2) {
                    aw2.i(n2);
                    aw2.a(true);
                }
                aw2.B = ab.a(aw2.B, bu2.B, 2);
                continue;
            }
            if (aw2.C != bu2.C) {
                bl2 = false;
                int n4 = n2 = aw2.C < bu2.C ? 2 : 3;
                if (aw2.x() != n2) {
                    aw2.i(n2);
                    aw2.a(true);
                }
                aw2.C = ab.a(aw2.C, bu2.C, 2);
                continue;
            }
            aw2.a(false);
        }
        if (bl2) {
            bb.a.h = false;
            v3.q = 1;
        }
    }

    private static Object[] c() {
        InputStream inputStream = "".getClass().getResourceAsStream("/wmp.dat");
        if (inputStream == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            int n2 = dataInputStream.readByte();
            if (n2 <= 0) {
                return null;
            }
            short[][] sArray = new short[n2][5];
            String[] stringArray = new String[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                sArray[i2][0] = dataInputStream.readByte();
                sArray[i2][1] = dataInputStream.readByte();
                sArray[i2][2] = dataInputStream.readByte();
                stringArray[i2] = dataInputStream.readUTF();
                sArray[i2][3] = dataInputStream.readShort();
                sArray[i2][4] = dataInputStream.readShort();
                dataInputStream.readShort();
                dataInputStream.readShort();
            }
            Object[] objectArray = new Object[]{stringArray, sArray};
            return objectArray;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
        finally {
            ab.a(inputStream);
            ab.a(dataInputStream);
        }
    }

    public final boolean a() {
        return this.q == 1;
    }

    private void d() {
        this.q = 1;
    }

    private void e() {
        this.q = 2;
        this.n = 0;
        this.l = 0;
        if (this.m != null) {
            for (int i2 = 0; i2 < this.m.length; ++i2) {
                this.m[i2].e();
            }
        }
    }

    private static bb[] b(DataInputStream dataInputStream, bb bb2) {
        try {
            int n2 = dataInputStream.readShort();
            if (n2 <= 0) {
                return null;
            }
            bb[] bbArray = new bb[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                bbArray[i2] = bb.a(dataInputStream, bb2);
            }
            return bbArray;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
    }

    private static bb[] a(byte[] byArray, am am2, int n2) {
        if (byArray == null || byArray.length == 0 || am2 == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            int n3 = byArray[i2];
            int n4 = 1;
            while (i2 + 1 < byArray.length && n3 == byArray[i2 + 1]) {
                n4 = (short)(n4 + 1);
                ++i2;
            }
            int n5 = n2;
            int n6 = n3;
            int n7 = n4;
            n4 = am2.z;
            bb bb2 = new bb(5);
            new bb(5).h = n4;
            bb2.j = n3;
            bb2.d = n7;
            bb2.k = n6;
            bb2.i = n5;
            bb bb3 = bb2;
            vector.addElement(bb3);
        }
        if (vector.isEmpty()) {
            return null;
        }
        Object[] objectArray = new bb[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private bb f() {
        while (bb2.r != null) {
            bb bb2 = bb2.r;
        }
        return bb2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void a(int var1_1) {
        if (this.a()) {
            return;
        }
        block0 : switch (this.b) {
            case 5: {
                if (this.l == 0) {
                    var1_2 = y.p.l.b(this.h);
                    if (var1_2 == null) {
                        var3_26 = this;
                        this.q = 1;
                        break;
                    }
                    this.c = var1_2;
                    if (this.i == 0) {
                        this.i = 4;
                    }
                    this.e = (this.d << 4) / this.i;
                    var1_2.i(this.k);
                    if (!var1_2.J) {
                        var1_2.a(true);
                    }
                }
                var1_3 = (bu)this.c;
                var1_3.a(this.j, this.i);
                ++this.l;
                if (this.l >= this.e) {
                    var3_27 = this;
                    this.q = 1;
                    var2_86 = var1_3;
                    if (!var2_86.J) {
                        var2_86.i(this.k);
                        var2_86.a(false);
                    }
                }
                return;
            }
            case 1: {
                if (this.l == 0) {
                    var2_87 = y.p.l.b(this.i);
                    if ((this.h & 1) == 0) {
                        v0 = this.p = var2_87 == null ? "" : var2_87.F;
                    }
                    if ((this.h & 2) == 0) {
                        this.j = var2_87 == null ? -1 : var2_87.U;
                    }
                    var3_28 = ab.b("/head" + this.j + ".png");
                    var4_110 = new k(this.p, this.o, (Image)var3_28, this.h & -4);
                    var4_110.a();
                    bb.a.n.addElement(var4_110);
                    this.c = var4_110;
                    ++this.l;
                    if (var2_87 != null) {
                        bb.a.m.addElement(ba.B);
                        ba.B.c(0, -1);
                        ba.B.B = var2_87.B - y.p.l.d + 8 + y.p.l.f;
                        ba.B.C = var2_87.C - 24 - y.p.l.e + y.p.l.g;
                    }
                }
                ba.B.f();
                var2_87 = (k)this.c;
                if (var2_87.a(var1_1, game.a.c())) {
                    var2_87.b();
                    var3_28 = this;
                    this.q = 1;
                    bb.a.n.removeElement(this.c);
                    bb.a.m.removeElement(ba.B);
                }
                return;
            }
            case 2: {
                this.d(var1_1);
                return;
            }
            case 6: {
                var1_4 = y.p.l.b(this.j);
                if (var1_4 != null) {
                    var1_4.i(this.k);
                    var1_4.a(false);
                }
                var3_29 = this;
                this.q = 1;
                return;
            }
            case 7: {
                if (this.l == 0) {
                    var3_30 = this;
                    var4_111 = y.p.l;
                    if ((var3_30.j & 15) == 2) {
                        var5_119 = var4_111.b(var3_30.i);
                        if (var5_119 != null) {
                            var3_30.d = var5_119.B + 8 - game.a.d;
                            var3_30.e = var5_119.C - 8 - game.a.e;
                        } else {
                            var3_30.d = var4_111.d;
                            var3_30.e = var4_111.e;
                        }
                    } else {
                        var3_30.d = (var3_30.d << 4) + 8 - game.a.d;
                        var3_30.e = (var3_30.e << 4) + 8 - game.a.e;
                    }
                    ba.b = 2;
                    if (var3_30.d < 0) {
                        var3_30.d = 0;
                    } else if (var3_30.d + game.a.b > var4_111.c()) {
                        var3_30.d = var4_111.c() - game.a.b;
                    }
                    if (var3_30.e < 0) {
                        var3_30.e = 0;
                    } else if (var3_30.e + game.a.c > var4_111.d()) {
                        var3_30.e = var4_111.d() - game.a.c;
                    }
                    ++this.l;
                }
                var1_5 = y.p.l;
                switch (this.j >> 4 & 15) {
                    case 2: {
                        var1_5.a(this.d, this.e, this.h);
                        break;
                    }
                    case 1: {
                        var1_5.c(this.d, this.e);
                        break;
                    }
                    case 3: {
                        var1_5.d = this.d;
                        var1_5.e = this.e;
                    }
                }
                if (var1_5.e == this.e && var1_5.d == this.d) {
                    if ((this.j & 15) == 2 && this.k == 1 && (var2_88 = var1_5.b(this.i)) != null) {
                        ba.b = 1;
                        ba.c = var2_88;
                    }
                    var3_30 = this;
                    this.q = 1;
                }
                return;
            }
            case 8: {
                var3_31 = this;
                this.q = 1;
                var1_6 = y.p.l.b(this.j);
                if (var1_6 != null) {
                    ba.b = 1;
                    ba.c = var1_6;
                }
                return;
            }
            case 9: {
                if (this.d != -1 && this.d != y.p.l.b) {
                    if (this.e == 0) {
                        y.p.a(this.d, this.f, this.g);
                    } else {
                        y.p.a(this.d, this.h);
                    }
                    var3_32 = this.f();
                    this.f().q = 1;
                } else if (this.e == 0) {
                    bb.a.f.B = this.f << 4;
                    bb.a.f.C = this.g << 4;
                } else {
                    var1_7 = y.p.l.a(this.h);
                    if (var1_7 != null) {
                        bb.a.f.B = var1_7.z() << 4;
                        bb.a.f.C = var1_7.A() << 4;
                    }
                }
                var3_32 = this;
                this.q = 1;
                return;
            }
            case 10: {
                switch (this.l) {
                    case 0: {
                        var1_8 = y.p.l.b(this.h);
                        if (var1_8 == null || var1_8.L == null) {
                            var3_33 = this;
                            this.q = 1;
                            break block0;
                        }
                        this.c = var1_8;
                        var1_8.c(this.i, this.j);
                        if (var1_8.G() == null) {
                            var3_34 = this;
                            this.q = 1;
                            break block0;
                        }
                        if (this.d == 1) {
                            var1_8.G().a(true);
                        } else {
                            var1_8.G().a(false);
                        }
                        ++this.l;
                        if (this.j == -1) {
                            var3_35 = this;
                            this.q = 1;
                            break block0;
                        }
                    }
                    case 1: {
                        var1_9 = (bu)this.c;
                        if (!var1_9.B()) break;
                        var3_36 = this;
                        this.q = 1;
                        ++this.l;
                        if (this.e == 1 || var1_9.G() != null && var1_9.H() == -1) break;
                        var1_9.c(this.g, -1);
                    }
                }
                return;
            }
            case 12: {
                switch (this.d) {
                    case 1: {
                        bb.a.a(this.j, ab.b(this.k));
                        break;
                    }
                    case 2: {
                        bb.a.b(this.j, (byte)this.k);
                    }
                }
                var3_37 = this;
                this.q = 1;
                return;
            }
            case 14: {
                var3_38 = this;
                this.q = 1;
                var1_10 = y.p.l.a(this.h);
                if (var1_10 != null) {
                    var1_10.H = (this.j & 1) != 0;
                    var1_10.W = (this.j >> 1 & 1) != 0;
                    v1 = var1_10.x = (this.j >> 2 & 1) != 0;
                    if (this.o != null && !this.o.equals("") && var1_10.K != null && !var1_10.K.equals(this.o)) {
                        var1_10.C();
                        var1_10.K = this.o;
                    }
                    if (var1_10.H) {
                        if (var1_10.L == null) {
                            var1_10.e();
                            if (var1_10.J) {
                                var1_10.l(0);
                            } else {
                                var1_10.a(false);
                            }
                        }
                    } else if (!var1_10.H) {
                        var1_10.C();
                    }
                    if (this.i != -1) {
                        var1_10.B = this.i << 4;
                        var1_10.h = var1_10.B / 16;
                    }
                    if (this.g != -1) {
                        var1_10.C = this.g << 4;
                        var1_10.i = var1_10.C / 16;
                    }
                    if (this.k != 4) {
                        var1_10.j = this.k;
                    }
                    if (this.f != 2) {
                        var1_10.e = this.f;
                        if (this.f == 1) {
                            var1_10.f = (byte)this.d;
                            var1_10.g = (byte)this.e;
                        }
                    }
                    if ((var2_89 = (byte)(this.j >> 8)) >= 0) {
                        var1_10.y = var2_89;
                        var1_10.d();
                    }
                }
                return;
            }
            case 15: {
                var3_39 = this;
                this.q = 1;
                return;
            }
            case 16: {
                switch (this.l) {
                    case 0: {
                        var2_90 = -1;
                        switch (this.j) {
                            case 0: {
                                var2_90 = bb.a.d(this.k);
                                break;
                            }
                            case 1: {
                                var3_40 = this;
                                this.q = 1;
                            }
                        }
                        v2 = var2_90;
                        var2_90 = this.d;
                        var1_1 = this.f;
                        var5_120 = v2;
                        switch (var1_1) {
                            case 0: {
                                if (var5_120 > var2_90) {
                                    v3 = true;
                                    break;
                                }
                                v3 = false;
                                break;
                            }
                            case 2: {
                                if (var5_120 < var2_90) {
                                    v3 = true;
                                    break;
                                }
                                v3 = false;
                                break;
                            }
                            case 1: {
                                if (var5_120 == var2_90) {
                                    v3 = true;
                                    break;
                                }
                                v3 = false;
                                break;
                            }
                            default: {
                                v3 = var3_41 = false;
                            }
                        }
                        if (!v3) {
                            var3_42 = this;
                            this.q = 1;
                            break block0;
                        }
                        this.l = 1;
                        break block0;
                    }
                    case 1: {
                        var4_112 = this.e(var1_1);
                        if (!var4_112) break;
                        var3_43 = this;
                        this.q = 1;
                    }
                }
                return;
            }
            case 17: {
                this.b(var1_1);
                return;
            }
            case 4: 
            case 18: 
            case 19: 
            case 20: {
                var2_91 = this.e(var1_1);
                if (var2_91) {
                    var3_44 = this;
                    this.q = 1;
                }
                return;
            }
            case 24: {
                var3_45 = this.f();
                this.f().q = 1;
                var3_45 = this;
                this.q = 1;
                return;
            }
            case 26: {
                switch (this.j) {
                    case 1: {
                        new bv(this.o).d();
                        break;
                    }
                    case 0: {
                        new ax(this.o, -1L).d();
                    }
                }
                var3_46 = this;
                this.q = 1;
                return;
            }
            case 28: {
                var3_47 = this;
                this.q = 1;
                var1_11 = this.c(16);
                if (var1_11 != null) {
                    var3_47 = var1_11;
                    var1_11.q = 1;
                    var1_11 = this.c(27);
                    if (var1_11 != null) {
                        var3_47 = var1_11;
                        var1_11.q = 1;
                        break;
                    }
                } else {
                    var1_11 = this.c(76);
                    if (var1_11 != null) {
                        var3_47 = var1_11;
                        var1_11.q = 1;
                    }
                }
                return;
            }
            case 27: {
                var2_92 = this.e(var1_1);
                if (var2_92) {
                    var3_48 = this;
                    this.q = 1;
                }
                return;
            }
            case 31: {
                if (this.l == 0) {
                    var2_93 /* !! */  = ba.a(new short[]{(short)this.d, (short)this.e, (short)this.f}, new byte[]{(byte)(this.d >> 16), (byte)(this.e >> 16), (byte)(this.f >> 16)}, new int[]{70, 70, 70});
                    if (var2_93 /* !! */  == null) {
                        var3_49 = this;
                        this.q = 1;
                        break;
                    }
                    var3_50 /* !! */  = ba.a(new short[]{(short)this.h, (short)this.i, (short)this.j}, new byte[]{(byte)(this.h >> 16), (byte)(this.i >> 16), (byte)(this.j >> 16)}, new int[]{70, 70, 70});
                    var4_113 = (this.g >> 16 & 255 & 1) != 0;
                    var5_121 = (this.g >> 16 & 255 & 2) != 0;
                    var1_1 = (this.g >> 16 & 255 & 4) != 0 ? 1 : 0;
                    var2_93 /* !! */  = new bx(var2_93 /* !! */ , this.o, this.g >> 8 & 255, this.g >>> 24, var4_113, var5_121, var3_50 /* !! */ , this.p, null, (boolean)var1_1);
                    var2_93 /* !! */ .d();
                    if (!var5_121 && var2_93 /* !! */ .f == 2) {
                        new bv("\u51fa\u6765\u6df7\uff0c\u8fdf\u65e9\u8981\u8fd8\u7684\u3002\u795e\u4ed9\u4e5f\u6709\u73a9\u5b8c\u7684\u4e00\u5929\uff0c\u91cd\u65b0\u8bfb\u53d6\u8fdb\u5ea6\u5427\u3002").d();
                        bb.a.u = true;
                        var3_50 /* !! */  = this;
                        this.q = 1;
                        break;
                    }
                    this.k = var2_93 /* !! */ .f == 1 ? 1 : 0;
                    ++this.l;
                    break;
                }
                if (this.a(this.k == 1, var1_1)) {
                    var3_51 = this;
                    this.q = 1;
                }
                return;
            }
            case 29: {
                var3_52 = this;
                this.q = 1;
                return;
            }
            case 32: {
                switch (this.l) {
                    case 0: {
                        var2_94 = this;
                        var3_53 = y.p.l;
                        var4_114 = var3_53.b(var2_94.h);
                        if (var4_114 == null) {
                            var3_53 = var2_94;
                            var2_94.q = 1;
                        } else {
                            var5_122 = var4_114.W != false ? bj.a(var4_114.z(), var4_114.A(), var2_94.i, var2_94.d) : var3_53.b(var4_114.z(), var4_114.A(), var2_94.i, var2_94.d);
                            if (var5_122 == null) {
                                var4_114.B = var2_94.i << 4;
                                var4_114.C = var2_94.d << 4;
                                var4_114.i(var2_94.j);
                                var4_114.a(false);
                                var3_53 = var2_94;
                                var2_94.q = 1;
                            } else {
                                var2_94.c = var4_114;
                                var2_94.m = bb.a(var5_122, var4_114, var2_94.k);
                            }
                        }
                        if (this.a()) break;
                        ++this.l;
                    }
                    case 1: {
                        if (!this.e(var1_1)) break;
                        ((aw)this.c).i(this.j);
                        ((aw)this.c).a(false);
                        var3_53 = this;
                        this.q = 1;
                    }
                }
                return;
            }
            case 34: {
                ba.a(this.j, this.k, ba.F);
                var3_54 = this;
                this.q = 1;
                return;
            }
            case 35: {
                this.i();
                return;
            }
            case 36: {
                bb.a.b(this.h, this.j, this.i);
                var3_55 = this;
                this.q = 1;
                return;
            }
            case 37: {
                if (this.l == 0) {
                    ++this.l;
                    var2_95 = y.p.l.a(this.j, bb.a);
                    if (var2_95 == null) {
                        var3_56 = this;
                        this.q = 1;
                        break;
                    }
                    this.m = new bb[]{var2_95};
                }
                if (this.e(var1_1)) {
                    var3_57 = this;
                    this.q = 1;
                }
                return;
            }
            case 38: {
                if (!bh.b && this.j == 1 && !bh.a(4)) {
                    new ax("\u5b9d\u7bb1\u91cc\u7684\u7269\u54c1\uff0c\u90fd\u662f\u975e\u5e38\u5b9d\u8d35\u7684\uff0c\u5927\u90e8\u5206\u662f\u5546\u5e97\u4e2d\u4e70\u4e0d\u5230\u7684\uff01").d();
                    var3_58 = this;
                    this.q = 1;
                    break;
                }
                var1_12 = new StringBuffer();
                if (this.h == -1) {
                    bb.a.a(this.i);
                    var1_12.append("\u5f97\u5230\u91d1\u94b1" + this.i);
                } else {
                    var2_96 = ba.d(this.h);
                    if (var2_96 == null) {
                        var1_12.append("\u65e0");
                    } else {
                        bb.a.a(var2_96, this.i);
                        var1_12.append("\u5f97\u5230");
                        var1_12.append(var2_96.g);
                        var1_12.append(this.i);
                        var1_12.append("\u4e2a");
                    }
                }
                new ax(var1_12.toString(), 3000L).d();
                var3_59 = this;
                this.q = 1;
                return;
            }
            case 39: {
                if (this.l == 0) {
                    var1_13 = new aw(this.o);
                    var1_13.e();
                    var1_13.e();
                    var1_13.c(this.j, this.k);
                    if (var1_13.G() == null) {
                        var3_60 = this;
                        this.q = 1;
                        break;
                    }
                    this.c = var1_13;
                    bb.a.m.addElement(var1_13);
                    var1_13.H = true;
                    if (this.f == 0) {
                        var2_97 = y.p.l;
                        if (var2_97 == null) {
                            var3_61 = this;
                            this.q = 1;
                            break;
                        }
                        var1_13.B = this.i - var2_97.d;
                        var1_13.C = this.d - var2_97.e;
                    } else if (this.f == 1) {
                        var1_13.B = this.i;
                        var1_13.C = this.d;
                    }
                    ++this.l;
                    break;
                }
                var1_14 = (aw)this.c;
                var1_14.f();
                if (var1_14.B()) {
                    var3_62 = this;
                    this.q = 1;
                    bb.a.m.removeElement(var1_14);
                    this.c = null;
                }
                return;
            }
            case 40: {
                var3_63 = this;
                this.q = 1;
                var1_15 = new bg(bb.t, 4, 1, true);
                var1_15.d();
                if (var1_15.h() == 0) {
                    var2_98 = var1_15.i();
                    if (var2_98.equals("\u8d2d\u4e70")) {
                        if (this.c != null) {
                            var3_63 = new aa((int[])this.c);
                            new aa((int[])this.c).a = false;
                            var4_115 = new q((bn)var3_63, game.a.f, game.a.g, game.a.h, game.a.i);
                            var4_115.d();
                            break;
                        }
                    } else if (var2_98.equals("\u5356\u51fa")) {
                        var3_63 = new o();
                        var4_116 = new q((bn)var3_63, game.a.f, game.a.g, game.a.h, game.a.i);
                        var4_116.d();
                    }
                }
                return;
            }
            case 41: {
                var3_64 = this;
                this.q = 1;
                return;
            }
            case 42: {
                this.h();
                return;
            }
            case 43: {
                if (this.l == 0) {
                    this.d = bb.a.b(this.h, this.i);
                    ++this.l;
                }
                if (this.a(this.d == 0, var1_1)) {
                    var3_65 = this;
                    this.q = 1;
                }
                return;
            }
            case 46: {
                bb.a.u = true;
                var3_66 = this;
                this.q = 1;
                return;
            }
            case 48: {
                var3_67 = this;
                this.q = 1;
                if (bg.a(this.o + "\uff0c \u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + bb.a.t + "\uff0c\u662f\u5426\u4e0a\u4f20\u6210\u5c31?", false)) {
                    bk.a(GameMIDlet.a, game.a.a, this.p, "8401", String.valueOf(bb.a.t), this.o);
                }
                return;
            }
            case 50: {
                var3_68 = this;
                this.q = 1;
                return;
            }
            case 51: {
                var3_69 = this;
                this.q = 1;
                ba.d = true;
                return;
            }
            case 52: {
                var3_70 = this;
                this.q = 1;
                ba.d = false;
                return;
            }
            case 53: {
                if (this.l >= this.h) {
                    var3_71 = this;
                    this.q = 1;
                    break;
                }
                ++this.l;
                return;
            }
            case 54: {
                var1_16 = y.p.l.b(this.j);
                if (this.l == 0) {
                    if (this.f <= 0) {
                        var3_72 = this;
                        this.q = 1;
                        break;
                    }
                    if (var1_16 == null) {
                        var3_73 = this;
                        this.q = 1;
                        break;
                    }
                    this.d = this.f << 2;
                    this.i = 0;
                }
                if (this.i <= 0) {
                    var2_99 = am.b(var1_16.x(), this.k);
                    var1_16.i(var2_99);
                    var1_16.a(false);
                    this.i = this.h;
                    ++this.l;
                } else {
                    --this.i;
                }
                if (this.l >= this.d) {
                    var3_74 = this;
                    this.q = 1;
                }
                return;
            }
            case 55: {
                var3_75 = this;
                this.q = 1;
                if (bb.a.l != null) {
                    bb.a.l.h = 2;
                    bb.a.l.i = this.j;
                    bb.a.l.j = this.k;
                    bb.a.l.k = this.d;
                }
                return;
            }
            case 56: {
                var3_76 = this;
                this.q = 1;
                if (bb.a.l != null) {
                    bb.a.l.h = 0;
                }
                return;
            }
            case 57: {
                var3_77 = this;
                this.q = 1;
                if (bb.a.l != null) {
                    bb.a.l.h = 1;
                    bb.a.l.i = this.j;
                    bb.a.l.j = this.k;
                    bb.a.l.k = this.f;
                }
                return;
            }
            case 58: {
                var3_78 = this;
                this.q = 1;
                if (bb.a.l != null) {
                    bb.a.l.h = 0;
                    game.a.j.translate(-game.a.j.getTranslateX(), -game.a.j.getTranslateY());
                }
                return;
            }
            case 60: {
                var1_17 = y.p.l.b(this.j);
                if (this.l == 0) {
                    var1_17 = y.p.l.b(this.j);
                    if (var1_17 == null) {
                        var3_79 = this;
                        this.q = 1;
                        break;
                    }
                    this.d = var1_17.M;
                    ++this.l;
                    this.h = 0;
                    this.i = 0;
                }
                if (this.i < this.k) {
                    ++this.h;
                    if (this.h >= this.f) {
                        this.h = 0;
                        if (var1_17.G() == null) {
                            var1_17.l(this.d);
                        } else {
                            var1_17.l(-1);
                        }
                        ++this.i;
                        break;
                    }
                } else {
                    var1_17.l(this.d);
                    this.d();
                }
                return;
            }
            case 61: {
                this.d();
                return;
            }
            case 62: {
                switch (this.d) {
                    case 1: {
                        var1_18 = x.b(this.p);
                        var2_100 = null;
                        if (var1_18 != null && (var2_100 = var1_18.a(this.e, false)) != null) {
                            var2_100.b(this.f);
                        }
                        new bz(this.o, var2_100).d();
                        break;
                    }
                    case 0: {
                        var3_80 = ab.b("/" + this.p + ".png");
                        new bz(this.o, var3_80).d();
                    }
                }
                this.d();
                return;
            }
            case 63: {
                this.d();
                return;
            }
            case 64: {
                if (this.l == 0) {
                    var2_101 = y.p.l;
                    var3_81 = var2_101.b(this.j);
                    var4_117 = var2_101.b(this.k);
                    if (var3_81 == null || var4_117 == null) {
                        this.d();
                        break;
                    }
                    this.c = var3_81;
                    var5_123 = var4_117.z();
                    var1_1 = var4_117.A();
                    switch (this.i) {
                        case 2: {
                            var1_1 += this.d;
                            break;
                        }
                        case 3: {
                            var1_1 -= this.d;
                            break;
                        }
                        case 1: {
                            var5_123 -= this.d;
                            break;
                        }
                        case 0: {
                            var5_123 += this.d;
                        }
                    }
                    var2_101 = var3_81.W != false ? (Object)bj.a(var3_81.z(), var3_81.A(), var5_123, var1_1) : (Object)var2_101.b(var3_81.z(), var3_81.A(), var5_123, var1_1);
                    if (var2_101 == null) {
                        var3_81.B = var5_123 << 4;
                        var3_81.C = var1_1 << 4;
                        var3_81.i(this.f);
                        var3_81.a(false);
                        if (this.g == 1) {
                            var3_81.H = false;
                            if (var3_81.A == 1) {
                                ((w)var3_81).W = true;
                                ((w)var3_81).x = false;
                            }
                        }
                        this.d();
                        break;
                    }
                    this.m = bb.a((byte[])var2_101, var3_81, this.h);
                    ++this.l;
                    break;
                }
                if (this.e(var1_1)) {
                    var2_102 = (aw)this.c;
                    var2_102.i(this.f);
                    var2_102.a(false);
                    if (this.g == 1) {
                        var2_102.H = false;
                        if (var2_102.A == 1) {
                            ((w)var2_102).W = true;
                            ((w)var2_102).x = false;
                        }
                    }
                    this.d();
                }
                return;
            }
            case 65: {
                if (this.l == 0) {
                    var1_19 = y.p.l.b(this.j);
                    if (var1_19 == null) {
                        this.d();
                        break;
                    }
                    var2_103 = new aw("a_r128");
                    if (var2_103.L == null) {
                        this.d();
                        break;
                    }
                    bb.a.m.addElement(var2_103);
                    this.c = var2_103;
                    var2_103.c(this.k, 0);
                    var2_103.B = var1_19.B - y.p.l.d + 8 + y.p.l.f;
                    var2_103.C = var1_19.C - 32 - y.p.l.e + y.p.l.g;
                    ++this.l;
                }
                var1_20 = (aw)this.c;
                var1_20.f();
                if (var1_20.B()) {
                    this.d();
                    bb.a.m.removeElement(this.c);
                    this.c = null;
                }
                return;
            }
            case 66: {
                this.d();
                return;
            }
            case 68: {
                this.d();
                new ax("\u4f60\u7684\u6210\u5c31\u503c\u8fbe\u5230\u4e86:" + bb.a.t, 3000L).d();
                return;
            }
            case 67: {
                bb.a.t = (short)ab.c(bb.a.t, this.h, 1000, 0);
                this.d();
                return;
            }
            case 69: {
                this.d();
                var1_1 = bb.a.b(this.h, -this.i);
                if (var1_1 < 0) {
                    new ax(y.c(var1_1), 2000L).d();
                    break;
                }
                var1_1 = bb.a.b(this.d, this.g);
                if (var1_1 < 0) {
                    new ax(y.c(var1_1), 2000L).d();
                    break;
                }
                bb.a.d(this.h, this.i);
                bb.a.c(this.d, this.g);
                return;
            }
            case 70: {
                this.d();
                var1_21 = new bg(bb.s, 4, 1, true);
                var1_21.d();
                if (var1_21.h() == 0 && (var2_104 = var1_21.i()).equals("\u4fdd\u5b58")) {
                    ba.a(bb.a);
                    new ax("\u5b58\u6863\u6210\u529f", 2000L).d();
                }
                return;
            }
            case 71: {
                this.d();
                return;
            }
            case 49: {
                if (this.l == 0) {
                    if (bh.b(this.j) || bh.a(this.o, this.j)) {
                        this.e = 1;
                    }
                    this.l = 1;
                }
                if (this.a(this.e == 1, var1_1)) {
                    this.d();
                }
                return;
            }
            case 72: {
                if (this.l == 0) {
                    this.e = ab.c(100) <= this.d ? 1 : 0;
                    this.l = 1;
                }
                if (this.a(this.e == 1, var1_1)) {
                    this.d();
                }
                return;
            }
            case 73: {
                this.d();
                return;
            }
            case 74: {
                this.d();
                return;
            }
            case 75: {
                y.p.s = (byte)(y.p.s + 1);
                this.d();
                return;
            }
            case 76: {
                var2_105 = this.e(var1_1);
                if (var2_105 && !this.a()) {
                    this.e();
                }
                return;
            }
            case 77: {
                if (this.l == 0) {
                    switch (this.d) {
                        case 1: {
                            this.h = this.f < 0 ? this.g() : y.p.e(this.e, this.g);
                        }
                    }
                    ++this.l;
                }
                if (var2_106 = this.a(this.h == 0, var1_1)) {
                    this.d();
                }
                return;
            }
            case 81: {
                if (this.l == 0) {
                    switch (this.d) {
                        case 1: {
                            this.h = bb.a(this.e, this.g, this.f) != false ? 0 : 1;
                        }
                    }
                    ++this.l;
                }
                if (var2_107 = this.a(this.h == 0, var1_1)) {
                    this.d();
                }
                return;
            }
            case 78: {
                this.d();
                var1_22 = new s();
                new s().a = this.d;
                var1_22.b = this.o;
                var1_22.c = this.p;
                var1_22.d = this.e == 1;
                bb.a.a(var1_22);
                new ax("\u589e\u52a0\u65b0\u4efb\u52a1:\n#00cc33" + var1_22.b + "#").d();
                return;
            }
            case 79: {
                this.d();
                var1_23 = bb.a.g(this.d);
                if (var1_23 != null) {
                    new ax("\u4efb\u52a1:#00cc33" + var1_23.b + "#\u5b8c\u6210").d();
                }
                return;
            }
            case 80: {
                switch (this.d) {
                    case 1: {
                        bb.a.i();
                        break;
                    }
                    case 2: {
                        var3_82 = this;
                        var4_118 = bb.c();
                        var5_124 = (String[])var4_118[0];
                        var1_24 = (short[][])var4_118[1];
                        var2_108 = 0;
                        if (bb.a.l != null) {
                            for (var3_83 = 0; var3_83 < var1_24.length; ++var3_83) {
                                if (var1_24[var3_83][0] != bb.a.l.b) continue;
                                var2_108 = var3_83;
                            }
                        }
                        var3_85 = var2_108;
                        bb.a.l.l();
                        bb.a.l.k();
                        System.gc();
                        ab.a(100L);
                        var4_118 = ab.b("worldmap.png");
                        var6_125 = ab.b("/redball.png");
                        var7_126 = ab.b("/greenball.png");
                        var8_127 = ab.b("/maphead.png");
                        for (var9_128 = 0; var9_128 < var1_24.length; ++var9_128) {
                            v4 = var1_24[var9_128];
                            v4[3] = (short)(v4[3] + (game.a.b - var4_118.getWidth()) / 2);
                            v5 = var1_24[var9_128];
                            v5[4] = (short)(v5[4] + (game.a.c - var4_118.getHeight()) / 2);
                        }
                        var9_128 = ab.b << 1;
                        var10_129 = game.a.j;
                        block146: while (true) {
                            var11_130 = game.a.a();
                            switch (var11_130) {
                                case -7: {
                                    System.gc();
                                    ab.a(100L);
                                    bb.a.l.h();
                                    bb.a.l.i();
                                    break block146;
                                }
                                case 50: 
                                case 52: {
                                    var3_85 = (var3_85 - 1 + var1_24.length) % var1_24.length;
                                    ** GOTO lbl888
                                }
                                case 54: 
                                case 56: {
                                    var3_85 = (var3_85 + 1 + var1_24.length) % var1_24.length;
                                    ** GOTO lbl888
                                }
                                case 53: {
                                    if (!bb.a.j(var3_85)) {
                                        var13_133 = var9_128 + 5;
                                        var12_132 = var5_124[var3_85] + "\u672a\u5f00\u542f!";
                                        var11_131 = var10_129;
                                        if (var12_132 != null) {
                                            var14_134 = ab.f(var12_132);
                                            ax.a(var11_131, game.a.d - var14_134 / 2 - ba.t.getWidth() - 4, var13_133, var14_134 + ba.t.getWidth() + ba.w.getWidth() + 8, ab.b + (ba.t.getHeight() << 1), 15916477);
                                            ab.a(var11_131, 0, 0xFFFF00, var12_132, game.a.d, var13_133 + ba.t.getHeight(), 17);
                                        }
                                        game.a.a.flushGraphics();
                                        ab.a(1000L);
                                    } else {
                                        System.gc();
                                        ab.a(100L);
                                        bb.a.l.h();
                                        bb.a.l.i();
                                        if (var3_85 == var2_108) break block146;
                                        y.p.a(var1_24[var3_85][0], (int)var1_24[var3_85][1], (int)var1_24[var3_85][2]);
                                        break block146;
                                    }
                                }
lbl888:
                                // 4 sources

                                default: {
                                    game.a.a(var10_129, 0);
                                    var10_129.drawImage((Image)var4_118, game.a.d, game.a.e, 3);
                                    for (var11_130 = 0; var11_130 < var1_24.length; ++var11_130) {
                                        if (var11_130 == var2_108) {
                                            var10_129.drawImage(var7_126, var1_24[var11_130][3], var1_24[var11_130][4], 3);
                                            continue;
                                        }
                                        var10_129.drawImage(var6_125, var1_24[var11_130][3], var1_24[var11_130][4], 3);
                                    }
                                    var10_129.drawImage(var8_127, var1_24[var3_85][3], var1_24[var3_85][4], 3);
                                    var10_129.setColor(2954256);
                                    var10_129.fillRect(0, 0, game.a.b, var9_128);
                                    var10_129.setColor(11505241);
                                    var10_129.drawString(var5_124[var3_85], game.a.d, (var9_128 - ab.b) / 2, 17);
                                    ag.a(var10_129, ag.o, 0, 0, game.a.b, var9_128);
                                    ag.a(var10_129, ag.o, 0, var9_128, game.a.b, game.a.c - var9_128);
                                    var10_129.drawImage(ba.k, game.a.b, game.a.c, 40);
                                    game.a.a.flushGraphics();
                                    ab.a(30L);
                                    continue block146;
                                }
                            }
                            break;
                        }
                        this.f().d();
                        break;
                    }
                    case 3: {
                        bb.a.a(1, true);
                        new ax("\u4e00\u661f\u5408\u6210\u914d\u65b9\u5f00\u542f\uff01").d();
                        break;
                    }
                    case 4: {
                        bb.a.a(2, true);
                        new ax("\u4e8c\u661f\u5408\u6210\u914d\u65b9\u5f00\u542f\uff01").d();
                        break;
                    }
                    case 5: {
                        bb.a.a(3, true);
                        new ax("\u4e09\u661f\u5408\u6210\u914d\u65b9\u5f00\u542f\uff01").d();
                        break;
                    }
                    case 6: {
                        var1_25 = new bt();
                        var2_109 = new q(var1_25);
                        var2_109.d();
                        break;
                    }
                    case 7: {
                        bb.a.b(0, true);
                        break;
                    }
                    case 12: {
                        bb.a.b(0, false);
                        break;
                    }
                    case 8: {
                        bb.a.b(1, true);
                        break;
                    }
                    case 13: {
                        bb.a.b(1, false);
                        break;
                    }
                    case 9: {
                        bb.a.b(2, true);
                        break;
                    }
                    case 14: {
                        bb.a.b(2, false);
                        break;
                    }
                    case 10: {
                        bb.a.b(3, true);
                        break;
                    }
                    case 15: {
                        bb.a.b(3, false);
                        break;
                    }
                    case 11: {
                        bb.a.b(4, true);
                        break;
                    }
                    case 16: {
                        bb.a.b(4, false);
                        break;
                    }
                    case 17: {
                        bb.a.c(bb.a.l.b, bb.a.f.z(), bb.a.f.A());
                        break;
                    }
                    case 18: {
                        this.b();
                        break;
                    }
                    case 19: {
                        ba.a(bb.a);
                        new ax("\u5b58\u6863\u6210\u529f", 2000L).d();
                    }
                }
                if (this.d != 18) {
                    this.d();
                }
                return;
            }
            default: {
                this.d();
            }
        }
    }

    private static boolean a(int n2, int n3, int n4) {
        if (n4 > 0) {
            return bb.a.i.length < 6;
        }
        if (n4 < 0) {
            if (bb.a.i == null) {
                return false;
            }
            for (int i2 = 0; i2 < bb.a.i.length; ++i2) {
                ak ak2 = bb.a.i[i2];
                if (ak2.z != n2 || ak2.j() < n3) continue;
                return true;
            }
            return false;
        }
        return true;
    }

    private int g() {
        int n2;
        a a2 = new a(bb.a.i);
        q q2 = new q(a2);
        new q(a2).f = ab.b("/bg_menu.png");
        q2.a();
        block4: while (true) {
            int n3 = game.a.a();
            switch (n3) {
                case -7: {
                    n2 = -1;
                    break block4;
                }
                case 53: {
                    ak ak2 = a2.b();
                    if (ak2 == null) break;
                    if (ak2.z == this.e) {
                        a.b(ak2);
                        n2 = 0;
                        break block4;
                    }
                    n2 = -1;
                    break block4;
                }
                default: {
                    q2.a(n3, n3);
                }
            }
            q2.a(game.a.j);
            game.a.a.flushGraphics();
            ab.a(30L);
        }
        q2.b();
        return n2;
    }

    private void b(int n2) {
        switch (this.l) {
            case 0: {
                int n3;
                if (this.m == null || this.m.length == 0) {
                    bb bb2 = this;
                    this.q = 1;
                    return;
                }
                for (n3 = 0; n3 < this.m.length; ++n3) {
                    this.m[n3].a(n2);
                }
                for (n3 = 0; n3 < this.m.length; ++n3) {
                    if (this.m[n3].a()) continue;
                    return;
                }
                bb bb3 = this;
                this.q = 1;
                ++this.l;
            }
        }
    }

    private boolean a(boolean bl2, int n2) {
        if (this.m == null) {
            return true;
        }
        for (int i2 = 0; i2 < this.m.length; ++i2) {
            if (this.m[i2].b == 19 && bl2) {
                this.m[i2].a(n2);
                return this.m[i2].a();
            }
            if (this.m[i2].b != 20 || bl2) continue;
            this.m[i2].a(n2);
            return this.m[i2].a();
        }
        return true;
    }

    private void h() {
        bb bb2 = aw2;
        ((bb)((Object)aw2)).q = 1;
        boolean bl2 = bb.a.h = ((bb)((Object)aw2)).j == 1;
        if (bb.a.h && bb.a.g != null) {
            for (int i2 = bb.a.g.length - 1; i2 >= 0; --i2) {
                aw aw2 = bb.a.g[i2];
                bb.a.g[i2].B = bb.a.f.B;
                aw2.C = bb.a.f.C;
                aw2.i(bb.a.f.x());
                aw2.a(false);
            }
        }
    }

    private void i() {
        bu[] buArray = this;
        this.q = 1;
        switch (this.k) {
            case 0: {
                buArray = ba.a();
                for (int i2 = 0; i2 < buArray.length; ++i2) {
                    if (buArray[i2].z != this.j) continue;
                    a.a(buArray[i2]);
                    return;
                }
                break;
            }
            case 1: {
                a.h(this.j);
            }
        }
    }

    private bb c(int n2) {
        bb bb2 = bb2.r;
        while (bb2 != null) {
            if (bb2.b == n2) {
                return bb2;
            }
            bb2 = bb2.r;
        }
        return null;
    }

    private void d(int n2) {
        switch (this.l) {
            case 0: {
                int n3;
                if (this.m == null || this.m.length <= 0) {
                    v0.q = 1;
                    return;
                }
                Object object = new String[this.m.length];
                for (int i2 = 0; i2 < this.m.length; ++i2) {
                    bb bb2 = this.m[i2];
                    object[i2] = bb2.o;
                }
                bg bg2 = new bg(this.o, (String[])object, 4, 0, false);
                bg2.d();
                int n4 = n3 = bg2.j();
                object = this;
                if (object.m != null && object.m.length > 0 && n4 >= 0 && n4 < object.m.length) {
                    bb bb3 = object.m[n4];
                    object.c = bb3.m;
                }
                ++this.l;
                if (this.c != null) break;
                v1.q = 1;
                return;
            }
            case 1: {
                bb[] bbArray = (bb[])this.c;
                if (this.n < 0 || this.n >= bbArray.length) {
                    v2.q = 1;
                    return;
                }
                bb bb4 = bbArray[this.n];
                if (bb4 == null) {
                    ++this.n;
                    return;
                }
                bb4.a(n2);
                if (!bb4.a()) break;
                ++this.n;
                if (this.n < bbArray.length) break;
                v3.q = 1;
            }
        }
    }

    private boolean e(int n2) {
        if (this.m == null || this.m.length == 0 || this.n >= this.m.length) {
            return true;
        }
        bb bb2 = this.m[this.n];
        if (bb2 == null) {
            ++this.n;
            return false;
        }
        bb2.a(n2);
        if (bb2.a()) {
            ++this.n;
            if (this.n >= this.m.length) {
                return true;
            }
        }
        return false;
    }

    static {
        String[] stringArray = new String[]{"\u5f00\u542f", "\u4e0d\u7528\u4e86"};
    }
}

