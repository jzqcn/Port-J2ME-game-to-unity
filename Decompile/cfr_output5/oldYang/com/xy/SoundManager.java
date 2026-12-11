/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.Main;
import com.xy.GameConfig;
import com.xy.GameCanvas;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class SoundManager {
    public static int a;
    private static int b;
    private static int c;
    private static byte[][] a;
    private static Player a;

    public final void a() {
        a = new byte[GameConfig.a.length][];
        try {
            for (int i2 = 0; i2 < GameConfig.a.length; ++i2) {
                if (GameConfig.a[i2].equals("")) continue;
                SoundManager.a[i2] = SoundManager.a(GameConfig.a + GameConfig.a[i2]);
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
            if (a == null) {
                return;
            }
            int n2 = a.getState();
            if (n2 == 400 || n2 == 200 || n2 == 300) {
                a.stop();
                a.deallocate();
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
            if (n2 == -1 || a == 0) {
                return;
            }
            c = n2;
            if (c != b) {
                if (a != null) {
                    SoundManager.b();
                }
                n2 = c;
                try {
                    a = null;
                    if (n2 != -1 && !GameConfig.a[n2].equals("") && a[n2] != null) {
                        String string = GameConfig.a[n2].substring(GameConfig.a[n2].indexOf(".") + 1);
                        if (string.equals("mid")) {
                            a = Manager.createPlayer(new ByteArrayInputStream(a[n2]), "audio/midi");
                        } else if (string.equals("wav")) {
                            a = Manager.createPlayer(new ByteArrayInputStream(a[n2]), "audio/x-wav");
                        }
                        a.realize();
                        System.gc();
                    }
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                }
                a.prefetch();
                a.setLoopCount(n3);
                VolumeControl volumeControl = (VolumeControl)a.getControl("VolumeControl");
                switch (a) {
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
            a.start();
            b = c;
        }
        catch (Exception exception) {
            Exception exception3 = exception;
            exception.printStackTrace();
            GameCanvas.a = exception3.getMessage();
        }
    }

    static {
        b = -1;
        c = -1;
    }
}

