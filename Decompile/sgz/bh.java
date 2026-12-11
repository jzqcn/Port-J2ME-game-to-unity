/*
 * Decompiled with CFR 0.152.
 */
import game.GameMIDlet;
import game.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class bh
extends bn {
    private static Vector k = new Vector();
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = false;
    private static String l = "\u8d2d\u4e70\u6210\u529f";
    private static String[] m = new String[]{"\u4ec5\u97002\u5143\uff0c\u53ef\u4f7f\u5168\u4f53\u795e\u517d#E05A15\u7acb\u5373\u590d\u6d3b,\u5e76\u8fde\u53472\u7ea7#\uff0c\u540c\u65f6\u4ee4#E05A15\u654c\u4eba\u8840\u91cf\u51cf\u534a#\uff01\u5e76#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#\u4e00\u9897\uff01", "\u4ec5\u97002\u5143\uff0c\u5151\u6362#E05A15\u5408\u6210\u77f35\u9897#\uff0c\u9ad8\u7ea7\u795e\u517d\u968f\u610f\u5408\u6210\uff01\u5e76#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#\u4e00\u9897\uff01", "\u4ec5\u97002\u5143\uff0c\u5151\u6362#E05A155000\u91d1\u94b1#\uff0c\u5e76#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#\u4e00\u9897\uff01", "\u4ec5\u97002\u5143\uff0c\u6218\u6597\u83b7\u5f97\u7684#E05A15\u7ecf\u9a8c\u6c38\u4e45\u7ffb\u500d#\uff0c\u5168\u4f53\u795e\u517d\u5347\u7ea7\u901f\u5ea6\u7acb\u5373\u52a0\u500d\uff01\u63a8\u8350\uff01", "\u4ec5\u97002\u5143\uff0c\u968f\u610f\u5f00\u542f\u5b9d\u7bb1\uff0c\u83b7\u53d6\u73cd\u8d35\u7269\u54c1\uff01", "\u4ec5\u97002\u5143\uff0c\u8eab\u4e0a\u5168\u4f53\u795e\u517d\u8fde\u53475\u7ea7\uff0c\u5e76#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#\u4e00\u9897\uff01", "\u4ec5\u97002\u5143\uff0c\u5151\u6362#E05A155000\u91d1\u94b1#\uff0c\u5e76#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#\u4e00\u9897\uff01", "\u4ec5\u97002\u5143\uff0c\u53ef\u88c5\u5907\u5fbd\u7ae0\u6570\u6269\u5c55\u52303\u4e2a\uff0c\u5e76#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#\u4e00\u9897\uff01"};
    private static String[] n = new String[]{"\u5168\u4f53\u590d\u6d3b", "\u5151\u63625\u4e2a\u5408\u6210\u77f3", "\u5151\u63625000\u91d1\u94b1", "\u6c38\u4e45\u53cc\u500d\u7ecf\u9a8c", "\u5f00\u542f\u5b9d\u7bb1", "\u8fde\u5347\u4e94\u7ea7", "\u5151\u63625000\u91d1\u94b1", "\u6269\u5c553\u4e2a\u5fbd\u7ae0\u69fd"};
    private static String[] o;
    private at p = new at();
    private static String[] q;
    private static String[] r;

    public bh() {
        super("\u670d\u52a1");
    }

    public final void a(Graphics graphics, int n2, int n3) {
        super.b(graphics, n2, n3);
    }

    public final void a() {
        int n2;
        this.p.b = 4;
        this.p.c = 4;
        this.p.d = this.i - 8;
        this.p.e = this.j - 8;
        bh bh2 = this;
        int n3 = n2 = a ? 1 : 0;
        while (n2 < o.length) {
            bh2.p.a(o[n2], null);
            ++n2;
        }
        this.a(this.p);
    }

    public final boolean a(int n2, int n3) {
        switch (n2) {
            case 50: {
                ((bh)((Object)string)).p.a();
                break;
            }
            case 56: {
                ((bh)((Object)string)).p.d();
                break;
            }
            case 53: {
                boolean bl2;
                String string = ((bh)((Object)string)).p.g();
                if (string == null) {
                    bl2 = false;
                    break;
                }
                n2 = -1;
                if (string.equals("\u6c38\u4e45\u53cc\u500d\u7ecf\u9a8c")) {
                    n2 = 3;
                } else if (string.equals("\u8fde\u5347\u4e94\u7ea7")) {
                    n2 = 5;
                } else if (string.equals("\u5151\u63625000\u91d1\u94b1")) {
                    n2 = 2;
                } else if (string.equals("\u5151\u63625\u4e2a\u5408\u6210\u77f3")) {
                    n2 = 1;
                }
                bl2 = bh.a(n2);
            }
        }
        return false;
    }

    public final void c() {
    }

    public final void d() {
    }

    public static boolean a(int n2) {
        int n3 = 0;
        switch (n2) {
            case 1: {
                int n4;
                bg bg2 = new bg(m[1], q, true);
                bg2.d();
                if (bg2.h() == 1 || bg2.i().equals("\u8fd4\u56de")) {
                    n4 = 0;
                } else if (y.p.k()) {
                    new ax("\u80cc\u5305\u5df2\u6ee1", -1L).d();
                    n4 = 0;
                } else {
                    boolean bl2 = bh.d(1);
                    n3 = bl2 ? 1 : 0;
                    if (bl2) {
                        y.p.c(740, 5);
                        y.p.c(28, 1);
                        new ax(l, 2000L).d();
                        bh.e();
                    }
                    n4 = n3;
                }
                n3 = n4;
                break;
            }
            case 2: 
            case 6: {
                int n5;
                bg bg3 = new bg(m[2], q, true);
                bg3.d();
                if (bg3.h() == 1 || bg3.i().equals("\u8fd4\u56de")) {
                    n5 = 0;
                } else if (y.p.k()) {
                    new ax("\u80cc\u5305\u5df2\u6ee1,\u8bf7\u7559\u51fa\u4e00\u4e2a\u7a7a\u4f4d\u653e\u7f6e\u6240\u8d60\u9001\u7684#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#!", -1L).d();
                    n5 = 0;
                } else {
                    boolean bl3 = bh.d(2);
                    n3 = bl3 ? 1 : 0;
                    if (bl3) {
                        y.p.c(28, 1);
                        y.p.a(5000);
                        new ax(l, 2000L).d();
                        if (n2 == 2) {
                            bh.e();
                        }
                    }
                    n5 = n3;
                }
                n3 = n5;
                break;
            }
            case 3: {
                int n6;
                if (a) {
                    new ax("\u5df2\u8d2d\u4e70\u53cc\u500d\u7ecf\u9a8c\uff01", -1L).d();
                    n6 = 1;
                } else {
                    bg bg4 = new bg(m[3], q, true);
                    bg4.d();
                    if (bg4.h() == 1 || bg4.i().equals("\u8fd4\u56de")) {
                        n6 = 0;
                    } else {
                        boolean bl4 = bh.d(3);
                        n3 = bl4 ? 1 : 0;
                        if (bl4) {
                            a = true;
                            bh.f();
                            new ax(l, 2000L).d();
                        }
                        n6 = n3;
                    }
                }
                n3 = n6;
                break;
            }
            case 4: {
                int n7;
                bg bg5 = new bg(m[4], q, true);
                bg5.d();
                if (bg5.h() == 1 || bg5.i().equals("\u8fd4\u56de")) {
                    n7 = 0;
                } else {
                    boolean bl5 = bh.d(4);
                    n3 = bl5 ? 1 : 0;
                    if (bl5) {
                        b = true;
                        bh.f();
                        new ax(l, 2000L).d();
                    }
                    n7 = n3;
                }
                n3 = n7;
                break;
            }
            case 5: {
                int n8;
                if (y.p.i == null) {
                    n8 = 0;
                } else {
                    n2 = 1;
                    for (n3 = 0; n3 < y.p.i.length; ++n3) {
                        if (y.p.i[n3].j() >= 30) continue;
                        n2 = 0;
                        break;
                    }
                    if (n2 != 0) {
                        new ax("\u8eab\u4e0a\u5168\u90e8\u795e\u517d\u5df2\u7ecf\u6ee1\u7ea7\uff01", 2000L).d();
                        n8 = 0;
                    } else {
                        bg bg6 = new bg(m[5], q, true);
                        bg6.d();
                        if (bg6.h() == 1 || bg6.i().equals("\u8fd4\u56de")) {
                            n8 = 0;
                        } else if (y.p.k()) {
                            new ax("\u80cc\u5305\u5df2\u6ee1,\u8bf7\u7559\u51fa\u4e00\u4e2a\u7a7a\u4f4d\u653e\u7f6e\u6240\u8d60\u9001\u7684#E05A15\u8d60\u9001\u7cbe\u81f4\u6210\u957f\u7d20#!", -1L).d();
                            n8 = 0;
                        } else {
                            boolean bl6 = bh.d(5);
                            n3 = bl6 ? 1 : 0;
                            if (bl6) {
                                for (n2 = 0; n2 < y.p.i.length; ++n2) {
                                    for (int i2 = 0; i2 < 5; ++i2) {
                                        y.p.i[n2].l();
                                    }
                                }
                                y.p.c(28, 1);
                                new ax(l, 2000L).d();
                                bh.e();
                            }
                            n8 = n3;
                        }
                    }
                }
                n3 = n8;
                break;
            }
            case 0: {
                int n9;
                bg bg7 = new bg(m[0], q, true);
                bg7.d();
                if (bg7.h() == 1 || bg7.i().equals("\u8fd4\u56de")) {
                    n9 = 0;
                } else {
                    boolean bl7 = bh.d(0);
                    n3 = bl7 ? 1 : 0;
                    if (bl7) {
                        y.p.c(28, 1);
                        new ax(l, 2000L).d();
                    }
                    n9 = n3;
                }
                n3 = n9;
                break;
            }
            case 7: {
                int n10;
                if (c) {
                    new ax("\u5df2\u8d2d\u4e70\u4e09\u4e2a\u5fbd\u7ae0\u69fd\uff01", -1L).d();
                    n10 = 1;
                    break;
                }
                bg bg8 = new bg(m[7], q, true);
                bg8.d();
                if (bg8.h() == 1 || bg8.i().equals("\u8fd4\u56de")) {
                    n10 = 0;
                    break;
                }
                boolean bl8 = bh.d(7);
                n3 = bl8 ? 1 : 0;
                if (bl8) {
                    c = true;
                    bh.f();
                    new ax(l, 2000L).d();
                }
                n10 = n3 = n3;
            }
        }
        if (n3 != 0) {
            bh.f();
        }
        return n3 != 0;
    }

    private static boolean d(int n2) {
        if (n2 < 0 || n2 >= n.length) {
            return false;
        }
        boolean bl2 = bk.a(GameMIDlet.a, game.a.a, n[n2], "8401", "" + n2, "0", 200, false);
        if (bl2) {
            bk.a("" + n2, 0);
        }
        j.b(game.a.j);
        game.a.a.flushGraphics();
        return bl2;
    }

    public static boolean a(String string, int n2) {
        if (bg.a(string, true)) {
            boolean bl2 = bk.a(GameMIDlet.a, game.a.a, string, "8401", "" + n2, "0", 200, false);
            if (bl2) {
                bk.a("" + n2, 0);
            }
            j.b(game.a.j);
            game.a.a.flushGraphics();
            if (bl2) {
                new ax(l, 2000L).d();
                bh.e(n2);
                bh.f();
            }
            return bl2;
        }
        return false;
    }

    private static void e() {
        bg bg2 = new bg("\u8bf7\u53ca\u65f6\u5b58\u6863\uff01", r, true);
        bg2.d();
        if (bg2.h() == 1) {
            return;
        }
        if (bg2.i().equals("\u4fdd\u5b58")) {
            ba.a(y.p);
            new ax("\u5b58\u6863\u6210\u529f").d();
        }
    }

    private static boolean f() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeBoolean(a);
            dataOutputStream.writeBoolean(b);
            dataOutputStream.writeBoolean(c);
            int n2 = k.size();
            dataOutputStream.writeByte(n2);
            for (int i2 = n2 - 1; i2 >= 0; --i2) {
                Integer n3 = (Integer)k.elementAt(i2);
                dataOutputStream.writeByte(n3.byteValue());
            }
            byte[] byArray = byteArrayOutputStream.toByteArray();
            ab.a("smpl", byArray);
            return true;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return false;
        }
        finally {
            ab.a(byteArrayOutputStream);
            ab.a(dataOutputStream);
        }
    }

    public static void b() {
        Object object = ab.e("smpl");
        if (object == null) {
            return;
        }
        object = new ByteArrayInputStream((byte[])object);
        DataInputStream dataInputStream = new DataInputStream((InputStream)object);
        try {
            a = dataInputStream.readBoolean();
            b = dataInputStream.readBoolean();
            c = dataInputStream.readBoolean();
            int n2 = dataInputStream.readByte();
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = dataInputStream.readByte();
                bh.e(by2);
            }
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        finally {
            ab.a((InputStream)object);
            ab.a(dataInputStream);
        }
    }

    private static void e(int n2) {
        if (!bh.b(n2)) {
            k.addElement(new Integer(n2));
        }
    }

    public static boolean b(int n2) {
        for (int i2 = k.size() - 1; i2 >= 0; --i2) {
            Integer n3 = (Integer)k.elementAt(i2);
            if (n3 != n2) continue;
            return true;
        }
        return false;
    }

    static {
        int[] nArray = new int[]{3, 5, 2, 1};
        o = new String[]{"\u6c38\u4e45\u53cc\u500d\u7ecf\u9a8c", "\u8fde\u5347\u4e94\u7ea7", "\u5151\u63625000\u91d1\u94b1", "\u5151\u63625\u4e2a\u5408\u6210\u77f3"};
        q = new String[]{"\u8d2d\u4e70", "\u8fd4\u56de"};
        r = new String[]{"\u4fdd\u5b58", "\u8fd4\u56de"};
    }
}

