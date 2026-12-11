/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class ba {
    public static al a = al.a("/ref.dat");
    public static int b = 2;
    public static am c = null;
    public static boolean d = false;
    public static Image e = null;
    public static int f = 0;
    public static Image g = null;
    public static int h = 0;
    public static Image i = null;
    public static Image j = null;
    public static Image k = null;
    public static Image l = null;
    public static Image m = null;
    public static Image n = null;
    public static Image o = null;
    public static Image p = null;
    public static Image q = null;
    public static Image r = null;
    public static Image s = null;
    public static Image t = null;
    public static Image u = null;
    public static Image v = null;
    public static Image w = null;
    public static Image x = null;
    public static Image y = null;
    public static Image z = null;
    public static Image A = null;
    public static aw B = null;
    private static bp G = new bp();
    private static bl[] H = null;
    private static short[] I = null;
    private static int[] J = null;
    private static byte[] K = null;
    private static Player L = null;
    public static int C = -1;
    public static g[] D = null;
    public static final int[] E = new int[]{0, 25, 50, 75, 100};
    public static int F = 0;
    private static Vector M = new Vector();

    public static void a(x x2) {
        if (x2 == null || G.b(x2)) {
            return;
        }
        G.a(x2);
    }

    public static e a(String string) {
        Object object;
        int n2;
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        for (n2 = 0; n2 < G.a(); ++n2) {
            object = (x)G.a(n2);
            if ((object = ((x)object).a(string)) == null) continue;
            return object;
        }
        for (n2 = 0; n2 < M.size(); ++n2) {
            object = (x)M.elementAt(n2);
            if ((object = ((x)object).a(string)) == null) continue;
            return object;
        }
        if (y.p == null) {
            return null;
        }
        Object object2 = y.p.f;
        object = string;
        if ((object2 == null || object == null || ((String)object).trim().length() == 0 ? null : (object = (object2 = ((aw)object2).L) != null && (object = ((x)object2).a((String)object)) != null ? object : null)) != null) {
            return object;
        }
        object = ba.a(string, y.p.g);
        if (object != null) {
            return object;
        }
        if (y.p.l != null && (object = ba.a(string, y.p.l.a)) != null) {
            return object;
        }
        return null;
    }

    private static e a(String string, aw[] awArray) {
        if (awArray == null || string == null || string.trim().length() == 0) {
            return null;
        }
        for (int i2 = awArray.length - 1; i2 >= 0; --i2) {
            Object object = awArray[i2].L;
            if (object == null || (object = ((x)object).a(string)) == null) continue;
            return object;
        }
        return null;
    }

    public static x b(String string) {
        Object object;
        int n2;
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        for (n2 = 0; n2 < G.a(); ++n2) {
            object = (x)G.a(n2);
            if (object == null || !((x)object).a().equals(string)) continue;
            return object;
        }
        for (n2 = 0; n2 < M.size(); ++n2) {
            object = (x)M.elementAt(n2);
            if (object == null || !((x)object).a().equals(string)) continue;
            return object;
        }
        if (y.p == null) {
            return null;
        }
        Object object2 = y.p.f;
        object = string;
        if ((object == null || ((String)object).trim().length() == 0 || object2 == null ? null : (object = (object2 = ((aw)object2).L) != null && ((x)object2).a().equals(object) ? object2 : null)) != null) {
            return object;
        }
        object = ba.b(string, y.p.g);
        if (object != null) {
            return object;
        }
        if (y.p.l != null && (object = ba.b(string, y.p.l.a)) != null) {
            return object;
        }
        return null;
    }

    private static x b(String string, aw[] awArray) {
        if (string == null || string.trim().length() == 0 || awArray == null) {
            return null;
        }
        for (int i2 = awArray.length - 1; i2 >= 0; --i2) {
            x x2 = awArray[i2].L;
            if (x2 == null || !x2.a().equals(string)) continue;
            return x2;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static bu[] a() {
        bu[] buArray;
        DataInputStream dataInputStream;
        InputStream inputStream;
        block8: {
            block7: {
                inputStream = null;
                dataInputStream = null;
                try {
                    inputStream = "".getClass().getResourceAsStream("/c.dat");
                    if (inputStream == null) {
                        ab.a(null);
                        break block7;
                    }
                    dataInputStream = new DataInputStream(inputStream);
                    byte by2 = dataInputStream.readByte();
                    buArray = ba.a(dataInputStream, (int)by2);
                    ab.a(dataInputStream);
                    break block8;
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                    return null;
                }
            }
            ab.a(inputStream);
            return null;
        }
        ab.a(inputStream);
        return buArray;
        finally {
            ab.a(dataInputStream);
            ab.a(inputStream);
        }
    }

    private static bu[] a(DataInputStream dataInputStream, int n2) {
        bu[] buArray = new bu[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            bu bu2 = new bu();
            bu2.a(dataInputStream);
            buArray[i2] = bu2;
        }
        return buArray;
    }

    private static bl a(int n2, byte by2) {
        bl bl2 = ba.d(n2);
        if (bl2 == null || bl2.f != by2) {
            return null;
        }
        return bl2;
    }

    public static az a(int n2) {
        bl bl2 = ba.a(n2, (byte)6);
        if (bl2 != null) {
            return (az)bl2;
        }
        return null;
    }

    public static v b(int n2) {
        bl bl2 = ba.a(n2, (byte)5);
        if (bl2 != null) {
            return (v)bl2;
        }
        return null;
    }

    public static by c(int n2) {
        bl bl2 = ba.a(n2, (byte)3);
        if (bl2 == null) {
            return null;
        }
        return (by)bl2;
    }

    public static bl d(int n2) {
        Object object;
        Object object2;
        block7: {
            int n3 = n2;
            object2 = H;
            if (H != null) {
                int n4 = 0;
                int n5 = ((bl[])object2).length - 1;
                while (n4 <= n5) {
                    int n6 = (n4 + n5) / 2;
                    bl bl2 = object2[n6];
                    if (bl2.e == n3) {
                        object = object2[n6];
                        break block7;
                    }
                    bl2 = object2[n6];
                    if (bl2.e < n3) {
                        n4 = n6 + 1;
                        continue;
                    }
                    n5 = n6 - 1;
                }
            }
            object = object2 = null;
        }
        if (object == null) {
            if ((n2 = ab.a(I, n2)) < 0) {
                object2 = null;
            } else {
                n2 = J[n2];
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(K, n2, K.length - n2);
                object2 = new DataInputStream(byteArrayInputStream);
                bl bl3 = ba.a((DataInputStream)object2);
                ab.a(byteArrayInputStream);
                ab.a((InputStream)object2);
                H = ba.a(H, bl3);
                object2 = bl3;
            }
        }
        return object2;
    }

    private static bl a(DataInputStream object) {
        if (object == null) {
            return null;
        }
        try {
            return bl.b((DataInputStream)object);
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return null;
        }
    }

    private static bl[] a(bl[] blArray, bl bl2) {
        bl[] blArray2;
        if (bl2 == null) {
            return blArray;
        }
        if (blArray == null) {
            bl[] blArray3 = new bl[1];
            blArray2 = blArray3;
            blArray3[0] = bl2;
        } else {
            int n2;
            blArray2 = new bl[blArray.length + 1];
            for (n2 = 0; n2 < blArray.length; ++n2) {
                bl bl3 = blArray[n2];
                bl bl4 = bl3;
                bl4 = bl2;
                if (bl3.e >= bl4.e) break;
                blArray2[n2] = blArray[n2];
            }
            blArray2[n2] = bl2;
            ++n2;
            while (n2 < blArray2.length) {
                blArray2[n2] = blArray[n2 - 1];
                ++n2;
            }
        }
        return blArray2;
    }

    private static void g() {
        if (L == null) {
            return;
        }
        try {
            L.stop();
            L.deallocate();
            L.close();
            L = null;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(int n2, int n3, int n4) {
        InputStream inputStream = null;
        try {
            block11: {
                block10: {
                    block9: {
                        n4 = E[n4];
                        if (n2 < 0) {
                            ba.g();
                            ab.a(null);
                            return;
                        }
                        if (n4 <= 0) break block9;
                        if (n2 == C && L != null) break block10;
                        if (L != null) {
                            ba.g();
                        }
                        if ((inputStream = "".getClass().getResourceAsStream("/" + n2 + ".mid")) == null) break block11;
                        L = Manager.createPlayer(inputStream, "audio/midi");
                        L.prefetch();
                        L.setLoopCount(n3);
                        VolumeControl volumeControl = (VolumeControl)L.getControl("VolumeControl");
                        volumeControl.setLevel(n4);
                        L.start();
                        break block10;
                    }
                    ba.g();
                }
                C = n2;
                return;
            }
            ab.a(inputStream);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
        finally {
            ab.a(inputStream);
        }
    }

    public static void e(int n2) {
        int n3 = E[n2];
        if (L != null) {
            if (n3 <= 0) {
                ba.g();
                return;
            }
            VolumeControl volumeControl = (VolumeControl)L.getControl("VolumeControl");
            volumeControl.setLevel(n3);
            return;
        }
        if (L == null) {
            ba.a(C, -1, n2);
        }
    }

    public static void b() {
        InputStream inputStream = "".getClass().getResourceAsStream("/i.dat");
        if (inputStream == null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            int n2;
            int n3 = dataInputStream.readInt();
            if (n3 <= 0) {
                return;
            }
            I = new short[n3];
            J = new int[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                ba.I[n2] = dataInputStream.readShort();
                ba.J[n2] = dataInputStream.readInt();
            }
            n2 = dataInputStream.readInt();
            K = new byte[n2];
            dataInputStream.read(K);
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        finally {
            ab.a(inputStream);
            ab.a(dataInputStream);
        }
    }

    public static ak[] a(short[] sArray, byte[] byArray, int[] nArray) {
        if (sArray == null || sArray.length <= 0 || byArray == null || byArray.length != sArray.length) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = 0; i2 < sArray.length; ++i2) {
            int n2 = nArray[i2];
            byte by2 = byArray[i2];
            short s2 = sArray[i2];
            Object object = ba.f(s2);
            object = object != null ? ((g)object).a(by2, n2) : null;
            if (object == null) continue;
            vector.addElement(object);
        }
        if (vector.size() == 0) {
            return null;
        }
        ak[] akArray = new ak[vector.size()];
        for (int i3 = 0; i3 < akArray.length; ++i3) {
            akArray[i3] = (ak)vector.elementAt(i3);
        }
        return akArray;
    }

    public static ak[] a(g[] gArray, byte[] byArray) {
        if (gArray == null || gArray.length <= 0 || byArray == null || byArray.length != gArray.length) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = 0; i2 < gArray.length; ++i2) {
            Object object = gArray[i2];
            if (object == null || (object = ((g)object).a(byArray[i2])) == null) continue;
            vector.addElement(object);
        }
        if (vector.size() == 0) {
            return null;
        }
        ak[] akArray = new ak[vector.size()];
        for (int i3 = 0; i3 < akArray.length; ++i3) {
            akArray[i3] = (ak)vector.elementAt(i3);
        }
        return akArray;
    }

    public static g f(int n2) {
        g g2;
        g[] gArray = D;
        if (gArray != null) {
            for (int i2 = 0; i2 < gArray.length; ++i2) {
                if (gArray[i2].a != n2) continue;
                g2 = gArray[i2];
                break;
            }
        } else {
            g2 = null;
        }
        g g3 = g2;
        return g2;
    }

    public static g[] c() {
        g[] gArray;
        DataInputStream dataInputStream;
        InputStream inputStream;
        block7: {
            inputStream = null;
            dataInputStream = null;
            inputStream = "".getClass().getResourceAsStream("/monster.dat");
            if (inputStream != null) break block7;
            ab.a(inputStream);
            ab.a(null);
            return null;
        }
        try {
            dataInputStream = new DataInputStream(inputStream);
            int n2 = dataInputStream.readShort();
            for (int i2 = 0; i2 < n2; ++i2) {
                dataInputStream.readShort();
                dataInputStream.readInt();
            }
            dataInputStream.readInt();
            g[] gArray2 = new g[n2];
            for (int i3 = 0; i3 < n2; ++i3) {
                gArray2[i3] = g.a(dataInputStream);
            }
            gArray = gArray2;
        }
        catch (Exception exception) {
            try {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
            catch (Throwable throwable) {
                ab.a(inputStream);
                ab.a(dataInputStream);
                throw throwable;
            }
            ab.a(inputStream);
            ab.a(dataInputStream);
            return null;
        }
        ab.a(inputStream);
        ab.a(dataInputStream);
        return gArray;
    }

    public static void a(y object) {
        if (object == null) {
            return;
        }
        ((y)object).h();
        object = ((y)object).j();
        ab.a("SangoMonster", ((bo)object).a());
    }

    public static bo d() {
        Object object = ab.e("SangoMonster");
        if (object == null) {
            return null;
        }
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        bo bo2 = bo.a(dataInputStream);
        ab.a((InputStream)object);
        ab.a(dataInputStream);
        return bo2;
    }

    public static void b(x x2) {
        if (x2 != null && !M.contains(x2)) {
            M.addElement(x2);
        }
    }

    public static void e() {
        M.removeAllElements();
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (j == null) {
            return;
        }
        n2 = n2 / 10 * j.getWidth() / 3;
        int n6 = j.getWidth() / 3;
        int n7 = j.getHeight();
        graphics.drawRegion(j, n2, 0, n6, n7, 0, n3, n4, n5);
    }

    public static ak a(ak object, ak ak2) {
        if (object == null || ak2 == null) {
            return null;
        }
        Object object2 = ba.f();
        if (object2 == null) {
            return null;
        }
        for (int i2 = 0; i2 < ((ad[][])object2).length; ++i2) {
            if (!y.p.i(i2 + 1)) continue;
            for (int i3 = 0; i3 < object2[i2].length; ++i3) {
                int n2;
                ad ad2 = object2[i2][i3];
                if ((((am)object).z != ad2.a || ak2.z != ad2.c) && (((am)object).z != ad2.c || ak2.z != ad2.a)) continue;
                object2 = ad2.f.a(1);
                ((ak)object2).g((((ak)object).v() + ak2.v()) / 2);
                ((ak)object2).c += (((ak)object).c + ak2.c) / 2 / 20;
                ((ak)object2).d += (((ak)object).d + ak2.d) / 2 / 20;
                ((ak)object2).e += (((ak)object).e + ak2.e) / 2 / 20;
                ((ak)object2).f += (((ak)object).f + ak2.f) / 2 / 20;
                ((ak)object2).g += (((ak)object).g + ak2.g) / 2 / 20;
                ((ak)object2).h += (((ak)object).h + ak2.h) / 2 / 20;
                ((ak)object2).c((((ak)object).d() + ak2.d()) / 2);
                object = ((ak)object).q();
                for (n2 = 0; n2 < ((Vector)object).size(); ++n2) {
                    ((ak)object2).a((by)((Vector)object).elementAt(n2));
                }
                object = ak2.q();
                for (n2 = 0; n2 < ((Vector)object).size(); ++n2) {
                    ((ak)object2).a((by)((Vector)object).elementAt(n2));
                }
                return object2;
            }
        }
        return null;
    }

    public static ad[][] f() {
        InputStream inputStream = "".getClass().getResourceAsStream("/smr.dat");
        if (inputStream == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            ad[][] adArray = new ad[3][];
            for (int i2 = 0; i2 < adArray.length; ++i2) {
                adArray[i2] = new ad[dataInputStream.readByte()];
                for (int i3 = 0; i3 < adArray[i2].length; ++i3) {
                    DataInputStream dataInputStream2 = dataInputStream;
                    ad ad2 = new ad();
                    new ad().a = dataInputStream2.readShort();
                    ad2.c = dataInputStream2.readShort();
                    ad2.e = dataInputStream2.readShort();
                    ad2.b = ba.f(ad2.a);
                    ad2.d = ba.f(ad2.c);
                    ad2.f = ba.f(ad2.e);
                    adArray[i2][i3] = ad2.f == null || ad2.b == null || ad2.d == null ? null : ad2;
                }
            }
            ad[][] adArray2 = adArray;
            return adArray2;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return null;
        }
        finally {
            ab.a(inputStream);
            ab.a(dataInputStream);
        }
    }

    public static ad[] g(int n2) {
        if (n2 < 0) {
            return null;
        }
        ad[][] adArray = ba.f();
        if (adArray == null || n2 >= adArray.length) {
            return null;
        }
        return adArray[n2];
    }

    static {
        new Hashtable();
    }
}

