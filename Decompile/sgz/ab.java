/*
 * Decompiled with CFR 0.152.
 */
import game.GameMIDlet;
import game.a;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class ab {
    public static final Font a = Font.getDefaultFont();
    public static final int b = a.getHeight();
    private static Random c = new Random();
    private static short[] d;
    private static int e;
    private static int f;
    private static int g;

    public static String[] a(String object, Font font, int n2) {
        if (object == null || font == null) {
            return new String[]{"BUG split: " + (String)object};
        }
        StringBuffer stringBuffer = new StringBuffer((String)object);
        char[] cArray = ((String)object).toCharArray();
        object = cArray;
        int n3 = cArray.length;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (object[i2] == 10) {
                ++n5;
                n4 = 0;
                continue;
            }
            if ((n4 += font.charWidth((char)object[i2]) + 1) <= n2) continue;
            stringBuffer.insert(i2 + n6, '\n');
            ++n5;
            ++n6;
            n4 = font.charWidth((char)object[i2]) + 1;
        }
        stringBuffer.append('\n');
        return ab.a(stringBuffer.toString(), '\n', ++n5);
    }

    private static String[] a(String string, char c2, int n2) {
        if (n2 <= 0) {
            n2 = 1;
            c2 = (char)-1;
            while (true) {
                int n3 = string.indexOf(10, c2 + '\u0001');
                c2 = (char)n3;
                if (n3 < 0) break;
                ++n2;
            }
            if (n2 < 0) {
                return new String[]{string};
            }
        }
        String[] stringArray = new String[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            int n4 = string.indexOf(10);
            if (n4 == -1) {
                stringArray[i2] = string;
                continue;
            }
            stringArray[i2] = string.substring(0, n4);
            string = string.substring(n4 + 1);
        }
        return stringArray;
    }

    public static String[] b(String object, Font font, int n2) {
        if (object == null || font == null) {
            return new String[]{"BUG split: " + (String)object};
        }
        StringBuffer stringBuffer = new StringBuffer((String)object);
        object = ((String)object).toCharArray();
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        block0: for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
            Object object2 = object[i2];
            if (object2 == 10) {
                ++n4;
                n3 = 0;
                continue;
            }
            if (object2 == 35) {
                for (int i3 = 1; i3 < 7; ++i3) {
                    if (i2 + i3 >= ((Object)object).length || (object2 = object[i2 + i3]) < 48 || object2 > 102) continue block0;
                }
                i2 += 6;
                continue;
            }
            if ((n3 += font.charWidth((char)object2)) <= n2) continue;
            stringBuffer.insert(i2 + n5, '\n');
            ++n4;
            ++n5;
            n3 = font.charWidth((char)object2) + 1;
        }
        stringBuffer.append('\n');
        return ab.a(stringBuffer.toString(), '\n', ++n4);
    }

    public static void a(long l2) {
        if (l2 <= 0L) {
            return;
        }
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

    public static void a(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static byte[] a(String object) {
        if (object == null) {
            return null;
        }
        object = "".getClass().getResourceAsStream((String)object);
        if (object == null) {
            return null;
        }
        Object object2 = new byte[1000];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int n2;
            while ((n2 = ((InputStream)object).read((byte[])object2)) != -1) {
                byteArrayOutputStream.write((byte[])object2, 0, n2);
            }
            object2 = byteArrayOutputStream.toByteArray();
            return object2;
        }
        catch (Exception exception) {
            object2 = exception;
            exception.printStackTrace();
            return null;
        }
        finally {
            ab.a((InputStream)object);
            ab.a(byteArrayOutputStream);
        }
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4) {
        if (image != null) {
            graphics.drawImage(image, n2, n3, n4);
        }
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5) {
        if (image == null) {
            return;
        }
        ab.a(graphics, image, 0, 0, image.getWidth(), image.getHeight(), n2, n3, n4, n5);
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (image == null) {
            return;
        }
        if ((n9 & 8) != 0) {
            n7 -= n4;
        } else if ((n9 & 1) != 0) {
            n7 -= n4 >> 1;
        }
        if ((n9 & 0x20) != 0) {
            n8 -= n5;
        } else if ((n9 & 2) != 0) {
            n8 -= n5 >> 1;
        }
        graphics.drawRegion(image, n2, n3, n4, n5, n6, n7, n8, 20);
    }

    public static int a(int n2, int n3, int n4, int n5) {
        return Math.abs(n2 - n4) + Math.abs(n3 - n5);
    }

    public static int a(int n2, int n3) {
        return Math.abs(n2 - n3);
    }

    public static int[] a(Graphics graphics) {
        int[] nArray = new int[4];
        int[] nArray2 = nArray;
        nArray[0] = graphics.getClipX();
        nArray2[1] = graphics.getClipY();
        nArray2[2] = graphics.getClipWidth();
        nArray2[3] = graphics.getClipHeight();
        return nArray2;
    }

    public static void a(Graphics graphics, int[] nArray) {
        graphics.setClip(nArray[0], nArray[1], nArray[2], nArray[3]);
    }

    public static Image b(String string) {
        if (string == null) {
            return null;
        }
        if (!string.startsWith("/")) {
            string = "/" + string;
        }
        try {
            return Image.createImage(string);
        }
        catch (IOException iOException) {
            return null;
        }
    }

    public static Image a(String object, String object2) {
        if (object2 == null || ((String)object2).trim().length() == 0) {
            return ab.b((String)object);
        }
        byte[] byArray = ab.a((String)object2);
        object2 = byArray;
        if (byArray == null) {
            return ab.b((String)object);
        }
        byte[] byArray2 = ab.a((String)object);
        object = byArray2;
        if (byArray2 == null) {
            return null;
        }
        return ab.a((byte[])object, (byte[])object2);
    }

    public static Image a(byte[] byArray, byte[] byArray2) {
        byte[] byArray3;
        if (byArray == null || byArray2 == null) {
            return null;
        }
        byte[] byArray4 = byArray2;
        byArray2 = byArray;
        if (byArray == null || byArray4 == null) {
            byArray3 = null;
        } else {
            int[] nArray;
            int[] nArray2;
            byte[] byArray5 = byArray2;
            if (byArray2 != null) {
                for (int i2 = 0; i2 < byArray5.length; ++i2) {
                    if (byArray5[i2] != 80 || byArray5[i2 + 1] != 76 || byArray5[i2 + 2] != 84 || byArray5[i2 + 3] != 69) continue;
                    int n2 = byArray5[i2 - 4] << 24 | byArray5[i2 - 3] << 16 | byArray5[i2 - 2] << 8 | byArray5[i2 - 1];
                    int[] nArray3 = new int[2];
                    nArray3[0] = i2 + 4;
                    nArray2 = nArray3;
                    nArray3[1] = n2;
                    break;
                }
            } else {
                nArray2 = nArray = null;
            }
            if (nArray2 == null) {
                byArray3 = null;
            } else {
                System.arraycopy(byArray4, 0, byArray2, (int)nArray[0], byArray4.length);
                int n3 = ah.a(byArray2, (int)(nArray[0] - 4), (int)(nArray[1] + 4));
                void var3_7 = nArray[0] + nArray[1];
                byArray2[var3_7] = n3 >> 24;
                byArray2[var3_7 + true] = (byte)(n3 >> 16);
                byArray2[var3_7 + 2] = (byte)(n3 >> 8);
                byArray2[var3_7 + 3] = (byte)n3;
                byArray3 = byArray2;
            }
        }
        return Image.createImage(byArray, 0, byArray.length);
    }

    public static int a(int n2) {
        if (n2 < 0) {
            return n2 + 256;
        }
        return n2;
    }

    public static short a(byte n2) {
        return (short)(n2 < 0 ? n2 + 256 : n2);
    }

    public static byte b(int n2) {
        return (byte)((n2 &= 0xFF) > 127 ? -(256 - n2) : n2);
    }

    public static int b(Graphics graphics, Image image, int n2, int n3, int n4, int n5) {
        return ab.a(graphics, image, n2, n3, n4, n5, false);
    }

    public static int a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (image == null) {
            return 0;
        }
        int n6 = image.getWidth() / 13;
        int n7 = image.getHeight();
        int n8 = 1;
        int n9 = n2;
        while ((n9 /= 10) != 0) {
            ++n8;
        }
        n9 = n6 * (n8 + (n2 < 0 || bl2 ? 1 : 0));
        if ((n5 & 0x20) != 0) {
            n4 -= n7;
        } else if ((n5 & 2) != 0) {
            n4 -= n7 / 2;
        }
        if ((n5 & 4) != 0) {
            n3 += n9;
        } else if ((n5 & 1) != 0) {
            n3 += n9 / 2;
        }
        n5 = n2;
        n2 = Math.abs(n2);
        int n10 = 0;
        while (n10 < n8) {
            int n11 = n2 % 10;
            n2 /= 10;
            ab.a(graphics, image, n11 * n6, 0, n6, n7, 0, n3, n4, 24);
            ++n10;
            n3 -= n6;
        }
        if (n5 < 0) {
            ab.a(graphics, image, n6 * 11, 0, n6, n7, 0, n3, n4, 24);
        }
        if (n5 >= 0 && bl2) {
            ab.a(graphics, image, n6 * 10, 0, n6, n7, 0, n3, n4, 24);
        }
        return n9;
    }

    public static int b(Graphics graphics, Image image, int n2, int n3, int n4) {
        if (image == null) {
            return 0;
        }
        int n5 = image.getWidth() / 13;
        ab.a(graphics, image, n5 * 12, 0, n5, image.getHeight(), 0, n2, n3, n4);
        return n5;
    }

    public static int c(Graphics graphics, Image image, int n2, int n3, int n4) {
        if (image == null) {
            return 0;
        }
        n4 = image.getWidth() / 13;
        ab.a(graphics, image, n4 * 10, 0, n4, image.getHeight(), 0, n2, n3, 6);
        return n4;
    }

    public static int c(int n2) {
        if (n2 == 0) {
            return 0;
        }
        return Math.abs(c.nextInt() % n2);
    }

    public static int d(int n2) {
        if (n2 == 0) {
            return 0;
        }
        return c.nextInt() % n2;
    }

    public static int b(int n2, int n3) {
        int n4 = Math.min(n2, n3);
        n2 = Math.max(n2, n3);
        return n4 + ab.c(n2 - n4 + 1);
    }

    public static int a(short[] sArray, int n2) {
        if (sArray == null) {
            return -1;
        }
        int n3 = 0;
        int n4 = sArray.length - 1;
        while (n3 <= n4) {
            int n5 = (n3 + n4) / 2;
            if (sArray[n5] == n2) {
                return n5;
            }
            if (sArray[n5] < n2) {
                n3 = n5 + 1;
                continue;
            }
            n4 = n5 - 1;
        }
        return -1;
    }

    public static String[] c(String object) {
        String[] stringArray;
        int n2;
        DataInputStream dataInputStream;
        InputStream inputStream;
        block8: {
            block7: {
                inputStream = null;
                dataInputStream = null;
                inputStream = "".getClass().getResourceAsStream((String)object);
                if (inputStream != null) break block7;
                ab.a(inputStream);
                ab.a(null);
                return null;
            }
            dataInputStream = new DataInputStream(inputStream);
            n2 = dataInputStream.readShort();
            if (n2 > 0) break block8;
            ab.a(inputStream);
            ab.a(dataInputStream);
            return null;
        }
        try {
            String[] stringArray2 = new String[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                stringArray2[i2] = dataInputStream.readUTF();
            }
            stringArray = stringArray2;
        }
        catch (Exception exception) {
            try {
                object = exception;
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
        return stringArray;
    }

    public static String d(String object) {
        String string;
        int n2;
        DataInputStream dataInputStream;
        InputStream inputStream;
        block8: {
            block7: {
                inputStream = null;
                dataInputStream = null;
                inputStream = "".getClass().getResourceAsStream((String)object);
                if (inputStream != null) break block7;
                ab.a(inputStream);
                ab.a(null);
                return null;
            }
            dataInputStream = new DataInputStream(inputStream);
            n2 = dataInputStream.readShort();
            if (n2 > 0) break block8;
            ab.a(inputStream);
            ab.a(dataInputStream);
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string2 = dataInputStream.readUTF();
                stringBuffer.append(string2);
                if (i2 == n2 - 1) continue;
                stringBuffer.append("\n");
            }
            string = stringBuffer.toString();
        }
        catch (Exception exception) {
            try {
                object = exception;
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
        return string;
    }

    public static void a(String object, byte[] byArray) {
        RecordStore recordStore;
        block6: {
            if (byArray == null) {
                return;
            }
            recordStore = null;
            try {
                recordStore = RecordStore.openRecordStore((String)object, true);
                int n2 = recordStore.getNumRecords();
                if (n2 == 0) {
                    recordStore.addRecord(byArray, 0, byArray.length);
                    break block6;
                }
                recordStore.setRecord(1, byArray, 0, byArray.length);
            }
            catch (Exception exception) {
                try {
                    object = exception;
                    exception.printStackTrace();
                }
                catch (Throwable throwable) {
                    ab.a(recordStore);
                    throw throwable;
                }
                ab.a(recordStore);
                return;
            }
        }
        ab.a(recordStore);
        return;
    }

    private static void a(RecordStore object) {
        if (object == null) {
            return;
        }
        try {
            ((RecordStore)object).closeRecordStore();
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static byte[] e(String object) {
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)object, false);
            byte[] byArray = recordStore.getRecord(1);
            object = byArray;
            object = byArray;
        }
        catch (Exception exception) {
            ab.a(recordStore);
            return null;
        }
        catch (Throwable throwable) {
            ab.a(recordStore);
            throw throwable;
        }
        ab.a(recordStore);
        return object;
    }

    public static boolean a(Object[] objectArray, Object object) {
        if (object == null || objectArray == null) {
            return false;
        }
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (objectArray[i2] != object) continue;
            return true;
        }
        return false;
    }

    public static int a(int n2, int n3, int n4) {
        n4 = Math.abs(n4);
        if (n2 > n3) {
            if ((n2 -= n4) < n3) {
                n2 = n3;
            }
        } else if (n2 < n3 && (n2 += n4) > n3) {
            n2 = n3;
        }
        return n2;
    }

    public static int c(int n2, int n3) {
        int n4 = n3;
        if (n2 != n3) {
            n4 = n3 - n2;
            n4 = Math.abs(n4) <= 2 ? n3 : n2 + n4 / 2;
        }
        return n4;
    }

    public static int[] b(int n2, int n3, int n4, int n5) {
        n2 = ab.c(n2, n4);
        n3 = ab.c(n3, n5);
        return new int[]{n2, n3};
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        graphics.setColor(0x999999);
        graphics.fillRect(n5 + 1, n6 + 1, 4, n7 - 2);
        n3 = (n7 - 2) * n3 / n2;
        n2 = (n7 - 2) * n4 / n2;
        graphics.setColor(0xFFFFFF);
        graphics.fillRect(n5 + 1, n6 + 1 + n3, 4, n2);
        graphics.setColor(0);
        graphics.drawRect(n5, n6, 5, n7 - 2);
    }

    public static int c(int n2, int n3, int n4, int n5) {
        if ((n2 += n3) > n4) {
            n2 = n4;
        }
        if (n2 < n5) {
            n2 = n5;
        }
        return n2;
    }

    public static int b(int n2, int n3, int n4) {
        return ab.c(0, n2, n3, n4);
    }

    public static String a() {
        StringBuffer stringBuffer = new StringBuffer();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        stringBuffer.append(calendar.get(2) + 1);
        stringBuffer.append('/');
        stringBuffer.append(calendar.get(5));
        stringBuffer.append(' ');
        int n2 = calendar.get(11);
        stringBuffer.append(n2 < 10 ? "0" : "");
        stringBuffer.append(n2);
        n2 = calendar.get(12);
        stringBuffer.append(':');
        stringBuffer.append(n2 < 10 ? "0" : "");
        stringBuffer.append(n2);
        return stringBuffer.toString();
    }

    public static int e(int n2) {
        switch (n2) {
            case 0: {
                return 2;
            }
            case 2: {
                return 0;
            }
            case 7: {
                return 6;
            }
            case 1: {
                return 3;
            }
            case 4: {
                return 5;
            }
            case 5: {
                return 4;
            }
            case 3: {
                return 1;
            }
            case 6: {
                return 7;
            }
        }
        return 0;
    }

    public static short f(int n2) {
        while (n2 < 0) {
            n2 += 360;
        }
        return d[n2 %= 360];
    }

    public static short g(int n2) {
        while (n2 < 0) {
            n2 += 360;
        }
        n2 = (n2 + g) % 360;
        return d[n2];
    }

    public static void a(Graphics graphics, a a2) {
        graphics.setColor(0);
        for (int i2 = 0; i2 < game.a.e; i2 += 15) {
            graphics.fillRect(0, 0, game.a.b, i2);
            graphics.fillRect(0, game.a.c - i2, game.a.b, i2);
            a2.flushGraphics();
        }
    }

    public static void a(Graphics graphics, a a2, j j2) {
        for (int i2 = game.a.e; i2 > 0; i2 -= 15) {
            j2.a(graphics);
            graphics.setColor(0);
            graphics.fillRect(0, 0, game.a.b, i2);
            graphics.fillRect(0, game.a.c - i2, game.a.b, i2);
            a2.flushGraphics();
        }
    }

    public static void b(Graphics graphics, a a2) {
        graphics.setColor(0);
        for (int i2 = 0; i2 < game.a.b; i2 += 15) {
            int n2 = 0;
            int n3 = 0;
            while (n2 < game.a.c) {
                if (n3 % 2 == 0) {
                    graphics.fillRect(0, n2, i2, 15);
                } else {
                    graphics.fillRect(game.a.b - i2, n2, i2, 15);
                }
                n2 += 15;
                ++n3;
            }
            a2.flushGraphics();
        }
    }

    public static final boolean a(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        if (string == null) {
            return true;
        }
        return ab.a(graphics, string, 0, string.length(), n2, n3, n4, n5, n6, n7, bl2);
    }

    public static final boolean a(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean c2) {
        int n10;
        if (string == null) {
            return true;
        }
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n6, n7, n8, n9);
        int n11 = 0;
        if (c2 != '\u0000') {
            graphics.setColor(n4);
        }
        StringBuffer stringBuffer = new StringBuffer();
        n3 = Math.min(n3, string.length());
        block0: for (n10 = 0; n10 < n3; ++n10) {
            char c3;
            int n12 = string.charAt(n10);
            if (n12 == 35) {
                for (n12 = 1; n12 < 7; ++n12) {
                    if (n10 + n12 >= string.length()) {
                        graphics.setColor(n4);
                        continue block0;
                    }
                    char c4 = string.charAt(n10 + n12);
                    c3 = c4;
                    if (c4 < '0' || c3 > 'f') {
                        graphics.setColor(n4);
                        continue block0;
                    }
                    stringBuffer.append(c3);
                }
                n10 += 6;
                c3 = ab.b(stringBuffer.toString(), n4);
                graphics.setColor(c3);
                stringBuffer.delete(0, stringBuffer.length());
                continue;
            }
            c3 = a.charWidth((char)n12);
            if (n12 == 10) {
                n11 = 0;
                n5 += b;
                continue;
            }
            if (n11 + c3 > n8) {
                n11 = 0;
                n5 += b;
            }
            if (n5 > n7 - b) {
                if (n5 >= n7 + n9) break;
                graphics.drawChar((char)n12, n11 + n6, n5, 20);
            }
            n11 += c3;
        }
        ab.a(graphics, nArray);
        return n10 >= string.length();
    }

    public static final int f(String string) {
        if (string == null) {
            return 0;
        }
        int n2 = 0;
        block0: for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 == '#') {
                for (int i3 = 1; i3 < 7; ++i3) {
                    if (i2 + i3 >= string.length() || (c2 = string.charAt(i2 + i3)) < '0' || c2 > 'f') continue block0;
                }
                i2 += 6;
                continue;
            }
            n2 += a.charWidth(c2);
        }
        return n2;
    }

    public static final int a(String string, int n2) {
        if (string == null) {
            return 0;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int n3 = 0;
        int n4 = 1;
        block0: for (int i2 = 0; i2 < string.length(); ++i2) {
            int n5;
            char c2 = string.charAt(i2);
            if (c2 == '#') {
                for (n5 = 1; n5 < 7; ++n5) {
                    if (i2 + n5 >= string.length() || (c2 = string.charAt(i2 + n5)) < '0' || c2 > 'f') continue block0;
                    stringBuffer.append(c2);
                }
                i2 += 6;
                stringBuffer.delete(0, stringBuffer.length());
                continue;
            }
            n5 = a.charWidth(c2);
            if (c2 == '\n') {
                n3 = 0;
                ++n4;
                continue;
            }
            if (n3 + n5 > n2) {
                n3 = 0;
                ++n4;
            }
            n3 += n5;
        }
        return n4;
    }

    private static int b(String object, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            return Integer.parseInt((String)object, 16);
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return n2;
        }
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int[] nArray, int n6) {
        if (nArray == null) {
            return;
        }
        graphics.setColor(0);
        graphics.fillRect(n2, n3, n4, nArray.length + 2);
        if (n6 <= 0) {
            return;
        }
        n4 = (n4 - 2) * n6 / 100;
        n5 = 0;
        ++n3;
        while (n5 < nArray.length) {
            graphics.setColor(nArray[n5]);
            graphics.drawLine(n2 + 1, n3, n2 + n4, n3);
            ++n5;
            ++n3;
        }
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        if (image == null) {
            return;
        }
        if (n4 <= 0 || n5 <= 0 || n4 + 0 > image.getWidth() || n5 + 0 > image.getHeight()) {
            return;
        }
        int[] nArray = ab.a(graphics);
        graphics.clipRect(n6, n7, n8, n9);
        for (n3 = n7; n3 < n7 + n9; n3 += n5) {
            for (int i2 = n6; i2 < n6 + n8; i2 += n4) {
                ab.a(graphics, image, 0, 0, n4, n5, n10, i2, n3, 20);
            }
        }
        ab.a(graphics, nArray);
    }

    public static void c(Graphics graphics, Image image, int n2, int n3, int n4, int n5) {
        ab.a(graphics, image, n2, n3, n4, n5, 0);
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (image == null) {
            return;
        }
        ab.a(graphics, image, 0, 0, image.getWidth(), image.getHeight(), n2, n3, n4, n5, n6);
    }

    public static int d(int n2, int n3) {
        n3 = n2 >> 16 & 0xFF;
        int n4 = n2 >> 8 & 0xFF;
        n2 &= 0xFF;
        n3 = ab.c(n3, 255);
        n4 = ab.c(n4, 255);
        n2 = ab.c(n2, 255);
        return n3 << 16 | n4 << 8 | n2;
    }

    public static void a(Graphics graphics, int n2, int n3, String string, int n4, int n5, int n6) {
        ab.a(graphics, n2, n3, 1, string, n4, n5, n6);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, String string, int n5, int n6, int n7) {
        if (string == null) {
            return;
        }
        graphics.setColor(n2);
        for (n2 = 1; n2 <= n4; ++n2) {
            for (int i2 = -n2; i2 <= n2; ++i2) {
                for (int i3 = -n2; i3 <= n2; ++i3) {
                    if (i2 == 0 && i3 == 0) continue;
                    graphics.drawString(string, n5 + i2, n6 + i3, n7);
                }
            }
        }
        graphics.setColor(n3);
        graphics.drawString(string, n5, n6, n7);
    }

    public static void g(String object) {
        if (object == null) {
            return;
        }
        try {
            GameMIDlet.a.platformRequest((String)object);
            return;
        }
        catch (ConnectionNotFoundException connectionNotFoundException) {
            object = connectionNotFoundException;
            connectionNotFoundException.printStackTrace();
            return;
        }
    }

    static {
        int[] nArray = new int[]{0xFF0000, 65280};
        d = null;
        e = 360;
        f = 0;
        g = 0;
        f = e >> 1;
        g = f >> 1;
        d = new short[e];
        int n2 = e * 10000 / 2 / 31415;
        int n3 = n2 * 1024;
        int n4 = 0;
        for (int i2 = 0; i2 < 360; ++i2) {
            int n5 = n4 / n2;
            ab.d[i2] = (short)n5;
            n4 += (n3 -= n5) / n2;
        }
        ab.d[180] = 0;
        ab.d[270] = -1024;
    }
}

