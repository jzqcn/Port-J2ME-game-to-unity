/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class bq {
    public static final Font a = Font.getFont(0, 0, 8);
    public static final Font b;
    private static String f;
    public static String c;
    private static String g;
    public static String d;
    public static String e;
    private static String h;

    static {
        Font.getFont(0, 4, 8);
        b = Font.getFont(0, 1, 8);
        f = "0";
        c = "1";
        g = "2";
        d = "3";
        e = "4";
        h = "5";
    }

    public static Image a(String object) {
        Image image = null;
        try {
            image = Image.createImage((String)object);
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
        }
        return image;
    }

    public static Hashtable a(Vector vector, int n2, int n3, int n4, int n5, String string, String string2, String string3) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("c", vector);
        hashtable.put("r", new Integer(n2));
        hashtable.put("q", new Integer(n3));
        hashtable.put("k", new Integer(n4));
        hashtable.put("l", new Integer(-1));
        hashtable.put("b", string);
        hashtable.put("e", string2);
        hashtable.put("f", string3);
        return hashtable;
    }

    public static Hashtable a(String string, Image image, int n2, String string2, String string3, String string4, String string5, int n3) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("a", "2");
        hashtable.put("b", string);
        hashtable.put("c", image);
        hashtable.put("d", new Integer(n2));
        hashtable.put("e", string2);
        hashtable.put("f", string3);
        hashtable.put("h", string4);
        hashtable.put("s", string5);
        hashtable.put("l", new Integer(-1));
        return hashtable;
    }

    public static Hashtable a(String object, String string, int n2, String string2, String string3, String string4, String string5, Font font, int n3, int n4, int n5, int n6, int n7, int n8, String string6) {
        object = bq.a((String)object, string, 5, string2, string3, string4, string5, font, n3, n4, n5, e, 0);
        ((Hashtable)object).put("a", "3");
        ((Hashtable)object).put("r", new Integer(n6));
        ((Hashtable)object).put("q", new Integer(n7));
        ((Hashtable)object).put("n", new Integer(n8));
        ((Hashtable)object).put("u", string6);
        return object;
    }

    public static void a(Vector vector, int n2, int n3, int n4) {
        Vector vector2 = new Vector();
        int n5 = -1;
        int n6 = n3;
        int n7 = n2;
        int n8 = n4;
        n5 = 0;
        String string = c;
        Hashtable hashtable = new Hashtable();
        hashtable.put("a", "5");
        hashtable.put("h", string);
        hashtable.put("d", new Integer(0));
        hashtable.put("r", new Integer(n8));
        hashtable.put("q", new Integer(n7));
        hashtable.put("k", new Integer(n6));
        hashtable.put("l", new Integer(-1));
        vector2.addElement(hashtable);
        vector.addElement(bq.a(vector2, n4, n2, n3, -1, "n", "", ""));
    }

    public static Hashtable a(String string, String string2, int n2, String string3, String string4, String string5, String string6, Font font, int n3, int n4, int n5, String string7, int n6) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("a", "1");
        hashtable.put("b", string);
        hashtable.put("c", string2);
        hashtable.put("d", new Integer(n2));
        hashtable.put("e", string3);
        hashtable.put("f", string4);
        hashtable.put("h", string5);
        hashtable.put("s", string6);
        hashtable.put("i", font);
        hashtable.put("j", new Integer(n3));
        hashtable.put("k", new Integer(n4));
        hashtable.put("l", new Integer(n5));
        hashtable.put("g", string7);
        hashtable.put("r", String.valueOf(n6));
        return hashtable;
    }

    public static Hashtable a(int n2, String[] stringArray, String[] stringArray2, String[] stringArray3) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("a", "a");
        hashtable.put("c", stringArray);
        hashtable.put("e", stringArray2);
        hashtable.put("f", stringArray3);
        hashtable.put("t", String.valueOf(0));
        hashtable.put("r", "0");
        hashtable.put("q", "0");
        hashtable.put("d", "0");
        hashtable.put("m", "0");
        return hashtable;
    }

    public static Hashtable a(String string, int n2, int n3, int n4) {
        Hashtable hashtable = new Hashtable();
        int n5 = n2 / 3 << 1;
        int n6 = n4 * 5;
        if (n6 > n3 - n4 * 3) {
            n6 = n3 - n4 * 3;
        }
        hashtable.put("a", "b");
        hashtable.put("c", new Vector());
        hashtable.put("v", "n");
        hashtable.put("x", string);
        hashtable.put("w", "0");
        hashtable.put("r", String.valueOf(n5));
        hashtable.put("q", String.valueOf(n6));
        hashtable.put("d", String.valueOf((n2 - n5) / 2));
        hashtable.put("m", String.valueOf((n3 - n6) / 2 - n4 / 2));
        return hashtable;
    }

    public static void a(Hashtable hashtable, String string) {
        if (hashtable != null) {
            Vector vector = (Vector)hashtable.get("c");
            vector.addElement("# " + string);
            hashtable.put("c", vector);
        }
    }

    public static Hashtable a(int n2, int n3, int n4, int n5) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("d", new Integer(n2));
        hashtable.put("m", new Integer(n3));
        hashtable.put("r", new Integer(n4));
        hashtable.put("q", new Integer(n5));
        return hashtable;
    }

    public static void a(Hashtable hashtable, String string, String string2, String string3) {
        hashtable.put("c", string);
        hashtable.put("e", string2);
        hashtable.put("f", string3);
    }

    private static int a(String string, int n2, int n3) {
        if (string == f) {
            return 0;
        }
        if (string == g) {
            return n3 - n2;
        }
        return (n3 - n2) / 2;
    }

    public static Object[] a(Graphics graphics, Hashtable hashtable, int n2, Hashtable object, int n3, int n4, int[] nArray) {
        Font font = (Font)hashtable.get("i");
        int n5 = Integer.parseInt(hashtable.get("d").toString());
        int n6 = bq.a(hashtable.get("h").toString(), font.getHeight(), n2);
        int n7 = Integer.parseInt(hashtable.get("j").toString());
        int n8 = Integer.parseInt(hashtable.get("k").toString());
        int n9 = Integer.parseInt(hashtable.get("r").toString());
        int n10 = Integer.parseInt(hashtable.get("l").toString());
        String string = hashtable.get("g").toString();
        String string2 = hashtable.get("c").toString();
        if (n9 < font.stringWidth(string2)) {
            n9 = font.stringWidth(string2) + 2;
        }
        if (object == hashtable) {
            n8 = nArray[9];
        }
        bq.a(graphics, n8, n5 - 1, n6 - 1 + n3 + n4, n9, font.getHeight() + 2);
        graphics.setColor(n7);
        graphics.setFont(font);
        n7 = n9;
        int n11 = font.stringWidth(string2) + 2;
        object = string;
        graphics.drawString(string2, n5 + (object == d ? 0 : (object == h ? n7 - n11 : (n7 - n11) / 2)), n6 + n3 + n4, 0);
        bq.b(graphics, n10, n5 - 1, n6 - 1 + n3 + n4, n9, font.getHeight() + 2);
        return new Object[]{hashtable.get("b") == "y" ? hashtable : null, String.valueOf(n3 + n4), String.valueOf(n2), String.valueOf(n5), String.valueOf(n9)};
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        if (n2 != -1) {
            graphics.setColor(n2);
            graphics.fillRect(n3, n4, n5, n6);
        }
    }

    private static void b(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        if (n2 != -1) {
            graphics.setColor(n2);
            graphics.drawRect(n3, n4, n5, n6);
        }
    }

    public static Object[] a(Graphics graphics, Hashtable hashtable, int n2, int n3, Hashtable hashtable2, int n4, int n5, int n6, int n7, int[] nArray) {
        Font font = (Font)hashtable.get("i");
        int n8 = Integer.parseInt(hashtable.get("d").toString());
        n3 = bq.a(hashtable.get("h").toString(), font.getHeight(), n3);
        int n9 = Integer.parseInt(hashtable.get("j").toString());
        int n10 = Integer.parseInt(hashtable.get("k").toString());
        int n11 = Integer.parseInt(hashtable.get("l").toString());
        int n12 = Integer.parseInt(hashtable.get("r").toString());
        int n13 = Integer.parseInt(hashtable.get("q").toString());
        String string = hashtable.get("c").toString();
        String string2 = hashtable.get("u").toString();
        if (string2 == "n" && string.length() > 0) {
            string2 = "";
            while (string2.length() < string.length()) {
                string2 = String.valueOf(string2) + "*";
            }
            string = string2;
        }
        if (hashtable2 == hashtable) {
            n10 = nArray[9];
        }
        bq.a(graphics, n10, n8, n3 + n4 + n5, n12, n13);
        graphics.setFont(font);
        graphics.setColor(n9);
        graphics.setClip(n8, n5 + n3 + n4, n12, n13);
        graphics.drawString(string, n8 + 5, n5 + n3 + n4 + (n13 - font.getHeight()) / 2, 0);
        graphics.setClip(0, 0, n6, n7);
        bq.b(graphics, n11, n8, n3 + n4 + n5, n12, n13);
        return new Object[]{hashtable.get("b") == "y" ? hashtable : null, String.valueOf(n4 + n5), String.valueOf(n2), String.valueOf(n8), String.valueOf(n12)};
    }

    public static Object[] a(Graphics graphics, Hashtable hashtable, int n2, int n3, int n4) {
        Image image = (Image)hashtable.get("c");
        int n5 = Integer.parseInt(hashtable.get("d").toString());
        int n6 = Integer.parseInt(hashtable.get("l").toString());
        int n7 = bq.a(hashtable.get("h").toString(), image.getHeight(), n2);
        graphics.drawImage(image, n5, n7 + n3 + n4, 0);
        bq.b(graphics, n6, n5 - 1, n7 + n3 - 1, image.getWidth() + 2 + n4, image.getHeight() + 2);
        return null;
    }

    public static void b(Graphics graphics, Hashtable hashtable, int n2, int n3, int n4) {
        int n5 = Integer.parseInt(hashtable.get("r").toString());
        int n6 = Integer.parseInt(hashtable.get("q").toString());
        int n7 = Integer.parseInt(hashtable.get("k").toString());
        int n8 = Integer.parseInt(hashtable.get("l").toString());
        int n9 = Integer.parseInt(hashtable.get("d").toString());
        int n10 = bq.a(hashtable.get("h").toString(), n6, n2);
        bq.a(graphics, n7, n9, n10 + n3 + n4, n5, n6);
        bq.b(graphics, n8, n9, n10 + n3 + n4, n5, n6);
    }

    public static void a(Graphics graphics, Hashtable hashtable, int n2, int n3) {
        int n4 = Integer.parseInt(hashtable.get("r").toString());
        int n5 = Integer.parseInt(hashtable.get("k").toString());
        int n6 = Integer.parseInt(hashtable.get("l").toString());
        int n7 = Integer.parseInt(hashtable.get("q").toString());
        bq.a(graphics, n5, 0, n2 + n3, n4, n7);
        bq.b(graphics, n6, 0, n2 + n3, n4, n7);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int[] nArray, String string, String string2) {
        graphics.setColor(nArray[7]);
        graphics.fillRect(0, n3 - n4, n2, n4);
        graphics.setFont(b);
        graphics.setColor(nArray[0]);
        if (string != null) {
            graphics.drawString(string, 5, n3 - n4 + (n4 - a.getHeight()) / 2, 0);
        }
        if (string2 != null) {
            graphics.drawString(string2, n2 - 5 - b.stringWidth(string2), n3 - n4 + (n4 - a.getHeight()) / 2, 0);
        }
    }

    public static void a(Graphics graphics, Hashtable hashtable, int n2, int n3, int n4, int[] nArray) {
        String[] stringArray = (String[])hashtable.get("c");
        int n5 = Integer.parseInt(hashtable.get("t").toString());
        int n6 = Integer.parseInt(hashtable.get("r").toString());
        int n7 = Integer.parseInt(hashtable.get("q").toString());
        int n8 = Integer.parseInt(hashtable.get("d").toString());
        int n9 = Integer.parseInt(hashtable.get("m").toString());
        Font font = b;
        if (n6 == 0) {
            n7 = 0;
            while (n7 < stringArray.length) {
                n8 = font.stringWidth(stringArray[n7]);
                if (n8 > n6) {
                    n6 = n8;
                }
                ++n7;
            }
            n7 = n4 * stringArray.length + 6;
            n8 = (n2 - (n6 += 20)) / 2;
            n9 = (n3 - n7) / 2;
            hashtable.put("r", String.valueOf(n6));
            hashtable.put("q", String.valueOf(n7));
            hashtable.put("d", String.valueOf(n8));
            hashtable.put("m", String.valueOf(n9));
        }
        graphics.setColor(nArray[6]);
        graphics.fillRect(n8, n9, n6, n7);
        graphics.setColor(nArray[0]);
        graphics.fillRect(n8 + 2, n9 + 2, n6 - 4, n7 - 4);
        graphics.setFont(font);
        n7 = 0;
        while (n7 < stringArray.length) {
            if (n5 == n7) {
                graphics.setColor(nArray[9]);
                graphics.fillRect(n8 + 2, n9 + 2 + n4 * n7, n6 - 5, n4 + 1);
                graphics.setColor(nArray[5]);
                graphics.drawRect(n8 + 2, n9 + 2 + n4 * n7, n6 - 5, n4 + 1);
            }
            graphics.setColor(nArray[1]);
            graphics.drawString(stringArray[n7], (n2 - font.stringWidth(stringArray[n7])) / 2, n9 + 3 + (n4 - font.getHeight()) / 2 + n4 * n7, 0);
            ++n7;
        }
    }

    public static void a(Graphics graphics, Hashtable hashtable, int n2, int[] nArray, Vector vector) {
        int n3 = Integer.parseInt(hashtable.get("r").toString());
        int n4 = Integer.parseInt(hashtable.get("q").toString());
        int n5 = Integer.parseInt(hashtable.get("d").toString());
        int n6 = Integer.parseInt(hashtable.get("m").toString());
        int n7 = Integer.parseInt(hashtable.get("w").toString());
        String string = hashtable.get("v").toString();
        String string2 = hashtable.get("x").toString();
        graphics.setColor(nArray[7]);
        graphics.fillRect(n5, n6, n3, n4);
        graphics.setColor(nArray[6]);
        graphics.drawLine(n5 + 1, n6 - 1, n5 + 1 + n3, n6 - 1);
        graphics.drawLine(n5 + 2, n6 - 2, n5 + 2 + n3, n6 - 2);
        graphics.drawLine(n5 + 3, n6 - 3, n5 + 2 + n3, n6 - 3);
        graphics.drawLine(n5 + n3, n6 - 1, n5 + n3, n6 + n4 - 1);
        graphics.drawLine(n5 + n3 + 1, n6 - 2, n5 + n3 + 1, n6 + n4 - 2);
        graphics.drawLine(n5 + n3 + 2, n6 - 3, n5 + n3 + 2, n6 + n4 - 3);
        graphics.setColor(nArray[0]);
        graphics.fillRect(n5 + 1, n6 + 1, n3 - 2, n4 - 2);
        graphics.setColor(nArray[1]);
        int n8 = 0;
        graphics.setClip(n5 + 2, n6 + 2, n3 - 4, n4 - 4);
        int n9 = 0;
        while (n9 < vector.size()) {
            graphics.drawString(vector.elementAt(n9).toString(), n5 + 3, n7 + n8 + n6 + 3, 0);
            n8 += n2;
            ++n9;
        }
        graphics.setClip(n5, n6, n3, n4 + 15);
        if (string == "n") {
            graphics.setColor(nArray[6]);
            graphics.fillRect(n5, n6 + n4 - 15, n3, 15);
            graphics.clipRect(n5 + 1, n6 + n4 - 15 + 1, n3 - 2, 13);
            graphics.setColor(nArray[8]);
            graphics.fillRect(n5 + 1, n6 + n4 - 15 + 1, n3 - 2, 13);
            graphics.setColor(nArray[6]);
            n9 = (int)(System.currentTimeMillis() % (long)((n3 - 4) * 10)) / 10;
            graphics.fillRect(n9 + n5 + 1, n6 + n4 - 15 + 2, 5, 11);
            graphics.fillRect(n9 + n5 + 8, n6 + n4 - 15 + 2, 5, 11);
            graphics.fillRect(n9 + n5 + 16, n6 + n4 - 15 + 2, 5, 11);
            return;
        }
        if (string2 == "y") {
            if (n8 + n7 > n4 - 5) {
                --n7;
            }
            if (n8 + n7 < n4) {
                n7 = n4 - 5;
                bq.a(500L);
            }
            hashtable.put("w", String.valueOf(n7));
        }
    }

    public static void a(long l2) {
        try {
            Thread.sleep(l2);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static String a(String object, Hashtable hashtable) {
        if ((object = hashtable.get(object)) == null) {
            return "";
        }
        return (String)object;
    }
}

