/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.Point;
import com.xy.GameConfig;
import com.xy.Projectile;
import com.xy.InputManager;
import com.xy.LeafParticle;
import com.xy.GameCanvas;
import com.xy.GameStrings;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Player {
    public static int a;
    public static int b;
    public static short a;
    public static int c;
    public static int d;
    private static int y;
    public static int e;
    public static int f;
    public static int g;
    private static int z;
    public static int h;
    private static short i;
    public static short b;
    public static boolean a;
    public static String a;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    private static int A;
    private static int B;
    private static int C;
    private static LeafParticle[] a;
    private static Vector a;
    private static Vector b;
    public static int[] a;
    public static short c;
    public static short d;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    public static int v;
    public static short e;
    public static boolean b;
    public static short f;
    private static boolean d;
    private static int D;
    private static int E;
    private static int F;
    private static int G;
    private static int H;
    private static int I;
    private static int J;
    private static int K;
    private static int L;
    private static int M;
    public static int w;
    public static int x;
    public static boolean c;
    public static short g;
    public static short h;
    public static Image a;

    public static void a(byte by, int n2, int n3, int n4) {
        c = 0;
        d = 0;
        m = 0;
        com.xy.Player.b((byte)0, n2, n3, n4);
    }

    public static void b(byte by, int n2, int n3, int n4) {
        b = true;
        a = false;
        c = true;
        x = 0;
        G = 0;
        h = by;
        g = by;
        h = 0;
        z = n2;
        c = n3;
        d = n4;
        p = q;
        H = 0;
        b.removeAllElements();
        a.removeAllElements();
    }

    public static void a() {
        e = (short)3;
        f = (short)-1;
    }

    public static void b() {
        int n2;
        h = g;
        --w;
        --x;
        switch (h) {
            case 0: {
                com.xy.Player.f();
                break;
            }
            case 1: {
                com.xy.Player.f();
                com.xy.Player.e();
                ++h;
                h = 0;
                g = (short)5;
                break;
            }
            case 2: {
                com.xy.Player.f();
                com.xy.Player.e();
                ++h;
                h = 0;
                G = 0;
                g = 1;
                break;
            }
            case 3: {
                com.xy.Player.f();
                com.xy.Player.e();
                ++h;
                h = 0;
                g = (short)8;
                break;
            }
            case 4: {
                com.xy.Player.f();
                com.xy.Player.e();
                ++h;
                h = 0;
                G = 0;
                g = (short)3;
                break;
            }
            case 5: {
                com.xy.Player.e();
                if (++h == 1) {
                    com.xy.Player.f();
                    i = 0;
                    H = a == 1 && x > 0 ? -11 : K;
                    d += H;
                    break;
                }
                com.xy.Player.g();
                if (com.xy.Player.a()) break;
                if (h > 2) {
                    ++H;
                }
                d += H;
                if (H <= 1) break;
                h = 0;
                g = (short)10;
                break;
            }
            case 6: {
                com.xy.Player.e();
                com.xy.Player.g();
                if (++h == 1) {
                    H = L;
                    if (i == 2) {
                        H = -7;
                    }
                }
                if (com.xy.Player.a()) break;
                d += H;
                if (++H <= 1) break;
                h = 0;
                g = (short)10;
                break;
            }
            case 8: {
                com.xy.Player.e();
                com.xy.Player.g();
                if (++h == 1) {
                    i = 0;
                    H = J;
                    d += H;
                    break;
                }
                if (com.xy.Player.a()) break;
                if (h > 2) {
                    ++H;
                }
                d += H;
                if (H <= 1) break;
                h = 0;
                g = (short)10;
                break;
            }
            case 9: {
                com.xy.Player.e();
                com.xy.Player.g();
                if (++h == 1) {
                    i = 0;
                    H = I;
                    d += H;
                    ++H;
                    break;
                }
                if (com.xy.Player.a()) break;
                d += H;
                if (++H <= 1) break;
                h = 0;
                g = (short)10;
                break;
            }
            case 10: {
                com.xy.Player.e();
                ++h;
                com.xy.Player.g();
                if (com.xy.Player.a()) break;
                if (h == 1) {
                    d += ++H;
                    break;
                }
                if (++H > 7) {
                    H = 7;
                }
                d += H;
                if (g <= GameConfig.b + 20) break;
                h = 0;
                g = (short)12;
                break;
            }
            case 11: {
                com.xy.Player.g();
                if (++h == 1) {
                    com.xy.SpriteAnimator.e();
                    w = 50;
                    H = M;
                    if (d >= 10) {
                        a = new LeafParticle[10];
                    } else if (d > 0) {
                        a = new LeafParticle[4];
                    }
                    if (a != null) {
                        for (n2 = 0; n2 < a.length; ++n2) {
                            com.xy.Player.SpriteAnimator[n2] = new LeafParticle(f, g);
                        }
                    }
                    if (d == 0) {
                        h = 0;
                        g = (short)12;
                        break;
                    }
                    if ((d = (short)(d - 10)) >= 0) break;
                    d = 0;
                    break;
                }
                if (++H > 7) {
                    H = 7;
                }
                d += H;
                if (g <= GameConfig.b + 20) break;
                h = 0;
                g = (short)12;
                break;
            }
            case 12: {
                if (++h == 1) {
                    H = J;
                    break;
                }
                if (++H > 7) {
                    H = 7;
                    if (g > GameConfig.b + 20) {
                        h = 0;
                        if ((e = (short)(e - 1)) <= 0) {
                            e = 0;
                        }
                        com.xy.GameCanvas.a((byte)20, true);
                    }
                }
                d += H;
                break;
            }
            case 13: {
                ++h;
                com.xy.Player.g();
                d -= 5;
                if (com.xy.GameCanvas.SpriteAnimator == null || com.xy.GameCanvas.Collectible > GameConfig.b / 4) break;
                h = 0;
                g = (short)10;
            }
        }
        if (a != null) {
            for (n2 = 0; n2 < a.length; ++n2) {
                if (a[n2] == null) continue;
                a[n2].a();
            }
        }
        if (a != null) {
            for (n2 = 0; n2 < a.length; ++n2) {
                int[] nArray;
                if (a[n2] == null || (nArray = a[n2].a())[1] >= GameConfig.b + 30) {
                    continue;
                }
                break;
            }
        } else {
            a = null;
        }
        y = com.xy.GameCanvas.b(c);
        e = com.xy.GameCanvas.c(d);
        f = y;
        g = com.xy.GameCanvas.a(e);
    }

    private static boolean a() {
        int n2 = 1;
        if (a == 0 && x > 0) {
            n2 = 2;
        }
        if (i < n2 && (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[0] == 1 || com.xy.InputManager.SpriteAnimator[8] == 1 || com.xy.InputManager.SpriteAnimator[9] == 1) && H > L) {
            i = (short)(i + 1);
            h = 0;
            g = (short)6;
            d += L;
            return true;
        }
        return false;
    }

    private static void e() {
        int n2;
        if (a == 3 && x > 0) {
            for (n2 = 0; n2 < com.xy.GameCanvas.SpriteAnimator.length; ++n2) {
                if (com.xy.GameCanvas.SpriteAnimator[n2] == null || com.xy.GameCanvas.SpriteAnimator[n2].a < 10 || com.xy.GameCanvas.SpriteAnimator[n2].a > 16 || !com.xy.GameCanvas.SpriteAnimator[n2].a(GameConfig.b / 10, 0) || com.xy.GameCanvas.SpriteAnimator[n2].a) continue;
                com.xy.GameCanvas.SpriteAnimator[n2].a = true;
                a.addElement(com.xy.GameCanvas.SpriteAnimator[n2]);
                b.addElement(new Point(c, d));
            }
        }
        for (n2 = 0; n2 < b.size(); ++n2) {
            Point ab2 = (Point)b.elementAt(n2);
            if (ab2.a) continue;
            Projectile c2 = (Projectile)a.elementAt(n2);
            int n3 = c2.b + (c2.e / 2 << 7) / GameConfig.b;
            int n4 = c2.a + (c2.d / 2 << 7) / GameConfig.a;
            Point ab3 = ab2;
            int[] nArray = com.xy.SpriteAnimator.a(ab3.a, ab3.b, n4, n3, 1 * GameConfig.a >> 7);
            ab3.a += nArray[0];
            ab3.b += nArray[1];
            if (ab2.a <= c2.a || ab2.a >= c2.a + (c2.d << 7) / GameConfig.a || ab2.b <= c2.b || ab2.b >= c2.b + (c2.e << 7) / GameConfig.b || c2.b != 0) continue;
            c2.b();
            ab2.a = true;
        }
    }

    public static void c() {
        if (G > 0) {
            d = true;
            h = 0;
            g = (short)6;
            h = (short)6;
            G = -6;
            F = D;
            return;
        }
        d = true;
        h = 0;
        g = (short)6;
        h = (short)6;
        G = 6;
        E = D;
    }

    public static void d() {
        d = true;
        h = 0;
        g = (short)6;
        h = (short)6;
        G = -6;
        F = D;
    }

    private static void f() {
        if (com.xy.InputManager.SpriteAnimator[2] == 1 || com.xy.InputManager.SpriteAnimator[8] == 1) {
            E = 0;
        }
        if (com.xy.InputManager.SpriteAnimator[3] == 1 || com.xy.InputManager.SpriteAnimator[9] == 1) {
            F = 0;
        }
    }

    private static void g() {
        if (!d) {
            if (com.xy.InputManager.SpriteAnimator[2] == -1 || com.xy.InputManager.SpriteAnimator[8] == -1) {
                E = D;
            }
            if (com.xy.InputManager.SpriteAnimator[3] == -1 || com.xy.InputManager.SpriteAnimator[9] == -1) {
                F = D;
            }
            if (com.xy.InputManager.SpriteAnimator[2] == 1 || com.xy.InputManager.SpriteAnimator[8] == 1) {
                z = 0;
                G = -2;
                E = 0;
            }
            if (com.xy.InputManager.SpriteAnimator[2] == 2 || com.xy.InputManager.SpriteAnimator[8] == 2) {
                if (E <= 0) {
                    z = 0;
                    G = -4;
                } else {
                    --E;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[3] == 1 || com.xy.InputManager.SpriteAnimator[9] == 1) {
                z = 1;
                G = 2;
                F = 0;
            }
            if (com.xy.InputManager.SpriteAnimator[3] == 2 || com.xy.InputManager.SpriteAnimator[9] == 2) {
                if (F <= 0) {
                    z = 1;
                    G = 4;
                } else {
                    --F;
                }
            }
            c += G;
            if (G > 0) {
                if (com.xy.GameCanvas.Projectile % 2 == 0) {
                    --G;
                }
            } else if (G < 0 && com.xy.GameCanvas.Projectile % 2 == 0) {
                ++G;
            }
        }
        d = false;
        if (c <= 0) {
            c = 0;
            return;
        }
        if (c >= 128) {
            c = 128;
        }
    }

    public static void a(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        y = com.xy.GameCanvas.b(c);
        e = com.xy.GameCanvas.c(d);
        f = y;
        g = com.xy.GameCanvas.a(e);
        if (x > 0 && com.xy.GameCanvas.InputManager != null) {
            n4 = com.xy.GameCanvas.InputManager.getHeight() / 4;
            com.xy.SpriteAnimator.b(graphics, com.xy.GameCanvas.InputManager, f, g + 5, 0, n4 * (com.xy.GameCanvas.Projectile % 4), com.xy.GameCanvas.InputManager.getWidth(), n4);
        }
        block0 : switch (h) {
            case 0: {
                com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][z * 9][0], GameConfig.a[a][z * 9][1], GameConfig.a[a][z * 9][2], GameConfig.a[a][z * 9][3]);
                a = GameConfig.a[a][z * 9][2];
                b = GameConfig.a[a][z * 9][3];
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][3 + z * 9][0], GameConfig.a[a][3 + z * 9][1], GameConfig.a[a][3 + z * 9][2], GameConfig.a[a][3 + z * 9][3]);
                a = GameConfig.a[a][3 + z * 9][2];
                b = GameConfig.a[a][3 + z * 9][3];
                break;
            }
            case 5: 
            case 6: 
            case 8: {
                switch (h % 3) {
                    case 0: {
                        com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][5 + z * 9][0], GameConfig.a[a][5 + z * 9][1], GameConfig.a[a][5 + z * 9][2], GameConfig.a[a][5 + z * 9][3]);
                        a = GameConfig.a[a][5 + z * 9][2];
                        b = GameConfig.a[a][5 + z * 9][3];
                        break;
                    }
                    case 1: {
                        com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][8 + z * 9][0], GameConfig.a[a][8 + z * 9][1], GameConfig.a[a][8 + z * 9][2], GameConfig.a[a][8 + z * 9][3]);
                        a = GameConfig.a[a][8 + z * 9][2];
                        b = GameConfig.a[a][8 + z * 9][3];
                        break;
                    }
                    case 2: {
                        com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][7 + z * 9][0], GameConfig.a[a][7 + z * 9][1], GameConfig.a[a][7 + z * 9][2], GameConfig.a[a][7 + z * 9][3]);
                        a = GameConfig.a[a][7 + z * 9][2];
                        b = GameConfig.a[a][7 + z * 9][3];
                    }
                }
                break;
            }
            case 9: {
                if (H > K) {
                    switch (h % 3) {
                        case 0: {
                            com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][5 + z * 9][0], GameConfig.a[a][5 + z * 9][1], GameConfig.a[a][5 + z * 9][2], GameConfig.a[a][5 + z * 9][3]);
                            a = GameConfig.a[a][5 + z * 9][2];
                            b = GameConfig.a[a][5 + z * 9][3];
                            break;
                        }
                        case 1: {
                            com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][8 + z * 9][0], GameConfig.a[a][8 + z * 9][1], GameConfig.a[a][8 + z * 9][2], GameConfig.a[a][8 + z * 9][3]);
                            a = GameConfig.a[a][8 + z * 9][2];
                            b = GameConfig.a[a][8 + z * 9][3];
                            break;
                        }
                        case 2: {
                            com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][7 + z * 9][0], GameConfig.a[a][7 + z * 9][1], GameConfig.a[a][7 + z * 9][2], GameConfig.a[a][7 + z * 9][3]);
                            a = GameConfig.a[a][7 + z * 9][2];
                            b = GameConfig.a[a][7 + z * 9][3];
                        }
                    }
                } else {
                    com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][1 + z * 9][0], GameConfig.a[a][1 + z * 9][1], GameConfig.a[a][1 + z * 9][2], GameConfig.a[a][1 + z * 9][3]);
                }
                a = GameConfig.a[a][1 + z * 9][2];
                b = GameConfig.a[a][1 + z * 9][3];
                break;
            }
            case 10: {
                com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][2 + z * 9][0], GameConfig.a[a][2 + z * 9][1], GameConfig.a[a][2 + z * 9][2], GameConfig.a[a][2 + z * 9][3]);
                a = GameConfig.a[a][2 + z * 9][2];
                b = GameConfig.a[a][2 + z * 9][3];
                break;
            }
            case 11: {
                if (w <= 0 || w % 2 != 0) break;
                com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][4 + z * 9][0], GameConfig.a[a][4 + z * 9][1], GameConfig.a[a][4 + z * 9][2], GameConfig.a[a][4 + z * 9][3]);
                a = GameConfig.a[a][4 + z * 9][2];
                b = GameConfig.a[a][4 + z * 9][3];
                break;
            }
            case 12: {
                com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][6 + z * 9][0], GameConfig.a[a][6 + z * 9][1], GameConfig.a[a][6 + z * 9][2], GameConfig.a[a][6 + z * 9][3]);
                a = GameConfig.a[a][6 + z * 9][2];
                b = GameConfig.a[a][6 + z * 9][3];
                break;
            }
            case 13: {
                switch (h % 3) {
                    case 0: {
                        com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][5 + z * 9][0], GameConfig.a[a][5 + z * 9][1], GameConfig.a[a][5 + z * 9][2], GameConfig.a[a][5 + z * 9][3]);
                        a = GameConfig.a[a][5 + z * 9][2];
                        b = GameConfig.a[a][5 + z * 9][3];
                        break block0;
                    }
                    case 1: {
                        com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][8 + z * 9][0], GameConfig.a[a][8 + z * 9][1], GameConfig.a[a][8 + z * 9][2], GameConfig.a[a][8 + z * 9][3]);
                        a = GameConfig.a[a][8 + z * 9][2];
                        b = GameConfig.a[a][8 + z * 9][3];
                        break block0;
                    }
                    case 2: {
                        com.xy.SpriteAnimator.b(graphics, a, f, g, GameConfig.a[a][7 + z * 9][0], GameConfig.a[a][7 + z * 9][1], GameConfig.a[a][7 + z * 9][2], GameConfig.a[a][7 + z * 9][3]);
                        a = GameConfig.a[a][7 + z * 9][2];
                        b = GameConfig.a[a][7 + z * 9][3];
                    }
                }
            }
        }
        if (a != null) {
            for (n4 = 0; n4 < a.length; ++n4) {
                if (a[n4] == null) continue;
                a[n4].a(graphics);
            }
        }
        if (x > 0 && com.xy.GameCanvas.Particle != null) {
            if (GameConfig.a == 176) {
                n4 = com.xy.GameCanvas.Particle.getHeight() / 2;
                com.xy.SpriteAnimator.b(graphics, com.xy.GameCanvas.Particle, f, g + 5, 0, n4 * (com.xy.GameCanvas.Projectile / 2 % 2), com.xy.GameCanvas.Particle.getWidth(), n4);
            } else {
                n4 = com.xy.GameCanvas.Particle.getHeight() / 4;
                com.xy.SpriteAnimator.b(graphics, com.xy.GameCanvas.Particle, f, g + 5, 0, n4 * (com.xy.GameCanvas.Projectile % 4), com.xy.GameCanvas.Particle.getWidth(), n4);
            }
        }
        if (h == 6) {
            if (i == 0 || i == 1) {
                if (com.xy.GameCanvas.LeafParticle != null) {
                    if (GameConfig.a == 176) {
                        n4 = com.xy.GameCanvas.LeafParticle.getWidth();
                        n3 = com.xy.GameCanvas.LeafParticle.getHeight() / 2;
                        com.xy.SpriteAnimator.b(graphics, com.xy.GameCanvas.LeafParticle, f, g + 5, 0, n3 * (com.xy.GameCanvas.Projectile / 2 % 2), n4, n3);
                    } else {
                        n4 = com.xy.GameCanvas.LeafParticle.getWidth() / 2;
                        n3 = com.xy.GameCanvas.LeafParticle.getHeight() / 4;
                        com.xy.SpriteAnimator.b(graphics, com.xy.GameCanvas.LeafParticle, f, g + 5, z * n4, n3 * (com.xy.GameCanvas.Projectile % 4), n4, n3);
                    }
                }
            } else if (i == 2 && com.xy.GameCanvas.SoundManager != null) {
                n4 = com.xy.GameCanvas.SoundManager.getHeight() / 4;
                n3 = com.xy.GameCanvas.SoundManager.getWidth() / 2;
                com.xy.SpriteAnimator.b(graphics, com.xy.GameCanvas.SoundManager, f, g + 5, z * n3, n4 * (com.xy.GameCanvas.Projectile % 4), n3, n4);
            }
        }
        Graphics graphics2 = graphics;
        for (n3 = 0; n3 < b.size(); ++n3) {
            Point ab2 = (Point)b.elementAt(n3);
            if (ab2.a) continue;
            Graphics graphics3 = graphics2;
            Point ab3 = ab2;
            int n5 = com.xy.GameCanvas.b(ab3.a);
            n2 = com.xy.GameCanvas.c(ab3.b);
            n2 = com.xy.GameCanvas.a(n2);
            com.xy.SpriteAnimator.b(graphics3, com.xy.GameCanvas.SpriteData, n5, n2);
        }
        int n6 = g - 26;
        n3 = f;
        graphics2 = graphics;
        n2 = a.length();
        int n7 = n2 * 13;
        if (--j == i - 1) {
            C = -20;
            A = n3;
            B = n6;
        }
        B += C;
        C += 5;
        if (j > 0) {
            if (A + n7 > GameConfig.a) {
                com.xy.SpriteAnimator.a(com.xy.GameCanvas.SaveManager, com.xy.GameStrings.Collectible, graphics2, a, GameConfig.a - n7 - 10, B, 13, 21, 11, 0, 20, 0);
            } else {
                com.xy.SpriteAnimator.a(com.xy.GameCanvas.SaveManager, com.xy.GameStrings.Collectible, graphics2, a, A - 6, B, 13, 21, 11, 0, 20, 0);
            }
        }
        if (B > GameConfig.b) {
            k = 0;
            l = 0;
        }
    }

    static {
        b = (short)10;
        a = "";
        i = 30;
        a = new Vector();
        b = new Vector();
        a = new int[16];
        q = 300;
        r = 12000;
        u = -1;
        e = (short)3;
        f = (short)-1;
        D = 8;
        E = 8;
        F = D;
        I = -19;
        J = -13;
        K = -9;
        L = -5;
        M = -6;
    }
}

