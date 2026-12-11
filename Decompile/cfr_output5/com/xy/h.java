/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.Main;
import com.xy.ac;
import com.xy.x;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class h {
    public static int var_int_a;
    private static int b;
    private static int c;
    private static byte[][] var_byte_arr_arr_a;
    private static Player var_javax_microedition_media_Player_a;

    public final void a() {
        var_byte_arr_arr_a = new byte[ac.var_java_lang_String_arr_a.length][];
        try {
            for (int i2 = 0; i2 < ac.var_java_lang_String_arr_a.length; ++i2) {
                if (ac.var_java_lang_String_arr_a[i2].equals("")) continue;
                h.var_byte_arr_arr_a[i2] = h.a(ac.var_java_lang_String_a + ac.var_java_lang_String_arr_a[i2]);
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    private static byte[] a(String object) {
        System.out.println("sound name = " + (String)object);
        try {
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            object = Main.instance.getClass().getResourceAsStream((String)object);
            while ((n2 = ((InputStream)object).read()) != -1) {
                byteArrayOutputStream.write(n2);
            }
            ((InputStream)object).close();
            return byteArrayOutputStream.toByteArray();
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return null;
        }
    }

    public static void b() {
        try {
            if (var_javax_microedition_media_Player_a == null) {
                return;
            }
            int n2 = var_javax_microedition_media_Player_a.getState();
            if (n2 == 400 || n2 == 200 || n2 == 300) {
                var_javax_microedition_media_Player_a.stop();
                var_javax_microedition_media_Player_a.deallocate();
                b = -1;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(int n2, int n3) {
        try {
            if (n2 == -1 || var_int_a == 0) {
                return;
            }
            c = n2;
            if (c != b) {
                if (var_javax_microedition_media_Player_a != null) {
                    h.b();
                }
                n2 = c;
                try {
                    var_javax_microedition_media_Player_a = null;
                    if (n2 != -1 && !ac.var_java_lang_String_arr_a[n2].equals("") && var_byte_arr_arr_a[n2] != null) {
                        String string = ac.var_java_lang_String_arr_a[n2].substring(ac.var_java_lang_String_arr_a[n2].indexOf(".") + 1);
                        if (string.equals("mid")) {
                            var_javax_microedition_media_Player_a = Manager.createPlayer(new ByteArrayInputStream(var_byte_arr_arr_a[n2]), "audio/midi");
                        } else if (string.equals("wav")) {
                            var_javax_microedition_media_Player_a = Manager.createPlayer(new ByteArrayInputStream(var_byte_arr_arr_a[n2]), "audio/x-wav");
                        }
                        var_javax_microedition_media_Player_a.realize();
                        System.gc();
                    }
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                }
                var_javax_microedition_media_Player_a.prefetch();
                var_javax_microedition_media_Player_a.setLoopCount(n3);
                VolumeControl volumeControl = (VolumeControl)var_javax_microedition_media_Player_a.getControl("VolumeControl");
                switch (var_int_a) {
                    case 0: {
                        volumeControl.setLevel(0);
                        break;
                    }
                    case 1: {
                        volumeControl.setLevel(20);
                        break;
                    }
                    case 2: {
                        volumeControl.setLevel(50);
                        break;
                    }
                    case 3: {
                        volumeControl.setLevel(80);
                    }
                }
            } else {
                if (n3 == 1) {
                    return;
                }
                return;
            }
            var_javax_microedition_media_Player_a.start();
            b = c;
        }
        catch (Exception exception) {
            Exception exception3 = exception;
            exception.printStackTrace();
            x.var_java_lang_String_a = exception3.getMessage();
        }
    }

    static {
        b = -1;
        c = -1;
    }
}

