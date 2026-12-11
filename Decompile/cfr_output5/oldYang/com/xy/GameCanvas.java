/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.Main;
import com.xy.TitleScreen;
import com.xy.GameConfig;
import com.xy.Projectile;
import com.xy.InputManager;
import com.xy.SoundManager;
import com.xy.SaveManager;
import com.xy.Boss4Xiaosage;
import com.xy.SmsSender;
import com.xy.Boss3BeeKing;
import com.xy.Boss2DarkMage;
import com.xy.Player;
import com.xy.Boss1Frog;
import com.xy.Boss0Wolf;
import com.xy.Boss7ChickenClaw;
import com.xy.Boss6DesertKing;
import com.xy.Boss5DeepSea;
import com.xy.GameStrings;
import com.xy.TileMap;
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class GameCanvas
extends Canvas
implements Runnable {
    public static String a = "";
    private static GameCanvas a;
    public static boolean a;
    private static Projectile b;
    public static Projectile a;
    private int e;
    private int f;
    private int g;
    private int h;
    private Image[] b;
    private int i;
    private int j;
    public static int a;
    public static int b;
    private int k;
    private static boolean e;
    private SaveManager a;
    private SaveManager b;
    private static SaveManager c;
    private SpriteData a;
    private static SpriteAnimator b;
    private boolean f;
    private SpriteData b;
    private static SpriteAnimator c;
    private SpriteData c;
    public static SpriteAnimator a;
    private TextTyper d;
    private SpriteAnimator d;
    private SpriteData e;
    private SpriteAnimator e;
    private boolean g;
    private SpriteData f;
    private SpriteAnimator f;
    private SpriteData g;
    private SpriteAnimator g;
    private SpriteData h;
    private SpriteAnimator h;
    private Image o;
    private Image p;
    private Image q;
    private Image r;
    private Image s;
    private SpriteData[] a;
    private SpriteAnimator[] a;
    private int[] a;
    private int[] b = new Image[8];
    private int[] c;
    private int[] d;
    private boolean h = true;
    public static boolean b;
    private static int l;
    public static int c;
    private static int m;
    public SoundManager a;
    private int n;
    private boolean i;
    private int o;
    private byte e;
    private byte f;
    private byte g;
    private Thread a;
    public static boolean c;
    private boolean j;
    public static byte a;
    public static byte b;
    private static byte h;
    public static byte c;
    private byte i = false;
    public static byte d;
    private com.xy.SpriteData a;
    private byte j = false;
    private int p;
    private TitleScreen a;
    public static Projectile[] a;
    public static int d;
    public static boolean d;
    private int q;
    public static String[] a;
    private static short a;
    private Boss0Wolf a;
    private Boss1Frog a;
    private Boss2DarkMage a;
    private Boss3BeeKing a;
    private Boss4Xiaosage a;
    private Boss5DeepSea a;
    private Boss6DesertKing a;
    private Boss7ChickenClaw a;
    private int[] e;
    private int[] f;
    private int[] g;
    private boolean[] a = new int[5];
    private int r;
    private int s;
    private int t;
    public static Graphics a;
    private Image t = 1;
    private Image u;
    public static Image a;
    private Image v;
    private static Image w;
    public static Image b;
    private Image x;
    private Image y;
    private Image z;
    private Image A;
    private Image B;
    private Image C;
    private Image D;
    private Image E;
    private Image F;
    private Image G;
    private Image H;
    private Image I;
    private Image J;
    private Image[] c;
    private Image K;
    private Image L;
    public static Image c;
    public static Image d;
    public static Image e;
    public static Image f;
    public static Image g;
    public static Image h;
    private Image M;
    private Image N;
    private Image O;
    private Image P;
    public static Image[] a;
    public static Image i;
    public static Image j;
    private static Image Q;
    private static Image R;
    private static Image S;
    public static Image k;
    public static Image l;
    private static Image T;
    public static Image m;
    private static Image U;
    public static Image n;

    public GameCanvas() {
        this.b = new int[5];
        this.c = new int[5];
        this.d = new int[5];
        this.a = new SoundManager();
        this.e = new int[10];
        this.f = new int[10];
        this.g = new int[10];
        this.a = new boolean[10];
        this.c = new Image[3];
        a = this;
        this.setFullScreenMode(true);
        a = 0;
        this.c();
        this.d();
        c = new SaveManager("xyyoption");
        int n2 = c.a();
        if (n2 == 0) {
            com.xy.SoundManager.SpriteAnimator = 2;
            c.a(com.xy.SpriteAnimator.a(com.xy.SoundManager.SpriteAnimator));
            c.a(GameConfig.g);
            c.a(GameConfig.h);
        } else {
            byte[] byArray = c.a(1);
            com.xy.SoundManager.SpriteAnimator = com.xy.SpriteAnimator.a(byArray);
            byArray = c.a(2);
            GameConfig.g[0] = byArray[0];
            GameConfig.g[1] = byArray[1];
            GameConfig.g[2] = byArray[2];
            GameConfig.g[3] = byArray[3];
            GameConfig.g[4] = byArray[4];
            GameConfig.h = c.a(3);
        }
        System.out.println("Integer.MAX_VALUE = 2147483647");
    }

    private void c() {
        this.a = new SaveManager("xyyscore");
        int n2 = this.a.a();
        if (n2 == 0) {
            byte[] byArray = new byte[64];
            int n3 = 0;
            for (int i2 = 0; i2 < GameConfig.b.length; ++i2) {
                byte[] byArray2 = com.xy.SpriteAnimator.a(GameConfig.b[i2]);
                byArray[n3++] = byArray2[0];
                byArray[n3++] = byArray2[1];
                byArray[n3++] = byArray2[2];
                byArray[n3++] = byArray2[3];
            }
            this.a.a(byArray);
            this.a.a(com.xy.SpriteAnimator.a(0));
            return;
        }
        byte[] byArray = this.a.a(1);
        int n4 = 0;
        for (int i3 = 0; i3 < GameConfig.b.length; ++i3) {
            int n5;
            byte[] byArray3 = new byte[4];
            byte[] byArray4 = byArray3;
            byArray3[0] = byArray[n4++];
            byArray4[1] = byArray[n4++];
            byArray4[2] = byArray[n4++];
            byArray4[3] = byArray[n4++];
            GameConfig.b[i3] = n5 = com.xy.SpriteAnimator.a(byArray4);
        }
        com.xy.Player.SmsSender = com.xy.SpriteAnimator.a(this.a.a(2));
    }

    private void d() {
        int n2;
        this.b = new SaveManager("xyygame");
        int n3 = this.b.a();
        if (n3 == 0) {
            this.b.a(GameConfig.f);
            this.b.a(GameConfig.d);
            this.b.a(GameConfig.e);
            return;
        }
        byte[] byArray = this.b.a(1);
        byte[] byArray2 = this.b.a(2);
        byte[] byArray3 = this.b.a(3);
        for (n2 = 0; n2 < byArray.length; ++n2) {
            GameConfig.f[n2] = byArray[n2];
        }
        for (n2 = 0; n2 < byArray2.length; ++n2) {
            GameConfig.d[n2] = byArray2[n2];
        }
        GameConfig.e[0] = byArray3[0];
    }

    public final void a() {
        this.a = new Thread(this);
        this.a.start();
    }

    protected final void keyPressed(int n2) {
        com.xy.InputManager.a(n2);
    }

    protected final void keyReleased(int n2) {
        com.xy.InputManager.b(n2);
    }

    protected final void pointerPressed(int n2, int n3) {
        GameCanvas x2;
        int n4;
        if (a != 14 && a != 18 && a != 15) {
            if (n2 < 100 && n3 > 580) {
                n4 = -6;
                x2 = this;
                com.xy.InputManager.a(n4);
            }
            if (n2 > GameConfig.a - 100 && n3 > 580) {
                n4 = -7;
                x2 = this;
                com.xy.InputManager.a(n4);
            }
        }
        switch (a) {
            case 8: 
            case 12: 
            case 13: 
            case 17: 
            case 19: 
            case 20: 
            case 21: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 46: {
                if (n3 > 580) break;
                n4 = -5;
                x2 = this;
                com.xy.InputManager.a(n4);
                break;
            }
            case 9: 
            case 16: 
            case 25: 
            case 26: 
            case 27: 
            case 31: 
            case 32: 
            case 33: 
            case 34: {
                for (n2 = 0; n2 < this.g; ++n2) {
                    if (n3 <= this.f + n2 * this.e || n3 >= this.f + (n2 + 1) * this.e) continue;
                    this.f = (byte)n2;
                    if (this.e != this.f) continue;
                    n4 = -5;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                }
                break;
            }
            case 28: 
            case 29: 
            case 30: 
            case 50: 
            case 51: {
                if (n3 < GameConfig.b / 2) {
                    n4 = -3;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    break;
                }
                n4 = -4;
                x2 = this;
                com.xy.InputManager.a(n4);
                break;
            }
            case 23: {
                if (n2 < GameConfig.a / 2) {
                    n4 = -2;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    break;
                }
                n4 = -1;
                x2 = this;
                com.xy.InputManager.a(n4);
                break;
            }
            case 10: {
                if (n3 > 160 && n3 < 245) {
                    if (GameConfig.f[0] != 1) break;
                    this.f = 0;
                    if (this.e != this.f) break;
                    n4 = -5;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    break;
                }
                if (n3 < 330) {
                    if (GameConfig.f[1] != 1) break;
                    this.f = 1;
                    if (this.e != this.f) break;
                    n4 = -5;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    break;
                }
                if (n3 < 415) {
                    if (GameConfig.f[2] != 1) break;
                    this.f = (byte)2;
                    if (this.e != this.f) break;
                    n4 = -5;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    break;
                }
                if (n3 >= 500 || GameConfig.f[3] != 1) break;
                this.f = (byte)3;
                if (this.e != this.f) break;
                n4 = -5;
                x2 = this;
                com.xy.InputManager.a(n4);
                break;
            }
            case 11: {
                if (n2 > 134 && n2 < 200) {
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (n3 <= 121 + n2 * 48 || n3 >= 121 + (n2 + 1) * 48 || GameConfig.d[n2 << 1] == 0) continue;
                        this.f = (byte)(n2 << 1);
                        if (this.e != this.f) continue;
                        n4 = -5;
                        x2 = this;
                        com.xy.InputManager.a(n4);
                    }
                } else {
                    if (n2 >= 266) break;
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (n3 <= 121 + n2 * 48 || n3 >= 121 + (n2 + 1) * 48 || GameConfig.d[(n2 << 1) + 1] == 0) continue;
                        this.f = (byte)((n2 << 1) + 1);
                        if (this.e != this.f) continue;
                        n4 = -5;
                        x2 = this;
                        com.xy.InputManager.a(n4);
                    }
                }
                break;
            }
            case 14: 
            case 15: 
            case 18: {
                if (GameConfig.a && n2 > 290) {
                    if (n3 < 75) {
                        n4 = 42;
                        x2 = this;
                        com.xy.InputManager.a(n4);
                    } else if (n3 < 150) {
                        n4 = 35;
                        x2 = this;
                        com.xy.InputManager.a(n4);
                    } else if (n3 < 225) {
                        n4 = 48;
                        x2 = this;
                        com.xy.InputManager.a(n4);
                    }
                }
                if (n3 > 580 && n2 > 0 && n2 < 110) {
                    n4 = -2;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    this.h |= 1;
                    break;
                }
                if (n3 > 555 && n2 > 140 && n2 < 240) {
                    n4 = -5;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    this.h |= 4;
                    break;
                }
                if (n3 > 580 && n2 > 220) {
                    n4 = -1;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    this.h |= 2;
                    break;
                }
                if (n3 > 0 && n3 < 60 && n2 > 120 && n2 < 240) {
                    n4 = -7;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    this.h |= 8;
                    break;
                }
                if (n3 > 410 && n3 < 580 && n2 > 0 && n2 < 110) {
                    n4 = 49;
                    x2 = this;
                    com.xy.InputManager.a(n4);
                    this.h |= 0x10;
                    break;
                }
                if (n3 <= 410 || n3 >= 580 || n2 <= 220) break;
                n4 = 51;
                x2 = this;
                com.xy.InputManager.a(n4);
                this.h |= 0x20;
            }
        }
        this.e = this.f;
    }

    protected final void pointerReleased(int n2, int n3) {
        switch (a) {
            case 14: 
            case 18: {
                this.f();
            }
        }
    }

    public final void showNotify() {
        System.out.println("-= showNotify =-");
        if (c && a != 0 && a != 39) {
            c = (byte)38;
            a = (byte)38;
        }
        c = false;
    }

    public final void hideNotify() {
        System.out.println("-= hideNotify =-");
        c = true;
        com.xy.SoundManager.b();
        if (c != 38) {
            b = a;
        }
        com.xy.InputManager.b();
    }

    private void e() {
        if (Runtime.getRuntime().freeMemory() < 30000L) {
            System.gc();
        }
        ++c;
        block0 : switch (a) {
            case 79: {
                return;
            }
            case 0: {
                GameCanvas x2 = this;
                if (x2.a == null) {
                    x2.a = new TitleScreen(x2);
                    x2.a.a();
                }
                if (x2.a != null) {
                    x2.a.a();
                }
                return;
            }
            case 2: {
                GameCanvas x3;
                GameCanvas x4 = x3 = this;
                x3.F = com.xy.SpriteAnimator.a(GameConfig.a + "p15");
                if (GameConfig.a != 128) {
                    x4.y = com.xy.SpriteAnimator.a(GameConfig.a + "p8");
                    x4.E = com.xy.SpriteAnimator.a(GameConfig.a + "p14");
                }
                x4.G = com.xy.SpriteAnimator.a(GameConfig.a + "p16");
                x4.H = com.xy.SpriteAnimator.a(GameConfig.a + "p17");
                x4.I = com.xy.SpriteAnimator.a(GameConfig.a + "p18");
                GameCanvas x5 = x4;
                x4.b = new TextTyper();
                int[] nArray = new int[]{};
                x5.b.a(GameConfig.a + "failed.dat", null, nArray);
                Image[] imageArray = new Image[1];
                Image[] imageArray2 = imageArray;
                imageArray[0] = com.xy.SpriteAnimator.a(GameConfig.a + "failed");
                x5.b.a(0, imageArray2[0]);
                c = new GameRenderer(x5.b);
                c.a(false);
                if (GameConfig.a != 128 && GameConfig.a != 176 && GameConfig.a != 208 && (GameConfig.a == 240 || GameConfig.a == 360)) {
                    T = com.xy.SpriteAnimator.a(GameConfig.a + "bar0");
                    m = com.xy.SpriteAnimator.a(GameConfig.a + "bar1");
                    U = com.xy.SpriteAnimator.a(GameConfig.a + "bar2");
                    n = com.xy.SpriteAnimator.a(GameConfig.a + "bar3");
                    x4.K = com.xy.SpriteAnimator.a(GameConfig.a + "p22");
                    x4.L = com.xy.SpriteAnimator.a(GameConfig.a + "p23");
                }
                Q = com.xy.SpriteAnimator.a(GameConfig.a + "bmf1");
                R = com.xy.SpriteAnimator.a(GameConfig.a + "bmf2");
                S = com.xy.SpriteAnimator.a(GameConfig.a + "bmf3");
                k = com.xy.SpriteAnimator.a(GameConfig.a + "bmf4");
                l = com.xy.SpriteAnimator.a(GameConfig.a + "softkey");
                x3.g();
                x3.d.b(0);
                x3.d.a(false);
                com.xy.GameCanvas.a((byte)6, true);
                return;
            }
            case 6: {
                GameCanvas x6 = this;
                if (++m == 1) {
                    if (TitleScreen.a != null) {
                        TitleScreen.a.a();
                        TitleScreen.a = null;
                    }
                    TitleScreen.a = null;
                }
                com.xy.SpriteAnimator.a(-1, 2);
                if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                    com.xy.GameCanvas.a((byte)8, true);
                    break;
                }
                if (x6.d.c() == 28) {
                    x6.d.b(true);
                    com.xy.GameCanvas.a((byte)8, true);
                }
                x6.a.a(GameConfig.a[13], -1);
                return;
            }
            case 8: {
                GameCanvas x7 = this;
                if (++m == 1) {
                    if (TitleScreen.a != null) {
                        TitleScreen.a.a();
                        TitleScreen.a = null;
                    }
                    TitleScreen.a = null;
                    if (x7.d == null) {
                        x7.g();
                    }
                    x7.d.a(0);
                    x7.d.b(1);
                    x7.d.c(0);
                    x7.d.b(false);
                    x7.d.a(true);
                    if (GameConfig.a != 128 && x7.y == null) {
                        x7.y = com.xy.SpriteAnimator.a(GameConfig.a + "p8");
                    }
                }
                if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                    com.xy.GameCanvas.a((byte)9, true);
                }
                x7.a.a(GameConfig.a[13], -1);
                return;
            }
            case 9: {
                GameCanvas x8 = this;
                x8.a.a(GameConfig.a[13], -1);
                x8.R();
                if (++m == 1) {
                    a = 0;
                    x8.t = null;
                    x8.u = null;
                    x8.y = null;
                    x8.o();
                    com.xy.Player.a();
                    if (x8.d == null) {
                        x8.g();
                    }
                    x8.d.a(2);
                    x8.d.a(false);
                    x8.d.c(12);
                    x8.e = x8.f = 0;
                    System.gc();
                    break;
                }
                com.xy.GameCanvas.r();
                com.xy.SpriteAnimator.a(0, -1);
                if (x8.i) {
                    x8.a(GameConfig.b.length);
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        switch (x8.f) {
                            case 0: {
                                com.xy.GameCanvas.a((byte)10, true);
                                break block0;
                            }
                            case 1: {
                                com.xy.GameCanvas.a((byte)34, true);
                                break block0;
                            }
                            case 2: {
                                com.xy.GameCanvas.a((byte)23, true);
                                break block0;
                            }
                            case 3: {
                                com.xy.GameCanvas.a((byte)25, true);
                                break block0;
                            }
                            case 4: {
                                x8.i = 0;
                                com.xy.GameCanvas.a((byte)27, true);
                                break block0;
                            }
                            case 5: {
                                com.xy.GameCanvas.a((byte)30, true);
                                break block0;
                            }
                            case 6: {
                                com.xy.GameCanvas.a((byte)33, true);
                            }
                        }
                    }
                }
                return;
            }
            case 22: {
                GameCanvas x9 = this;
                if (++m == 1) {
                    x9.e = x9.f = 0;
                }
                com.xy.SpriteAnimator.a(0, 3);
                x9.R();
                if (x9.i) {
                    x9.a(2);
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        switch (x9.f) {
                            case 0: {
                                com.xy.GameCanvas.a((byte)24, true);
                                break;
                            }
                            case 1: {
                                com.xy.GameCanvas.a((byte)23, true);
                            }
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)9, true);
                    }
                }
                x9.a.a(GameConfig.a[13], -1);
                return;
            }
            case 23: {
                this.s();
                return;
            }
            case 25: {
                GameCanvas x10 = this;
                if (++m == 1) {
                    x10.e = x10.f = 0;
                }
                com.xy.SpriteAnimator.a(0, 3);
                x10.R();
                if (x10.i) {
                    x10.a(GameConfig.c.length);
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        switch (x10.f) {
                            case 0: {
                                if (++com.xy.SoundManager.SpriteAnimator > 3) {
                                    com.xy.SoundManager.SpriteAnimator = 0;
                                }
                                com.xy.GameCanvas.b();
                                break;
                            }
                            case 1: {
                                GameConfig.h[0] = (byte)((GameConfig.h[0] + 1) % 2);
                                com.xy.GameCanvas.b();
                                break;
                            }
                            case 2: {
                                com.xy.GameCanvas.a((byte)26, true);
                            }
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)9, true);
                    }
                }
                com.xy.SoundManager.b();
                return;
            }
            case 26: {
                GameCanvas x11 = this;
                if (++m == 1) {
                    x11.e = x11.f = 1;
                }
                com.xy.SpriteAnimator.a(0, 3);
                x11.R();
                if (x11.i) {
                    x11.a(2);
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        switch (x11.f) {
                            case 0: {
                                com.xy.GameCanvas.a((byte)25, true);
                                x11.W();
                                break;
                            }
                            case 1: {
                                com.xy.GameCanvas.a((byte)25, true);
                            }
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)25, true);
                    }
                }
                x11.a.a(GameConfig.a[13], -1);
                return;
            }
            case 27: {
                GameCanvas x12 = this;
                if (++m == 1) {
                    x12.e = x12.f = 0;
                }
                com.xy.SpriteAnimator.a(0, 3);
                x12.R();
                if (x12.i) {
                    x12.a(2);
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        switch (x12.f) {
                            case 0: {
                                com.xy.GameCanvas.a((byte)28, true);
                                break;
                            }
                            case 1: {
                                com.xy.GameCanvas.a((byte)29, true);
                            }
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        switch (x12.i) {
                            case 0: {
                                com.xy.GameCanvas.a((byte)9, true);
                                break;
                            }
                            case 1: {
                                com.xy.GameCanvas.a((byte)16, true);
                            }
                        }
                    }
                }
                if (x12.i == 0) {
                    x12.a.a(GameConfig.a[13], -1);
                }
                return;
            }
            case 28: {
                GameCanvas x13 = this;
                if (++m == 1) {
                    x13.e = x13.f = 0;
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(-1, 3);
                x13.R();
                if (x13.i) {
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)27, true);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                if (x13.i == 0) {
                    x13.a.a(GameConfig.a[13], -1);
                }
                return;
            }
            case 29: {
                GameCanvas x14 = this;
                if (++m == 1) {
                    x14.e = x14.f = 0;
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(-1, 3);
                x14.R();
                if (x14.i) {
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)27, true);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                if (x14.i == 0) {
                    x14.a.a(GameConfig.a[13], -1);
                }
                return;
            }
            case 30: {
                GameCanvas x15 = this;
                if (++m == 1) {
                    x15.e = x15.f = 0;
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(-1, 3);
                x15.R();
                if (x15.i) {
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)9, true);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                x15.a.a(GameConfig.a[13], -1);
                return;
            }
            case 33: {
                GameCanvas x16 = this;
                if (++m == 1) {
                    if (GameConfig.a == 128) {
                        if (x16.u == null) {
                            x16.u = com.xy.SpriteAnimator.a(GameConfig.a + "g/3");
                        }
                    } else if (x16.u == null) {
                        x16.u = com.xy.SpriteAnimator.a(GameConfig.a + "g/7");
                    }
                    com.xy.SoundManager.b();
                    break;
                }
                if (com.xy.InputManager.SpriteAnimator[6] == 1) {
                    com.xy.GameCanvas.a((byte)39, true);
                }
                if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                    com.xy.GameCanvas.a((byte)9, true);
                }
                return;
            }
            case 39: {
                GameCanvas x17 = this;
                if (++m == 1) {
                    if (x17.t == null) {
                        x17.t = com.xy.SpriteAnimator.a(GameConfig.a + "g/last");
                        break;
                    }
                } else {
                    if (com.xy.InputManager.SpriteAnimator[6] == 1) {
                        x17.j = true;
                        a = true;
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        x17.j = true;
                        a = false;
                    }
                }
                return;
            }
            case 34: {
                GameCanvas x18 = this;
                if (++m == 1) {
                    x18.e = x18.f = 1;
                }
                com.xy.SpriteAnimator.a(0, 3);
                x18.R();
                if (x18.i) {
                    x18.a(2);
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        switch (x18.f) {
                            case 0: {
                                x18.j = true;
                                a = true;
                                break;
                            }
                            case 1: {
                                com.xy.GameCanvas.a((byte)9, true);
                            }
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)9, true);
                    }
                }
                com.xy.SoundManager.b();
                return;
            }
            case 38: {
                GameCanvas x19 = this;
                com.xy.SpriteAnimator.a(0, -1);
                if (++m == 1) {
                    com.xy.SoundManager.b();
                } else if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                    com.xy.GameCanvas.a(b, false);
                }
                com.xy.SoundManager.b();
                return;
            }
            case 10: {
                this.t();
                return;
            }
            case 11: {
                this.u();
                return;
            }
            case 12: {
                GameCanvas x20 = this;
                if (++m == 1) {
                    x20.g = true;
                    if (x20.e == null) {
                        x20.h();
                    }
                    x20.a = null;
                    if (GameConfig.a == 128) {
                        x20.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[d / 2], 20, 25, 90);
                    } else if (GameConfig.a == 176) {
                        x20.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[d / 2], 34, 65, 112);
                    } else if (GameConfig.a == 208) {
                        x20.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[d / 2], 44, 80, 132);
                    } else if (GameConfig.a == 240) {
                        x20.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[d / 2], 54, 108, 132);
                    } else if (GameConfig.a == 320) {
                        x20.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[d / 2], 54, 84, 204);
                    } else if (GameConfig.a == 360) {
                        x20.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[d / 2], 66, 216, 218);
                    }
                    x20.a.a(22);
                    x20.a.b(2);
                    x20.n();
                    if (x20.B == null) {
                        x20.B = com.xy.SpriteAnimator.a(GameConfig.a + "p11");
                    }
                    if (x20.D == null) {
                        x20.D = com.xy.SpriteAnimator.a(GameConfig.a + "p13");
                    }
                    if (x20.C == null && GameConfig.a != 128) {
                        x20.C = com.xy.SpriteAnimator.a(GameConfig.a + "p12");
                    }
                    x20.o = -360;
                    com.xy.SpriteAnimator.b();
                } else {
                    com.xy.SpriteAnimator.a(0, 2);
                    ++x20.o;
                    if (x20.o > 170) {
                        x20.o = -550;
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        e = false;
                        com.xy.GameCanvas.a((byte)13, true);
                    }
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        if (x20.a.a()) {
                            e = false;
                            com.xy.GameCanvas.a((byte)13, true);
                        } else if (x20.g && x20.a.a == 2) {
                            x20.g = false;
                            if (x20.e != null) {
                                x20.e.a(1);
                                x20.e.b(0);
                            }
                        }
                    }
                }
                x20.a.a(GameConfig.a[14], -1);
                return;
            }
            case 13: {
                GameCanvas x21 = this;
                com.xy.SpriteAnimator.a(0, -1);
                if (++m == 1) {
                    x21.n();
                    if (x21.e != null) {
                        x21.e.a();
                        x21.e = null;
                    }
                    x21.e = null;
                    x21.B = null;
                    x21.C = null;
                    x21.D = null;
                    x21.w();
                    byte by = d;
                    GameCanvas x22 = x21;
                    x21.q = 0;
                    d = false;
                    x22.h = true;
                    b = false;
                    l = 0;
                    d = by;
                    GameCanvas x23 = x22;
                    if (x23.x == null) {
                        x23.x = com.xy.SpriteAnimator.a(GameConfig.a + "p6");
                    }
                    if (x23.M == null) {
                        x23.M = com.xy.SpriteAnimator.a(GameConfig.a + "p31");
                    }
                    if (c == null && GameConfig.a != 128) {
                        c = com.xy.SpriteAnimator.a(GameConfig.a + "p25");
                    }
                    if (d == null) {
                        d = com.xy.SpriteAnimator.a(GameConfig.a + "p26");
                    }
                    if (e == null && GameConfig.a != 128 && GameConfig.a != 176) {
                        e = com.xy.SpriteAnimator.a(GameConfig.a + "p27");
                    }
                    if (f == null && GameConfig.a != 128) {
                        f = com.xy.SpriteAnimator.a(GameConfig.a + "p28");
                    }
                    if (g == null && GameConfig.a != 128) {
                        g = com.xy.SpriteAnimator.a(GameConfig.a + "p29");
                    }
                    if (a == null) {
                        a = com.xy.SpriteAnimator.a(GameConfig.a + "e4_1");
                    }
                    if (w == null) {
                        w = com.xy.SpriteAnimator.a(GameConfig.a + "p4");
                    }
                    if (b == null) {
                        b = com.xy.SpriteAnimator.a(GameConfig.a + "p5");
                    }
                    if (h == null) {
                        h = com.xy.SpriteAnimator.a(GameConfig.a + "p30");
                    }
                    if (x23.b[0] == null) {
                        x23.b[0] = com.xy.SpriteAnimator.a(GameConfig.a + "leftkey_0");
                    }
                    if (x23.b[1] == null) {
                        x23.b[1] = com.xy.SpriteAnimator.a(GameConfig.a + "leftkey_1");
                    }
                    if (x23.b[2] == null) {
                        x23.b[2] = com.xy.SpriteAnimator.a(GameConfig.a + "ok_key_0");
                    }
                    if (x23.b[3] == null) {
                        x23.b[3] = com.xy.SpriteAnimator.a(GameConfig.a + "ok_key_1");
                    }
                    if (x23.b[4] == null) {
                        x23.b[4] = com.xy.SpriteAnimator.a(GameConfig.a + "pause_0");
                    }
                    if (x23.b[5] == null) {
                        x23.b[5] = com.xy.SpriteAnimator.a(GameConfig.a + "pause_1");
                    }
                    if (x23.b[6] == null) {
                        x23.b[6] = com.xy.SpriteAnimator.a(GameConfig.a + "leftkey_2");
                    }
                    if (x23.b[7] == null) {
                        x23.b[7] = com.xy.SpriteAnimator.a(GameConfig.a + "leftkey_3");
                    }
                    switch (d) {
                        case 0: 
                        case 1: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_0"));
                                com.xy.TileMap.a(GameConfig.a + "stage_0.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 2880 * GameConfig.b / 320;
                            break;
                        }
                        case 2: 
                        case 3: {
                            com.xy.TileMap.a();
                            com.xy.TileMap.SpriteAnimator = 2880 * GameConfig.b / 320;
                            break;
                        }
                        case 4: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_" + d / 2));
                                com.xy.TileMap.a(GameConfig.a + "stage_2_0.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 2976 * GameConfig.b / 320;
                            break;
                        }
                        case 5: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_" + d / 2));
                                com.xy.TileMap.a(GameConfig.a + "stage_2_1.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 2976 * GameConfig.b / 320;
                            break;
                        }
                        case 6: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_" + d / 2));
                                com.xy.TileMap.a(GameConfig.a + "stage_3_0.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 2976 * GameConfig.b / 320;
                            break;
                        }
                        case 7: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_" + d / 2));
                                com.xy.TileMap.a(GameConfig.a + "stage_3_1.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 2976 * GameConfig.b / 320;
                            break;
                        }
                        case 8: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_" + d / 2));
                                com.xy.TileMap.a(GameConfig.a + "stage_4_0.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 3200 * GameConfig.b / 320;
                            break;
                        }
                        case 9: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_" + d / 2));
                                com.xy.TileMap.a(GameConfig.a + "stage_4_1.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 3200 * GameConfig.b / 320;
                            break;
                        }
                        case 10: 
                        case 11: {
                            com.xy.TileMap.a();
                            com.xy.TileMap.SpriteAnimator = 3520 * GameConfig.b / 320;
                            break;
                        }
                        case 12: 
                        case 13: {
                            if (com.xy.TileMap.SpriteAnimator == null) {
                                com.xy.TileMap.a();
                                com.xy.TileMap.a(com.xy.SpriteAnimator.a(GameConfig.a + "stage_6"));
                                com.xy.TileMap.a(GameConfig.a + "stage_6.bin", true);
                                com.xy.TileMap.a(GameConfig.a, GameConfig.b);
                            }
                            com.xy.TileMap.SpriteAnimator = 3680 * GameConfig.b / 320;
                            break;
                        }
                        case 14: 
                        case 15: {
                            com.xy.TileMap.a();
                            com.xy.TileMap.SpriteAnimator = 3840 * GameConfig.b / 320;
                            com.xy.TileMap.SpriteAnimator = 3840 * GameConfig.b / 320;
                            break;
                        }
                        default: {
                            com.xy.TileMap.SpriteAnimator = 4000 * GameConfig.b / 320;
                        }
                    }
                    System.out.println("Maps.mapHeight = " + com.xy.TileMap.SpriteAnimator);
                    x23 = x22;
                    x22.J = null;
                    x23.O = null;
                    x23.P = null;
                    if (x23.N == null) {
                        x23.N = com.xy.SpriteAnimator.a(GameConfig.a + "view_" + d / 2);
                    }
                    switch (d) {
                        case 2: 
                        case 3: {
                            x23.c[0] = com.xy.SpriteAnimator.a(GameConfig.a + "leaf0");
                            x23.c[1] = com.xy.SpriteAnimator.a(GameConfig.a + "leaf1");
                            x23.c[2] = com.xy.SpriteAnimator.a(GameConfig.a + "leaf2");
                            com.xy.SpriteAnimator.a();
                            break;
                        }
                        case 6: 
                        case 7: {
                            x23.J = com.xy.SpriteAnimator.a(GameConfig.a + "p19");
                            break;
                        }
                        case 10: {
                            x23.O = com.xy.SpriteAnimator.a(GameConfig.a + "view_5_0");
                            break;
                        }
                        case 11: {
                            x23.O = com.xy.SpriteAnimator.a(GameConfig.a + "view_5_0");
                            x23.P = com.xy.SpriteAnimator.a(GameConfig.a + "view_5_1");
                        }
                    }
                    x22.k();
                    x22.p();
                    x22.q();
                    com.xy.TileMap.SpriteData = 0;
                    Projectile c2 = com.xy.GameCanvas.a(com.xy.Player.Particle);
                    if (c2 != null) {
                        int n2 = c2.a + (c2.d << 7) / GameConfig.a / 2;
                        int n3 = 1;
                        if (n2 > 64) {
                            n3 = 0;
                        }
                        if (e) {
                            com.xy.Player.b((byte)0, n3, n2, c2.b + 2);
                        } else {
                            com.xy.Player.a((byte)0, n3, n2, c2.b + 2);
                        }
                        com.xy.Player.b();
                    }
                    switch (com.xy.Player.Particle) {
                        case -1: {
                            d = 2 * com.xy.TileMap.SpriteAnimator - GameConfig.b;
                            break;
                        }
                        case -3: 
                        case -2: {
                            d = com.xy.GameCanvas.c(c2.b) - GameConfig.b * 9 / 10;
                            break;
                        }
                        case -4: {
                            d = 0;
                        }
                    }
                    if (d < 0) {
                        d = 0;
                    }
                    com.xy.GameCanvas.S();
                    System.gc();
                    if (d == 5) {
                        x21.a = new Boss2DarkMage(80);
                    }
                    x21.a.a(GameConfig.a[12], 1);
                } else {
                    com.xy.Player.b();
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        com.xy.GameCanvas.a((byte)14, true);
                    }
                }
                com.xy.GameCanvas.S();
                return;
            }
            case 14: {
                GameCanvas x24 = this;
                com.xy.SpriteAnimator.a(-1, 1);
                h = (byte)14;
                if (++m == 1) {
                    b = null;
                    a = null;
                    b = com.xy.GameCanvas.a(-4);
                    a = com.xy.GameCanvas.a(-5);
                    com.xy.Player.LeafParticle = 1;
                    com.xy.Player.Boss2DarkMage = com.xy.Player.q;
                } else {
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)16, true);
                    }
                    if (d == 0 && com.xy.Player.Particle == -1 && m == 2 && GameConfig.g[0] == 0) {
                        GameConfig.g[0] = 1;
                        com.xy.GameCanvas.b();
                        com.xy.GameCanvas.a((byte)40, true);
                    }
                    if (c % 16 == 0) {
                        --com.xy.Player.Boss2DarkMage;
                    }
                    if (com.xy.Player.Boss2DarkMage <= 0) {
                        com.xy.GameCanvas.a((byte)19, true);
                        com.xy.Player.Boss2DarkMage = 0;
                        com.xy.Player.SoundManager = 0;
                        com.xy.Player.LeafParticle = (short)12;
                    }
                    if (GameConfig.a) {
                        if (com.xy.InputManager.SpriteAnimator[7] == 1) {
                            com.xy.GameCanvas.a((byte)17, true);
                        }
                        if (com.xy.InputManager.SpriteAnimator[12] == 1) {
                            com.xy.Player.Collectible = (short)(com.xy.Player.Collectible + 100);
                        }
                        if (com.xy.InputManager.SpriteAnimator[13] == 1) {
                            com.xy.Player.InputManager = (short)(com.xy.Player.InputManager + 1);
                        }
                    }
                    if (d == 5 && x24.a != null) {
                        x24.a.a();
                    }
                    com.xy.Player.b();
                    com.xy.GameCanvas.X();
                    if (a != null && com.xy.Player.Collectible < com.xy.GameCanvas.SpriteAnimator.SpriteData && a != 18) {
                        com.xy.GameCanvas.a((byte)15, true);
                    }
                    if (b != null && com.xy.Player.Collectible < com.xy.GameCanvas.SpriteData.TextTyper && a != null && com.xy.Player.Collectible > com.xy.GameCanvas.SpriteAnimator.SpriteData && com.xy.Player.Projectile) {
                        com.xy.Player.Projectile = false;
                        com.xy.Player.LeafParticle = (short)13;
                    }
                }
                com.xy.GameCanvas.S();
                x24.v();
                return;
            }
            case 15: {
                GameCanvas x25 = this;
                if (++m == 1) {
                    System.gc();
                } else {
                    if (d % 2 == 0) {
                        com.xy.Player.SpriteAnimator = true;
                        if (m > 32) {
                            com.xy.GameCanvas.a((byte)17, true);
                        }
                    } else {
                        if ((d -= 3) < 0) {
                            d = 0;
                        }
                        if (m == 22) {
                            GameCanvas x26 = x25;
                            c = null;
                            x26.x = null;
                            f = null;
                            com.xy.GameCanvas.SpriteAnimator[4] = null;
                            com.xy.GameCanvas.SpriteAnimator[5] = null;
                            com.xy.GameCanvas.SpriteAnimator[6] = null;
                            com.xy.GameCanvas.SpriteAnimator[8] = null;
                            com.xy.GameCanvas.SpriteAnimator[9] = null;
                            com.xy.GameCanvas.SpriteAnimator[11] = null;
                            com.xy.GameCanvas.SpriteAnimator[12] = null;
                            com.xy.GameCanvas.SpriteAnimator[13] = null;
                            com.xy.GameCanvas.SpriteAnimator[15] = null;
                            System.gc();
                        }
                        if (m == 23) {
                            switch (d) {
                                case 1: {
                                    x25.a = new Boss0Wolf(80);
                                    break;
                                }
                                case 3: {
                                    x25.a = new Boss1Frog(80);
                                    break;
                                }
                                case 5: {
                                    break;
                                }
                                case 7: {
                                    x25.a = new Boss3BeeKing(80);
                                    break;
                                }
                                case 9: {
                                    x25.a = new Boss4Xiaosage(80);
                                    break;
                                }
                                case 11: {
                                    x25.a = new Boss5DeepSea(80);
                                    break;
                                }
                                case 13: {
                                    x25.a = new Boss6DesertKing(80);
                                    break;
                                }
                                case 15: {
                                    x25.a = new Boss7ChickenClaw(80);
                                }
                            }
                            com.xy.GameCanvas.a((byte)18, true);
                        }
                    }
                    com.xy.Player.b();
                    com.xy.GameCanvas.X();
                }
                com.xy.GameCanvas.S();
                if (d % 2 == 0) {
                    x25.a.a(GameConfig.a[11], 1);
                    break;
                }
                x25.a.a(GameConfig.a[8], 1);
                return;
            }
            case 40: {
                GameCanvas x27 = this;
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(0, -1);
                x27.R();
                if (x27.i) {
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        com.xy.GameCanvas.a((byte)14, false);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                return;
            }
            case 41: {
                GameCanvas x28 = this;
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(0, -1);
                x28.R();
                if (x28.i) {
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        com.xy.GameCanvas.a((byte)14, false);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                return;
            }
            case 42: {
                GameCanvas x29 = this;
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(0, -1);
                x29.R();
                if (x29.i) {
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        com.xy.GameCanvas.a((byte)14, false);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                return;
            }
            case 43: {
                GameCanvas x30 = this;
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                    x30.i();
                }
                if (x30.f.c() == 10) {
                    com.xy.GameCanvas.a((byte)14, false);
                }
                return;
            }
            case 44: {
                GameCanvas x31 = this;
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                }
                com.xy.SpriteAnimator.a(0, -1);
                x31.R();
                if (x31.i) {
                    if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                        com.xy.GameCanvas.a((byte)14, false);
                    }
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                }
                return;
            }
            case 45: {
                GameCanvas x32 = this;
                x32.R();
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                    break;
                }
                if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                    x32.O();
                }
                if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                    com.xy.SpriteAnimator.c();
                }
                if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                    com.xy.SpriteAnimator.d();
                }
                return;
            }
            case 46: {
                GameCanvas x33 = this;
                com.xy.SpriteAnimator.a(0, -1);
                x33.R();
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                    break;
                }
                if (x33.i && (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1)) {
                    com.xy.GameCanvas.a((byte)11, true);
                }
                return;
            }
            case 47: {
                GameCanvas x34 = this;
                com.xy.SpriteAnimator.a(0, -1);
                x34.n = 0;
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                } else if (x34.getHeight() > x34.getWidth()) {
                    com.xy.GameCanvas.a(b, false);
                }
                com.xy.SoundManager.b();
                return;
            }
            case 50: {
                GameCanvas x35 = this;
                x35.R();
                com.xy.SpriteAnimator.a(-1, 3);
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                    GameConfig.j[0] = (byte)(GameConfig.j[0] + 1);
                    x35.V();
                    break;
                }
                if (x35.i) {
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                    if (com.xy.SpriteAnimator.a()) {
                        com.xy.SpriteAnimator.a(0, 3);
                        if (com.xy.InputManager.SpriteAnimator[6] == 1) {
                            com.xy.GameCanvas.a((byte)53, true);
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)8, true);
                    }
                }
                return;
            }
            case 51: {
                GameCanvas x36 = this;
                x36.R();
                com.xy.SpriteAnimator.a(-1, 3);
                if (++m == 1) {
                    com.xy.SpriteAnimator.b();
                    if (b != 53) {
                        GameConfig.j[0] = (byte)(GameConfig.j[0] + 1);
                    }
                    x36.V();
                    break;
                }
                if (x36.i) {
                    if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                        com.xy.SpriteAnimator.c();
                    }
                    if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                        com.xy.SpriteAnimator.d();
                    }
                    if (com.xy.SpriteAnimator.a()) {
                        com.xy.SpriteAnimator.a(0, 3);
                        if (com.xy.InputManager.SpriteAnimator[6] == 1) {
                            com.xy.GameCanvas.a((byte)54, true);
                        }
                    }
                    if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                        com.xy.GameCanvas.a((byte)8, true);
                    }
                }
                return;
            }
            case 52: {
                this.x();
                return;
            }
            case 53: {
                this.y();
                return;
            }
            case 54: {
                this.z();
                return;
            }
            case 55: {
                this.A();
                return;
            }
            case 56: {
                this.B();
                return;
            }
            case 57: {
                this.C();
                return;
            }
            case 58: {
                this.D();
                return;
            }
            case 16: {
                this.E();
                return;
            }
            case 31: {
                this.F();
                return;
            }
            case 17: {
                this.G();
                return;
            }
            case 18: {
                this.H();
                return;
            }
            case 19: {
                this.I();
                return;
            }
            case 20: {
                this.J();
                return;
            }
            case 32: {
                this.K();
                return;
            }
            case 21: {
                this.L();
                return;
            }
            case 35: {
                this.N();
                return;
            }
            case 36: {
                this.P();
                return;
            }
            case 37: {
                this.Q();
                return;
            }
            case 24: {
                ++m;
            }
        }
    }

    protected final void paint(Graphics object) {
        a = object;
        switch (a) {
            case 79: {
                object = a;
                com.xy.SpriteAnimator.b((Graphics)object, 1161469);
                ((Graphics)object).setColor(0);
                ((Graphics)object).drawString("= " + a, 0, 40, 20);
                return;
            }
            case 0: {
                Graphics graphics = a;
                object = this;
                if (((GameCanvas)object).a != null) {
                    ((GameCanvas)object).a.a(graphics);
                }
                return;
            }
            case 2: {
                object = a;
                com.xy.SpriteAnimator.b((Graphics)object, 0xFFFFFF);
                com.xy.SpriteAnimator.b((Graphics)object, "加载中...", GameConfig.a >> 1, (GameConfig.b >> 1) - 10, 0, -1, 33);
                return;
            }
            case 6: {
                Graphics graphics = a;
                object = this;
                com.xy.SpriteAnimator.b(graphics, 6149375);
                if (((GameCanvas)object).d.c() >= 8) {
                    super.d(graphics);
                }
                graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                if (((GameCanvas)object).d != null) {
                    ((GameCanvas)object).d.a(graphics, 0, 0);
                    ((GameCanvas)object).d.a();
                }
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 8: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                if (c % 15 <= 7) {
                    if (GameConfig.a == 128) {
                        com.xy.SpriteAnimator.b(graphics, "按确定键继续", GameConfig.a / 2, GameConfig.b - 10, 0xFFFFFF, -1, 33);
                        com.xy.SpriteAnimator.b(graphics, "按确定键继续", GameConfig.a / 2, GameConfig.b - 11, 0, -1, 33);
                        break;
                    }
                    if (GameConfig.b == 320) {
                        com.xy.SpriteAnimator.b(graphics, ((GameCanvas)object).y, GameConfig.a >> 1, 280);
                        break;
                    }
                    com.xy.SpriteAnimator.b(graphics, ((GameCanvas)object).y, GameConfig.a >> 1, GameConfig.b * 75 / 100);
                }
                return;
            }
            case 9: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                int[] nArray = new int[2];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, GameConfig.b - 5);
                    nArray[0] = -50;
                    nArray[1] = 15;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 204);
                    if (GameConfig.b.length == 6) {
                        nArray[1] = nArray[1] + 20;
                    }
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 204);
                    nArray[0] = 5;
                    nArray[1] = 35;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 230, 260);
                    nArray[0] = 40;
                    nArray[1] = 80;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 240);
                    nArray[0] = 11;
                    nArray[1] = 51;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 190;
                }
                super.a(graphics, "主菜单", nArray[0]);
                int[] nArray2 = new int[]{0, 1, 0, 0, 0, 0, 0, 0, 0};
                super.a(graphics, GameConfig.b, nArray[1], nArray2);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 22: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                int[] nArray = new int[2];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, GameConfig.b - 5);
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 204);
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 11;
                    nArray[1] = 90;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 260);
                    nArray[0] = 40;
                    nArray[1] = 136;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 240);
                    nArray[0] = 40;
                    nArray[1] = 136;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 124;
                    nArray[1] = 265;
                }
                super.a(graphics, "排行榜", nArray[0]);
                String[] stringArray = new String[]{"QQ排行榜", "排行榜"};
                int[] nArray3 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray3);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 23: {
                this.e(a);
                return;
            }
            case 25: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                int[] nArray = new int[2];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, 120);
                    nArray[0] = 25;
                    nArray[1] = 50;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 140);
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 16;
                    nArray[1] = 90;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 180);
                    nArray[0] = 80;
                    nArray[1] = 136;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 180);
                    nArray[0] = 42;
                    nArray[1] = 108;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 280;
                }
                super.a(graphics, "设置", nArray[0]);
                String[] stringArray = new String[GameConfig.c.length];
                switch (com.xy.SoundManager.SpriteAnimator) {
                    case 0: {
                        stringArray[0] = GameConfig.d[2] + " 关";
                        break;
                    }
                    case 1: {
                        stringArray[0] = GameConfig.d[2] + " 小";
                        break;
                    }
                    case 2: {
                        stringArray[0] = GameConfig.d[2] + " 中";
                        break;
                    }
                    case 3: {
                        stringArray[0] = GameConfig.d[2] + " 大";
                    }
                }
                stringArray[1] = GameConfig.h[0] == 1 ? GameConfig.c[1] + " 开" : GameConfig.c[1] + " 关";
                stringArray[2] = GameConfig.c[2];
                int[] nArray4 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray4);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 26: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                int[] nArray = new int[4];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, 128);
                    if (GameConfig.b == 128) {
                        nArray[0] = 5;
                        nArray[1] = 28;
                        nArray[2] = 48;
                        nArray[3] = 75;
                    } else {
                        nArray[0] = 25;
                        nArray[1] = 48;
                        nArray[2] = 68;
                        nArray[3] = 95;
                    }
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 160);
                    nArray[1] = 65;
                    nArray[2] = 88;
                    nArray[3] = 123;
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 21;
                    nArray[1] = 69;
                    nArray[2] = 89;
                    nArray[3] = 125;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 121;
                    nArray[2] = 143;
                    nArray[3] = 176;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 200);
                    nArray[0] = 32;
                    nArray[1] = 70;
                    nArray[2] = 92;
                    nArray[3] = 133;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 175;
                    nArray[2] = 226;
                    nArray[3] = 338;
                }
                super.a(graphics, "重置游戏", nArray[0]);
                super.a(graphics, "删除所有", nArray[1]);
                super.a(graphics, "游戏数据?", nArray[2]);
                String[] stringArray = new String[]{"是", "否"};
                int[] nArray5 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[3], nArray5);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 27: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).i) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                    }
                }
                int[] nArray = new int[2];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, 110);
                    nArray[0] = 25;
                    nArray[1] = 63;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 130);
                    nArray[1] = 88;
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 16;
                    nArray[1] = 88;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 144;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 160);
                    nArray[0] = 52;
                    nArray[1] = 114;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 119;
                    nArray[1] = 290;
                }
                super.a(graphics, "帮助", nArray[0]);
                String[] stringArray = new String[]{"操作说明", "角色特技"};
                int[] nArray6 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray6);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 28: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).i) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                    }
                }
                int n2 = 0;
                if (GameConfig.a == 128) {
                    n2 = 10;
                } else if (GameConfig.a == 176) {
                    n2 = 9;
                } else if (GameConfig.a == 208) {
                    n2 = 8;
                } else if (GameConfig.a == 240) {
                    n2 = 40;
                } else if (GameConfig.a == 320) {
                    n2 = 13;
                } else if (GameConfig.a == 360) {
                    n2 = 119;
                }
                super.a(graphics, "操作说明", n2);
                super.a(graphics, GameConfig.f);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 29: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).i) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                    }
                }
                int n3 = 0;
                if (GameConfig.a == 128) {
                    n3 = 10;
                } else if (GameConfig.a == 176) {
                    n3 = 9;
                } else if (GameConfig.a == 208) {
                    n3 = 8;
                } else if (GameConfig.a == 240) {
                    n3 = 40;
                } else if (GameConfig.a == 320) {
                    n3 = 13;
                } else if (GameConfig.a == 360) {
                    n3 = 119;
                }
                super.a(graphics, "角色特技", n3);
                super.a(graphics, GameConfig.b);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 30: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                int n4 = 0;
                if (GameConfig.a == 128) {
                    n4 = 10;
                } else if (GameConfig.a == 176) {
                    n4 = 9;
                } else if (GameConfig.a == 208) {
                    n4 = 8;
                } else if (GameConfig.a == 240) {
                    n4 = 40;
                } else if (GameConfig.a == 320) {
                    n4 = 13;
                } else if (GameConfig.a == 360) {
                    n4 = 119;
                }
                super.a(graphics, "关于", n4);
                super.a(graphics, com.xy.GameStrings.InputManager);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 33: {
                Graphics graphics = a;
                object = this;
                com.xy.SpriteAnimator.b(graphics, 0);
                com.xy.SpriteAnimator.b(graphics, "确认退出", GameConfig.a / 2, GameConfig.b / 2, 0xFFFFFF, -1, 17);
                if (((GameCanvas)object).u != null) {
                    int n5 = ((GameCanvas)object).u.getWidth();
                    int n6 = ((GameCanvas)object).u.getHeight() / 4;
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).u, 0, GameConfig.b - n6, 0, 0, n5, n6);
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).u, GameConfig.a - n5, GameConfig.b - n6, 0, n6, n5, n6);
                }
                return;
            }
            case 39: {
                Graphics graphics = a;
                object = this;
                if (((GameCanvas)object).t != null) {
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).t, 0, 0);
                } else {
                    com.xy.SpriteAnimator.b(graphics, 0);
                    com.xy.SpriteAnimator.b(graphics, "更多精彩游戏", GameConfig.a / 2, GameConfig.b / 2 - 35, 0xFFFFFF, -1, 17);
                    com.xy.SpriteAnimator.b(graphics, "尽在游戏频道", GameConfig.a / 2, GameConfig.b / 2 - 10, 0xFFFFFF, -1, 17);
                    com.xy.SpriteAnimator.b(graphics, "wap.d.cn", GameConfig.a / 2, GameConfig.b / 2 + 15, 0xFFFFFF, -1, 17);
                }
                if (((GameCanvas)object).u != null) {
                    int n7 = ((GameCanvas)object).u.getWidth();
                    int n8 = ((GameCanvas)object).u.getHeight() / 4;
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).u, 0, GameConfig.b - n8, 0, n8 * 2, n7, n8);
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).u, GameConfig.a - n7, GameConfig.b - n8, 0, n8 * 3, n7, n8);
                }
                return;
            }
            case 34: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).c(graphics);
                int[] nArray = new int[2];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, 128);
                    nArray[0] = 35;
                    nArray[1] = 80;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 160);
                    nArray[0] = 66;
                    nArray[1] = 119;
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 160, 160);
                    nArray[0] = 66;
                    nArray[1] = 119;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 123;
                    nArray[1] = 180;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 160);
                    nArray[0] = 90;
                    nArray[1] = 125;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 225;
                    nArray[1] = 318;
                }
                com.xy.SpriteAnimator.b(graphics, "退出游戏并", GameConfig.a / 2 + ((GameCanvas)object).n, nArray[0], 9136484, -1, 17);
                com.xy.SpriteAnimator.b(graphics, "访问网络?", GameConfig.a / 2 + ((GameCanvas)object).n, nArray[0] + com.xy.SpriteAnimator.GameRenderer.getHeight(), 9136484, -1, 17);
                String[] stringArray = new String[]{"是", "否"};
                int[] nArray7 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray7);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 38: {
                object = a;
                com.xy.SpriteAnimator.b((Graphics)object, 0);
                com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, (Graphics)object, "暂停", GameConfig.a >> 1, (GameConfig.b >> 1) - 25, 20, 20, 9, 0, 17, 0);
                com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, (Graphics)object, "回到游戏", GameConfig.a >> 1, (GameConfig.b >> 1) + 15, 20, 20, 9, 0, 17, 0);
                com.xy.SpriteAnimator.a((Graphics)object, 0xFFFFFF);
                return;
            }
            case 10: {
                this.f(a);
                return;
            }
            case 11: {
                this.g(a);
                return;
            }
            case 12: {
                Graphics graphics = a;
                object = this;
                int[][] nArrayArray = new int[][]{{62, 150}, {223, 106}, {308, 137}, {423, 123}};
                if (GameConfig.a == 360) {
                    nArrayArray[0][0] = 94;
                    nArrayArray[0][1] = 255;
                    nArrayArray[1][0] = 333;
                    nArrayArray[1][1] = 180;
                    nArrayArray[2][0] = 460;
                    nArrayArray[2][1] = 232;
                    nArrayArray[3][0] = 630;
                    nArrayArray[3][1] = 210;
                }
                com.xy.SpriteAnimator.b(graphics, 15058605);
                com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).D, 0, 0);
                com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).B, ((GameCanvas)object).o + nArrayArray[0][0], nArrayArray[0][1]);
                com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).B, ((GameCanvas)object).o + nArrayArray[1][0], nArrayArray[1][1]);
                com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).B, ((GameCanvas)object).o + nArrayArray[2][0], nArrayArray[2][1]);
                com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).B, ((GameCanvas)object).o + nArrayArray[3][0], nArrayArray[3][1]);
                graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                ((GameCanvas)object).e.a(graphics, 0, 0);
                ((GameCanvas)object).e.a();
                ((GameCanvas)object).a.a(graphics);
                com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).C, 0, 0);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 13: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, com.xy.GameStrings.SpriteAnimator[d / 2], GameConfig.a >> 1, (GameConfig.b >> 1) - 44, 25, 25, 11, 0, 17, 0);
                if (d % 2 == 0) {
                    com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "上篇", GameConfig.a >> 1, GameConfig.b >> 1, 25, 25, 11, 0, 17, 0);
                } else {
                    com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "下篇", GameConfig.a >> 1, GameConfig.b >> 1, 25, 25, 11, 0, 17, 0);
                }
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 14: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                super.a(graphics, ((GameCanvas)object).h);
                return;
            }
            case 15: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                if (d % 2 == 0) {
                    super.h(graphics);
                    break;
                }
                super.a(graphics, ((GameCanvas)object).h);
                return;
            }
            case 40: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                int n9 = 40;
                if (GameConfig.a == 128) {
                    n9 = 11;
                } else if (GameConfig.a == 176) {
                    n9 = 6;
                } else if (GameConfig.a == 208) {
                    n9 = 11;
                } else if (GameConfig.a == 240) {
                    n9 = 40;
                } else if (GameConfig.a == 320) {
                    n9 = 12;
                } else if (GameConfig.a == 360) {
                    n9 = 123;
                }
                super.a(graphics, "操作说明", n9);
                super.a(graphics, GameConfig.d);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 41: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                int n10 = 0;
                if (GameConfig.a == 128) {
                    n10 = 11;
                } else if (GameConfig.a == 176) {
                    n10 = 9;
                } else if (GameConfig.a == 208) {
                    n10 = 11;
                } else if (GameConfig.a == 240) {
                    n10 = 40;
                } else if (GameConfig.a == 320) {
                    n10 = 12;
                } else if (GameConfig.a == 360) {
                    n10 = 123;
                }
                super.a(graphics, "操作说明", n10);
                super.a(graphics, GameConfig.e);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 42: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                int n11 = 40;
                if (GameConfig.a == 128) {
                    n11 = 11;
                } else if (GameConfig.a == 176) {
                    n11 = 9;
                } else if (GameConfig.a == 208) {
                    n11 = 11;
                } else if (GameConfig.a == 240) {
                    n11 = 40;
                } else if (GameConfig.a == 320) {
                    n11 = 12;
                } else if (GameConfig.a == 360) {
                    n11 = 123;
                }
                super.a(graphics, "特技说明", n11);
                super.a(graphics, GameConfig.b);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 43: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                if (GameConfig.a == 240) {
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).M, 0, 0);
                } else if (GameConfig.a == 360) {
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).M, 0, 0);
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).M, 240, 0);
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).M, 0, 320);
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).M, 240, 320);
                }
                if (((GameCanvas)object).f != null) {
                    if (((GameCanvas)object).f.c() > 0) {
                        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                        int n12 = 0;
                        int n13 = 0;
                        if (GameConfig.a == 240) {
                            n12 = GameConfig.b / 6 + 18;
                            n13 = 33;
                        } else if (GameConfig.a == 360) {
                            n12 = 0 + (GameConfig.b / 6 + 69);
                            n13 = 72;
                        }
                        if (c % 2 == 0) {
                            graphics.setColor(16711541);
                            graphics.fillRect(0, n12, GameConfig.a, n13);
                            graphics.setColor(16765782);
                            graphics.fillRect(0, n12 + 11, GameConfig.a, n13 / 3);
                        } else {
                            graphics.setColor(16765782);
                            graphics.fillRect(0, n12, GameConfig.a, n13);
                            graphics.setColor(16711541);
                            graphics.fillRect(0, n12 + 11, GameConfig.a, n13 / 3);
                        }
                    }
                    if (GameConfig.a == 240) {
                        ((GameCanvas)object).f.a(graphics, 0, 0);
                    } else if (GameConfig.a == 360) {
                        ((GameCanvas)object).f.a(graphics, 0, 104);
                    }
                    ((GameCanvas)object).f.a();
                }
                return;
            }
            case 44: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                super.a(graphics, com.xy.GameStrings.Particle);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 45: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                String string = com.xy.GameStrings.LeafParticle;
                if (com.xy.Player.Collectible >= 50) {
                    string = com.xy.GameStrings.SoundManager;
                }
                super.a(graphics, string);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 46: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).g(graphics);
                super.a(graphics, com.xy.GameStrings.Boss);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 47: {
                Graphics graphics = a;
                object = this;
                graphics.setClip(0, 0, GameConfig.b, GameConfig.b);
                graphics.setColor(0);
                graphics.fillRect(0, 0, GameConfig.b, GameConfig.b);
                com.xy.SpriteAnimator.a(graphics, com.xy.GameStrings.LightningBolt, ((Displayable)object).getWidth() / 4, 25, ((Displayable)object).getWidth() / 2, 150, 0xFFFFFF);
                return;
            }
            case 50: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                String string = "";
                super.a(graphics, string);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 51: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                String string = "";
                super.a(graphics, string);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 52: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                super.a(graphics, com.xy.GameStrings.SmsSender);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 53: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                super.a(graphics, com.xy.GameStrings.GameEntity);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 54: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                super.a(graphics, com.xy.GameStrings.GameEntity);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 55: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                super.a(graphics, com.xy.GameStrings.GameEntity);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 56: {
                Graphics graphics = a;
                object = this;
                if (GameConfig.j[0] >= 5) {
                    super.c(graphics);
                } else {
                    super.k(graphics);
                }
                super.a(graphics, com.xy.GameStrings.SaveManager);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 57: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                super.a(graphics, com.xy.GameStrings.Boss3BeeKing);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 58: {
                Graphics graphics = a;
                object = this;
                switch (((GameCanvas)object).k) {
                    case 0: {
                        super.c(graphics);
                        break;
                    }
                    case 1: {
                        super.k(graphics);
                        break;
                    }
                    case 2: {
                        super.k(graphics);
                    }
                }
                super.a(graphics, com.xy.GameStrings.Boss4Xiaosage);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 16: {
                this.i(a);
                return;
            }
            case 31: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                int[] nArray = new int[3];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, 128);
                    nArray[0] = 25;
                    nArray[1] = 45;
                    nArray[2] = 75;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 120);
                    nArray[1] = 76;
                    nArray[2] = 106;
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 50;
                    nArray[1] = 74;
                    nArray[2] = 105;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 121;
                    nArray[2] = 176;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 170);
                    nArray[0] = 47;
                    nArray[1] = 82;
                    nArray[2] = 117;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 125;
                    nArray[1] = 213;
                    nArray[2] = 298;
                }
                super.a(graphics, "回主菜单", nArray[0]);
                super.a(graphics, "是否确定?", nArray[1]);
                String[] stringArray = new String[]{"是", "否"};
                int[] nArray8 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[2], nArray8);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 17: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                if (d % 2 == 0) {
                    super.h(graphics);
                }
                int[] nArray = new int[4];
                if (GameConfig.a == 128) {
                    nArray[0] = 35;
                    nArray[1] = 55;
                    nArray[2] = 85;
                    nArray[3] = 105;
                } else if (GameConfig.a == 176) {
                    nArray[0] = 40;
                    nArray[1] = 80;
                    nArray[2] = 120;
                    nArray[3] = 160;
                } else if (GameConfig.a == 208) {
                    nArray[0] = 40;
                    nArray[1] = 80;
                    nArray[2] = 120;
                    nArray[3] = 160;
                } else if (GameConfig.a == 240) {
                    nArray[0] = 80;
                    nArray[1] = 125;
                    nArray[2] = 170;
                    nArray[3] = 215;
                } else if (GameConfig.a == 320) {
                    nArray[0] = 56;
                    nArray[1] = 84;
                    nArray[2] = 135;
                    nArray[3] = 188;
                } else if (GameConfig.a == 360) {
                    nArray[0] = 180;
                    nArray[1] = 225;
                    nArray[2] = 270;
                    nArray[3] = 315;
                }
                com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, com.xy.GameStrings.SpriteAnimator[d / 2], GameConfig.a >> 1, nArray[0], 25, 25, 11, 0, 17, 0);
                if (d % 2 == 0) {
                    com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "上篇", GameConfig.a >> 1, nArray[1], 25, 25, 11, 0, 17, 0);
                } else {
                    com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "下篇", GameConfig.a >> 1, nArray[1], 25, 25, 11, 0, 17, 0);
                }
                com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "通关", GameConfig.a >> 1, nArray[2], 25, 25, 11, 0, 17, 0);
                if (((GameCanvas)object).p > 10 && com.xy.Player.SmsTask > com.xy.Player.SpriteAnimator[d] && ((GameCanvas)object).p % 6 < 3) {
                    com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "新纪录", GameConfig.a >> 1, nArray[3], 25, 25, 11, 0, 17, 0);
                }
                return;
            }
            case 18: {
                Graphics graphics = a;
                object = this;
                com.xy.SpriteAnimator.b(graphics, 0xFFFFFF);
                super.q(graphics);
                Graphics graphics2 = graphics;
                Object object2 = object;
                if (((GameCanvas)object2).h) {
                    switch (d) {
                        case 5: {
                            com.xy.SpriteAnimator.a(graphics2, GameConfig.a / 2, GameConfig.b / 2, 16417601, 16567140);
                            break;
                        }
                        case 7: {
                            com.xy.SpriteAnimator.a(graphics2, GameConfig.a, GameConfig.b / 2, 16417601, 16567140);
                            break;
                        }
                        case 11: {
                            com.xy.SpriteAnimator.a(graphics2, GameConfig.a / 2, 0, 16417601, 16567140);
                            break;
                        }
                        case 3: 
                        case 15: {
                            com.xy.SpriteAnimator.a(graphics2, GameConfig.a, 50, 16417601, 16567140);
                            break;
                        }
                        case 9: {
                            com.xy.SpriteAnimator.a(graphics2, 60, 0, 16417601, 16567140);
                        }
                    }
                }
                if (b && (d == 5 || d == 7 || d == 11 || d == 3 || d == 9 || d == 15)) {
                    if (c % 4 < 2) {
                        com.xy.SpriteAnimator.b(graphics2, 0);
                    } else {
                        com.xy.SpriteAnimator.b(graphics2, 0xFF0000);
                    }
                }
                if (d == 5) {
                    ((GameCanvas)object).a.b(graphics);
                }
                com.xy.TileMap.b(0 + a, com.xy.TileMap.Projectile + b);
                graphics2 = graphics;
                object2 = object;
                if (((GameCanvas)object2).h) {
                    switch (d) {
                        case 1: {
                            com.xy.SpriteAnimator.a(graphics2, GameConfig.a / 2, 0, 16417601, 16567140);
                            break;
                        }
                        case 13: {
                            com.xy.SpriteAnimator.a(graphics2, 60, 0, 16417601, 16567140);
                        }
                    }
                }
                if (b && (d == 1 || d == 13)) {
                    if (c % 4 < 2) {
                        com.xy.SpriteAnimator.b(graphics2, 0);
                    } else {
                        com.xy.SpriteAnimator.b(graphics2, 0xFF0000);
                    }
                }
                com.xy.GameCanvas.a(graphics);
                switch (d) {
                    case 1: {
                        ((GameCanvas)object).a.a(graphics);
                        break;
                    }
                    case 3: {
                        ((GameCanvas)object).a.b(graphics);
                        break;
                    }
                    case 5: {
                        ((GameCanvas)object).a.e(graphics);
                        break;
                    }
                    case 7: {
                        ((GameCanvas)object).a.b(graphics);
                        break;
                    }
                    case 9: {
                        ((GameCanvas)object).a.b(graphics);
                        break;
                    }
                    case 11: {
                        ((GameCanvas)object).a.b(graphics);
                        break;
                    }
                    case 13: {
                        ((GameCanvas)object).a.b(graphics);
                        break;
                    }
                    case 15: {
                        ((GameCanvas)object).a.b(graphics);
                    }
                }
                com.xy.Player.a(graphics);
                com.xy.GameCanvas.b(graphics);
                com.xy.GameCanvas.p(graphics);
                com.xy.GameCanvas.l(graphics);
                com.xy.GameCanvas.m(graphics);
                com.xy.GameCanvas.n(graphics);
                com.xy.GameCanvas.o(graphics);
                com.xy.GameCanvas.r(graphics);
                super.a(graphics, ((GameCanvas)object).h);
                return;
            }
            case 19: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, "时间到!", (GameConfig.a >> 1) + 10, GameConfig.b >> 1, 25, 25, 11, 0, 17, 0);
                return;
            }
            case 20: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                if (com.xy.Player.Boss2DarkMage <= 0) {
                    String string = "时间到!";
                    com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, string, (GameConfig.a >> 1) + 10, GameConfig.b >> 1, 25, 25, 11, 0, 17, 0);
                } else {
                    graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                    c.a(graphics, 0, 0);
                    c.a();
                }
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 32: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).k(graphics);
                int[] nArray = new int[2];
                if (GameConfig.a == 128) {
                    super.b(graphics, 120, 128);
                    nArray[0] = 34;
                    nArray[1] = 58;
                } else if (GameConfig.a == 176) {
                    super.b(graphics, 160, 120);
                } else if (GameConfig.a == 208) {
                    super.b(graphics, 180, 180);
                    nArray[0] = 51;
                    nArray[1] = 90;
                } else if (GameConfig.a == 240) {
                    super.b(graphics, 220, 160);
                    nArray[0] = 90;
                    nArray[1] = 144;
                } else if (GameConfig.a == 320) {
                    super.b(graphics, 260, 140);
                    nArray[0] = 63;
                    nArray[1] = 115;
                } else if (GameConfig.a == 360) {
                    super.b(graphics, 320, 430);
                    nArray[0] = 125;
                    nArray[1] = 282;
                }
                super.a(graphics, "游戏结束", nArray[0]);
                String[] stringArray = new String[]{"重新挑战", "回主菜单"};
                int[] nArray9 = new int[]{0, 0, 0};
                super.a(graphics, stringArray, nArray[1], nArray9);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 21: {
                this.j(a);
                return;
            }
            case 35: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).j(graphics);
                graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                int n14 = 0;
                if (GameConfig.a == 240) {
                    n14 = 175;
                } else if (GameConfig.a == 320) {
                    n14 = 175;
                } else if (GameConfig.a == 360) {
                    n14 = 310;
                }
                ((GameCanvas)object).g.a(graphics, GameConfig.a >> 1, n14);
                ((GameCanvas)object).g.a();
                return;
            }
            case 36: {
                Graphics graphics = a;
                object = this;
                ((GameCanvas)object).g(graphics);
                graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                int n15 = 0;
                if (GameConfig.a == 240) {
                    n15 = 175;
                } else if (GameConfig.a == 320) {
                    n15 = 175;
                } else if (GameConfig.a == 360) {
                    n15 = 310;
                }
                ((GameCanvas)object).g.a(graphics, GameConfig.a >> 1, n15);
                ((GameCanvas)object).g.a();
                return;
            }
            case 37: {
                Graphics graphics = a;
                object = this;
                Graphics graphics3 = graphics;
                GameCanvas x2 = object;
                int[][] nArrayArray = new int[][]{{62, 150}, {223, 106}, {308, 137}, {423, 123}};
                if (GameConfig.a == 360) {
                    nArrayArray[0][0] = 94;
                    nArrayArray[0][1] = 255;
                    nArrayArray[1][0] = 333;
                    nArrayArray[1][1] = 180;
                    nArrayArray[2][0] = 460;
                    nArrayArray[2][1] = 232;
                    nArrayArray[3][0] = 630;
                    nArrayArray[3][1] = 210;
                }
                com.xy.SpriteAnimator.b(graphics3, 15058605);
                com.xy.SpriteAnimator.a(graphics3, x2.D, 0, 0);
                com.xy.SpriteAnimator.a(graphics3, x2.B, x2.o + nArrayArray[0][0], nArrayArray[0][1]);
                com.xy.SpriteAnimator.a(graphics3, x2.B, x2.o + nArrayArray[1][0], nArrayArray[1][1]);
                com.xy.SpriteAnimator.a(graphics3, x2.B, x2.o + nArrayArray[2][0], nArrayArray[2][1]);
                com.xy.SpriteAnimator.a(graphics3, x2.B, x2.o + nArrayArray[3][0], nArrayArray[3][1]);
                graphics3.setClip(0, 0, GameConfig.a, GameConfig.b);
                if (GameConfig.a == 240 || GameConfig.a == 360) {
                    b.a(graphics3, 0, 0);
                }
                b.a();
                x2.a.a(graphics3);
                com.xy.SpriteAnimator.a(graphics3, x2.C, 0, 0);
                com.xy.SpriteAnimator.a(graphics, 0);
                return;
            }
            case 24: {
                this.s(a);
                return;
            }
            case 80: {
                this.t(a);
                return;
            }
            case 81: {
                this.u(a);
            }
        }
    }

    public final void run() {
        Thread thread = Thread.currentThread();
        while (thread == this.a && !this.j) {
            long l2 = System.currentTimeMillis();
            if (!c) {
                this.e();
                com.xy.InputManager.a();
                this.repaint();
                this.serviceRepaints();
                if (a != c) {
                    a = c;
                }
            }
            System.currentTimeMillis();
            long l3 = System.currentTimeMillis() - l2;
            if (l3 < 60L) {
                try {
                    Thread.sleep(60L - l3);
                }
                catch (Exception exception) {}
                continue;
            }
            Thread.yield();
        }
        com.xy.SoundManager.b();
        Main.exitApp();
    }

    public static void a(byte by, boolean bl) {
        b = a;
        if (bl) {
            m = 0;
        }
        c = by;
        a.f();
    }

    private void f() {
        int n2 = -2;
        GameCanvas x2 = this;
        com.xy.InputManager.b(n2);
        this.h &= 0xFFFFFFFE;
        n2 = -5;
        x2 = this;
        com.xy.InputManager.b(n2);
        this.h &= 0xFFFFFFFB;
        n2 = -1;
        x2 = this;
        com.xy.InputManager.b(n2);
        this.h &= 0xFFFFFFFD;
        n2 = -7;
        x2 = this;
        com.xy.InputManager.b(n2);
        this.h &= 0xFFFFFFF7;
        n2 = 49;
        x2 = this;
        com.xy.InputManager.b(n2);
        this.h &= 0xFFFFFFEF;
        n2 = 51;
        x2 = this;
        com.xy.InputManager.b(n2);
        this.h &= 0xFFFFFFDF;
    }

    private void g() {
        this.d = new TextTyper();
        Object[] objectArray = new int[]{};
        this.d.a(GameConfig.a + "open.dat", null, (int[])objectArray);
        objectArray = new Image[10];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "open" + i2);
            this.d.a(i2, (Image)objectArray[i2]);
        }
        this.d = new GameRenderer(this.d);
    }

    private void h() {
        this.e = new TextTyper();
        Object[] objectArray = new int[]{};
        this.e.a(GameConfig.a + "story.dat", null, (int[])objectArray);
        objectArray = new Image[4];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "story_" + i2);
            this.e.a(i2, (Image)objectArray[i2]);
        }
        this.e = new GameRenderer(this.e);
        this.e.a(0);
        this.e.b(0);
    }

    private void i() {
        this.f = new TextTyper();
        Object[] objectArray = new int[]{};
        this.f.a(GameConfig.a + "big.dat", null, (int[])objectArray);
        objectArray = new Image[4];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "big" + com.xy.Player.SpriteAnimator + "_" + i2);
            this.f.a(i2, (Image)objectArray[i2]);
        }
        this.f = new GameRenderer(this.f);
        this.f.b(0);
    }

    private void j() {
        this.g = new TextTyper();
        Object[] objectArray = new int[]{};
        this.g.a(GameConfig.a + "unlock.dat", null, (int[])objectArray);
        objectArray = new Image[8];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "unlock_" + i2);
            this.g.a(i2, (Image)objectArray[i2]);
        }
        this.g = new GameRenderer(this.g);
    }

    private void k() {
        this.l();
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2] = new TextTyper();
            Object[] objectArray = new int[]{};
            this.a[i2].a(GameConfig.a + "fireworks.dat", null, (int[])objectArray);
            objectArray = new Image[1];
            for (int i3 = 0; i3 < objectArray.length; ++i3) {
                objectArray[i3] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "fireworks_" + com.xy.SpriteAnimator.a(0, 2));
                this.a[i2].a(i3, (Image)objectArray[i3]);
            }
            this.a[i2] = new GameRenderer(this.a[i2]);
            this.a[i2].b(0);
            this.a[i2].a(false);
        }
    }

    private void l() {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (this.d[i2] != 2) continue;
            this.a[i2] = com.xy.SpriteAnimator.a(10, GameConfig.a - 10);
            this.b[i2] = com.xy.SpriteAnimator.a(10, GameConfig.b - 30);
            this.c[i2] = com.xy.SpriteAnimator.a(0, 20);
            this.d[i2] = 0;
            if (this.a[i2] == null) continue;
            this.a[i2].b(0);
            this.a[i2].a(false);
        }
    }

    private void m() {
        this.h = new TextTyper();
        Object[] objectArray = new int[]{};
        this.h.a(GameConfig.a + "zone.dat", null, (int[])objectArray);
        objectArray = new Image[1];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "zone");
            this.h.a(i2, (Image)objectArray[i2]);
        }
        this.h = new GameRenderer(this.h);
        this.h.b(0);
        this.h.a(false);
        if (this.o == null) {
            this.o = com.xy.SpriteAnimator.a(GameConfig.a + "zone0");
        }
        if (this.p == null) {
            this.p = com.xy.SpriteAnimator.a(GameConfig.a + "zone1");
        }
        if (this.q == null) {
            this.q = com.xy.SpriteAnimator.a(GameConfig.a + "zone2");
        }
        if (this.r == null) {
            this.r = com.xy.SpriteAnimator.a(GameConfig.a + "zone3");
        }
        if (this.s == null) {
            this.s = com.xy.SpriteAnimator.a(GameConfig.a + "zone4");
        }
    }

    private void n() {
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        if (this.h != null) {
            this.h.a();
        }
        this.h = null;
        this.h = null;
    }

    private void o() {
        int n2;
        d = null;
        e = null;
        f = null;
        g = null;
        h = null;
        com.xy.TileMap.SpriteAnimator = null;
        for (n2 = 10; n2 < 17; ++n2) {
            com.xy.GameCanvas.SpriteAnimator[n2] = null;
        }
        com.xy.GameCanvas.SpriteAnimator[0] = null;
        com.xy.GameCanvas.SpriteAnimator[1] = null;
        com.xy.GameCanvas.SpriteAnimator[2] = null;
        com.xy.GameCanvas.SpriteAnimator[7] = null;
        j = null;
        this.N = null;
        this.x = null;
        this.M = null;
        i = null;
        j = null;
        for (n2 = 0; n2 < a.length; ++n2) {
            com.xy.GameCanvas.SpriteAnimator[n2] = null;
        }
        for (n2 = 0; n2 < a.length; ++n2) {
            com.xy.GameCanvas.SpriteAnimator[n2] = null;
        }
    }

    private void p() {
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            this.e[i2] = com.xy.SpriteAnimator.a(0, GameConfig.a);
            this.f[i2] = com.xy.SpriteAnimator.a(0, (GameConfig.b << 2) / 5);
            this.g[i2] = com.xy.SpriteAnimator.a(0, 2);
        }
    }

    private void q() {
        Object object;
        if (i == null) {
            i = com.xy.SpriteAnimator.a(GameConfig.a + "7_1");
        }
        if (GameConfig.a == 128) {
            if (a[0] == null) {
                com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "6_0");
            }
            if (a[1] == null) {
                com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "6_1");
            }
            if (a[2] == null) {
                com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "6_2");
            }
        } else {
            switch (d) {
                case 0: 
                case 1: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "0_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "0_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "0_2");
                    break;
                }
                case 2: 
                case 3: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "1_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "1_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "1_2");
                    break;
                }
                case 4: 
                case 5: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "2_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "2_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "2_2");
                    break;
                }
                case 6: 
                case 7: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "3_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "3_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "3_2");
                    break;
                }
                case 8: 
                case 9: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "4_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "4_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "4_2");
                    break;
                }
                case 10: 
                case 11: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "5_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "5_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "5_2");
                    break;
                }
                case 12: 
                case 13: 
                case 14: 
                case 15: {
                    if (a[0] == null) {
                        com.xy.GameCanvas.SpriteAnimator[0] = com.xy.SpriteAnimator.a(GameConfig.a + "6_0");
                    }
                    if (a[1] == null) {
                        com.xy.GameCanvas.SpriteAnimator[1] = com.xy.SpriteAnimator.a(GameConfig.a + "6_1");
                    }
                    if (a[2] != null) break;
                    com.xy.GameCanvas.SpriteAnimator[2] = com.xy.SpriteAnimator.a(GameConfig.a + "6_2");
                }
            }
        }
        if (a[3] == null) {
            com.xy.GameCanvas.SpriteAnimator[3] = com.xy.SpriteAnimator.a(GameConfig.a + "3");
        }
        if (a[4] == null) {
            com.xy.GameCanvas.SpriteAnimator[4] = com.xy.SpriteAnimator.a(GameConfig.a + "4");
        }
        if (a[5] == null) {
            com.xy.GameCanvas.SpriteAnimator[5] = com.xy.SpriteAnimator.a(GameConfig.a + "5");
        }
        if (GameConfig.a == 128 || GameConfig.a == 176 || GameConfig.a == 208) {
            if (a[6] == null) {
                com.xy.GameCanvas.SpriteAnimator[6] = com.xy.SpriteAnimator.a(GameConfig.a + "6");
            }
        } else if (GameConfig.a == 240 || GameConfig.a == 320 || GameConfig.a == 360) {
            object = this;
            if (((GameCanvas)object).c != null) {
                ((GameCanvas)object).c.a();
                ((GameCanvas)object).c = null;
            }
            ((GameCanvas)object).c = new TextTyper();
            Object[] objectArray = new int[]{};
            ((GameCanvas)object).c.a(GameConfig.a + "flag.dat", null, (int[])objectArray);
            Image[] imageArray = new Image[1];
            objectArray = imageArray;
            imageArray[0] = com.xy.SpriteAnimator.a(GameConfig.a + "6");
            ((GameCanvas)object).c.a(0, (Image)objectArray[0]);
            a = new GameRenderer(((GameCanvas)object).c);
        }
        com.xy.GameCanvas.SpriteAnimator[7] = null;
        if (GameConfig.a == 128) {
            com.xy.GameCanvas.SpriteAnimator[7] = com.xy.SpriteAnimator.a(GameConfig.a + "7a");
        } else {
            switch (d) {
                case 0: 
                case 1: 
                case 2: 
                case 3: {
                    com.xy.GameCanvas.SpriteAnimator[7] = com.xy.SpriteAnimator.a(GameConfig.a + "7b");
                    break;
                }
                case 10: 
                case 11: {
                    com.xy.GameCanvas.SpriteAnimator[7] = com.xy.SpriteAnimator.a(GameConfig.a + "7c");
                    break;
                }
                case 12: 
                case 13: {
                    com.xy.GameCanvas.SpriteAnimator[7] = com.xy.SpriteAnimator.a(GameConfig.a + "7d");
                    break;
                }
                case 14: 
                case 15: {
                    com.xy.GameCanvas.SpriteAnimator[7] = com.xy.SpriteAnimator.a(GameConfig.a + "7e");
                    break;
                }
                default: {
                    com.xy.GameCanvas.SpriteAnimator[7] = com.xy.SpriteAnimator.a(GameConfig.a + "7a");
                }
            }
        }
        if (a[8] == null) {
            com.xy.GameCanvas.SpriteAnimator[8] = com.xy.SpriteAnimator.a(GameConfig.a + "8");
        }
        if (a[9] == null) {
            com.xy.GameCanvas.SpriteAnimator[9] = com.xy.SpriteAnimator.a(GameConfig.a + "9");
        }
        if (j == null) {
            switch (d) {
                case 0: 
                case 1: 
                case 2: 
                case 3: {
                    j = com.xy.SpriteAnimator.a(GameConfig.a + "7bb");
                    break;
                }
                case 10: 
                case 11: {
                    j = com.xy.SpriteAnimator.a(GameConfig.a + "7cc");
                    break;
                }
                case 12: 
                case 13: {
                    j = com.xy.SpriteAnimator.a(GameConfig.a + "7dd");
                    break;
                }
                case 14: 
                case 15: {
                    j = com.xy.SpriteAnimator.a(GameConfig.a + "7ee");
                    break;
                }
                default: {
                    j = com.xy.SpriteAnimator.a(GameConfig.a + "7aa");
                }
            }
        }
        switch (d) {
            case 0: 
            case 1: {
                com.xy.GameCanvas.SpriteAnimator[10] = null;
                com.xy.GameCanvas.SpriteAnimator[10] = com.xy.SpriteAnimator.a(GameConfig.a + "e0");
                break;
            }
            case 2: 
            case 3: {
                com.xy.GameCanvas.SpriteAnimator[11] = null;
                if (GameConfig.a == 128) {
                    com.xy.GameCanvas.SpriteAnimator[11] = com.xy.SpriteAnimator.a(GameConfig.a + "e0");
                    break;
                }
                com.xy.GameCanvas.SpriteAnimator[11] = com.xy.SpriteAnimator.a(GameConfig.a + "e1");
                break;
            }
            case 4: 
            case 5: {
                com.xy.GameCanvas.SpriteAnimator[12] = null;
                com.xy.GameCanvas.SpriteAnimator[12] = com.xy.SpriteAnimator.a(GameConfig.a + "e2");
                break;
            }
            case 6: 
            case 7: {
                com.xy.GameCanvas.SpriteAnimator[13] = null;
                com.xy.GameCanvas.SpriteAnimator[13] = com.xy.SpriteAnimator.a(GameConfig.a + "e3");
                break;
            }
            case 8: 
            case 9: {
                com.xy.GameCanvas.SpriteAnimator[14] = null;
                com.xy.GameCanvas.SpriteAnimator[14] = com.xy.SpriteAnimator.a(GameConfig.a + "e4");
                break;
            }
            case 10: 
            case 11: {
                com.xy.GameCanvas.SpriteAnimator[15] = null;
                com.xy.GameCanvas.SpriteAnimator[15] = com.xy.SpriteAnimator.a(GameConfig.a + "e5");
                break;
            }
            case 12: 
            case 13: {
                com.xy.GameCanvas.SpriteAnimator[16] = null;
                com.xy.GameCanvas.SpriteAnimator[16] = com.xy.SpriteAnimator.a(GameConfig.a + "e6");
                break;
            }
            case 14: 
            case 15: {
                com.xy.GameCanvas.SpriteAnimator[11] = null;
                com.xy.GameCanvas.SpriteAnimator[11] = GameConfig.a == 128 ? com.xy.SpriteAnimator.a(GameConfig.a + "e0") : com.xy.SpriteAnimator.a(GameConfig.a + "e1");
            }
        }
        com.xy.GameCanvas.SpriteAnimator[17] = null;
        if (a[17] == null && d % 2 == 0 && GameConfig.a != 128) {
            com.xy.GameCanvas.SpriteAnimator[17] = com.xy.SpriteAnimator.a(GameConfig.a + "flower");
        }
        if (a[18] == null) {
            com.xy.GameCanvas.SpriteAnimator[18] = com.xy.SpriteAnimator.a(GameConfig.a + "warn");
        }
        object = GameConfig.a + "enemy_" + d + ".bin";
        object = new DataInputStream(object.getClass().getResourceAsStream((String)object));
        try {
            int n2;
            int n3 = ((DataInputStream)object).readInt();
            for (n2 = 0; n2 < a.length; ++n2) {
                com.xy.GameCanvas.SpriteAnimator[n2] = null;
            }
            for (n2 = 0; n2 < n3; ++n2) {
                Projectile c2;
                short s2 = ((DataInputStream)object).readShort();
                short s3 = ((DataInputStream)object).readShort();
                byte by = ((DataInputStream)object).readByte();
                short s4 = ((DataInputStream)object).readShort();
                com.xy.GameCanvas.SpriteAnimator[n2] = c2 = new Projectile(s2, s3, by, s4, a[by]);
            }
            ((DataInputStream)object).close();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    private static Projectile a(int n2) {
        for (int i2 = 0; i2 < a.length; ++i2) {
            if (a[i2] == null || com.xy.GameCanvas.SpriteAnimator[i2].c != n2) continue;
            return a[i2];
        }
        return null;
    }

    public static int[][] a() {
        int[][] nArray = new int[2][2];
        nArray[0][0] = -1;
        nArray[0][1] = -1;
        nArray[1][0] = -1;
        nArray[1][1] = -1;
        if (a != null) {
            for (int i2 = 0; i2 < a.length; ++i2) {
                if (a[i2] == null || com.xy.GameCanvas.SpriteAnimator[i2].b >= com.xy.GameCanvas.SpriteAnimator.SpriteData) continue;
                if (nArray[0][0] == -1 && nArray[0][1] == -1) {
                    nArray[0][0] = com.xy.GameCanvas.SpriteAnimator[i2].a + 4;
                    nArray[0][1] = com.xy.GameCanvas.SpriteAnimator[i2].b - (GameConfig.b[16][1] << 7) / GameConfig.b;
                    continue;
                }
                if (nArray[1][0] != -1 || nArray[1][1] != -1) continue;
                nArray[1][0] = com.xy.GameCanvas.SpriteAnimator[i2].a + 4;
                nArray[1][1] = com.xy.GameCanvas.SpriteAnimator[i2].b - (GameConfig.b[16][1] << 7) / GameConfig.b;
            }
            return nArray;
        }
        return null;
    }

    private static void r() {
        if (a == 0 && com.xy.InputManager.SpriteAnimator[8] == 1) {
            a = (short)(a | 1);
        }
        if (a == 1 && com.xy.InputManager.SpriteAnimator[9] == 1) {
            a = (short)(a | 2);
        }
        if (a == 3 && com.xy.InputManager.SpriteAnimator[3] == 1) {
            a = (short)(a | 4);
        }
        if (a == 7 && com.xy.InputManager.SpriteAnimator[0] == 1) {
            a = (short)(a | 8);
        }
        if (a == 15 && com.xy.InputManager.SpriteAnimator[8] == 1) {
            a = (short)(a | 0x10);
        }
        if (a == 31 && com.xy.InputManager.SpriteAnimator[3] == 1) {
            a = (short)(a | 0x20);
        }
        if (a == 63 && com.xy.InputManager.SpriteAnimator[0] == 1) {
            a = (short)(a | 0x40);
        }
        if (a == 127) {
            for (int i2 = 0; i2 < GameConfig.d.length - 3; ++i2) {
                if (GameConfig.d[i2] == -1) continue;
                GameConfig.d[i2] = 2;
            }
            GameConfig.a = true;
        }
        if (a == 127 && com.xy.InputManager.SpriteAnimator[7] == 1) {
            a = (short)(a | 0x80);
        }
        if (a == 255 && com.xy.InputManager.SpriteAnimator[9] == 1) {
            a = (short)(a | 0x100);
        }
        if (a == 511 && com.xy.InputManager.SpriteAnimator[11] == 1) {
            a = (short)(a | 0x200);
        }
        if (a == 1023 && com.xy.InputManager.SpriteAnimator[4] == 1) {
            a = (short)(a | 0x400);
        }
    }

    private void s() {
        if (++m == 1) {
            this.j = 0;
        }
        com.xy.SpriteAnimator.a(-1, 3);
        this.R();
        if (this.i) {
            int n2;
            if (com.xy.InputManager.SpriteAnimator[2] == 1) {
                for (n2 = this.j; n2 > 0; --n2) {
                    if (GameConfig.d[n2 - 1 << 1] == -1) continue;
                    this.j = (byte)(n2 - 1);
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[3] == 1) {
                for (n2 = this.j; n2 < GameConfig.b.length / 2 - 1; ++n2) {
                    if (GameConfig.d[n2 + 1 << 1] == -1) continue;
                    this.j = (byte)(n2 + 1);
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a((byte)9, true);
            }
        }
        this.a.a(GameConfig.a[13], -1);
    }

    private void t() {
        if (++m == 1) {
            this.e = this.f = 0;
            if (this.v == null) {
                this.v = com.xy.SpriteAnimator.a(GameConfig.a + "p3");
            }
            if (this.d == null) {
                this.g();
            }
            this.d.a(2);
            this.d.a(false);
            this.d.c(12);
        }
        com.xy.SpriteAnimator.a(0, 3);
        this.R();
        if (this.i) {
            int n2;
            if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                for (n2 = this.f - 1; n2 >= 0; --n2) {
                    if (GameConfig.f[n2] != 1) continue;
                    this.e = this.f = (byte)n2;
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                for (n2 = this.f + 1; n2 < GameConfig.f.length; ++n2) {
                    if (n2 >= GameConfig.f.length || GameConfig.f[n2] != 1) continue;
                    this.e = this.f = (byte)n2;
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                com.xy.Player.SpriteAnimator = null;
                com.xy.Player.SpriteAnimator = com.xy.SpriteAnimator.a(GameConfig.a + "c" + this.f);
                com.xy.Player.SpriteAnimator = this.f;
                d = 0;
                com.xy.GameCanvas.a((byte)11, true);
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a((byte)9, true);
            }
        }
        this.a.a(GameConfig.a[13], -1);
    }

    private void u() {
        com.xy.SpriteAnimator.a(0, 3);
        if (++m == 1) {
            this.v = null;
            if (this.g != null) {
                this.g.a();
                this.g = null;
            }
            this.g = null;
            if (this.a != null) {
                this.a.a();
                this.a = null;
            }
            b = null;
            this.o();
            com.xy.Player.Particle = (short)-1;
            this.w();
            this.z = null;
            this.A = null;
            this.m();
            this.e = this.f = 0;
            if (b == 21 || b == 35 || b == 36 || b == 45 || b == 56 || b == 84 || b == 85) {
                for (int i2 = d + 1; i2 < GameConfig.d.length; ++i2) {
                    if (GameConfig.d[i2] == -1 || GameConfig.d[i2] <= 0) continue;
                    this.e = this.f = (byte)i2;
                    break;
                }
            }
            System.gc();
        } else {
            int n2;
            if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                for (n2 = this.f - 2; n2 >= 0; n2 -= 2) {
                    if (this.f - 2 < 0 || GameConfig.d[n2] == -1 || GameConfig.d[n2] <= 0) continue;
                    this.e = this.f = (byte)n2;
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                for (n2 = this.f + 2; n2 < GameConfig.d.length; n2 += 2) {
                    if (this.f + 2 >= GameConfig.d.length || GameConfig.d[n2] == -1 || GameConfig.d[n2] <= 0) continue;
                    this.e = this.f = (byte)n2;
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[2] == 1) {
                for (n2 = this.f - 1; n2 >= 0; --n2) {
                    if (this.f - 1 < 0 || GameConfig.d[n2] == -1 || GameConfig.d[n2] <= 0) continue;
                    this.e = this.f = (byte)n2;
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[3] == 1) {
                for (n2 = this.f + 1; n2 < GameConfig.d.length; ++n2) {
                    if (this.f + 1 >= GameConfig.d.length || GameConfig.d[n2] == -1 || GameConfig.d[n2] <= 0) continue;
                    this.e = this.f = (byte)n2;
                    break;
                }
            }
            if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                d = this.f;
                if (com.xy.GameCanvas.a() == 1 && d == GameConfig.d.length - 2) {
                    com.xy.GameCanvas.a((byte)46, true);
                } else if (d % 2 == 0) {
                    com.xy.GameCanvas.a((byte)12, true);
                } else {
                    e = false;
                    com.xy.GameCanvas.a((byte)13, true);
                }
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a((byte)10, true);
            }
        }
        this.a.a(GameConfig.a[13], -1);
    }

    private void v() {
        if (com.xy.Player.SoundManager == 12) {
            this.a.a(GameConfig.a[21], 1);
            return;
        }
        if (com.xy.Player.GameCanvas > 0 && GameConfig.a[20] != -1) {
            this.a.a(GameConfig.a[20], -1);
            return;
        }
        switch (d) {
            case 0: 
            case 1: {
                this.a.a(GameConfig.a[0], -1);
                return;
            }
            case 2: 
            case 3: {
                this.a.a(GameConfig.a[1], -1);
                return;
            }
            case 4: 
            case 5: {
                this.a.a(GameConfig.a[2], -1);
                return;
            }
            case 6: 
            case 7: {
                this.a.a(GameConfig.a[3], -1);
                return;
            }
            case 8: 
            case 9: {
                this.a.a(GameConfig.a[4], -1);
                return;
            }
            case 10: 
            case 11: {
                this.a.a(GameConfig.a[5], -1);
                return;
            }
            case 12: 
            case 13: {
                this.a.a(GameConfig.a[6], -1);
                return;
            }
            case 14: 
            case 15: {
                this.a.a(GameConfig.a[7], -1);
            }
        }
    }

    private void w() {
        if (this.a != null) {
            Boss0Wolf s2 = this.a;
            System.out.println("release boss  0 ");
            for (int i2 = 0; i2 < s2.a.length; ++i2) {
                s2.a[i2] = null;
            }
            s2.a.a();
            s2.a = null;
            s2.a = null;
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
        if (this.a != null) {
            this.a.e();
            this.a = null;
        }
    }

    private void x() {
        this.R();
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            return;
        }
        if (this.i) {
            if (com.xy.InputManager.SpriteAnimator[0] == 1) {
                com.xy.SpriteAnimator.c();
            }
            if (com.xy.InputManager.SpriteAnimator[1] == 1) {
                com.xy.SpriteAnimator.d();
            }
            if (com.xy.SpriteAnimator.a()) {
                com.xy.SpriteAnimator.a(0, 3);
                if (com.xy.InputManager.SpriteAnimator[6] == 1) {
                    com.xy.GameCanvas.a((byte)55, true);
                }
            } else {
                com.xy.SpriteAnimator.a(-1, 3);
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a((byte)32, true);
            }
        }
    }

    private void y() {
        com.xy.SpriteAnimator.a(-1, -1);
        this.n = 0;
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            com.xy.SmsSender.a("buy game 0", GameConfig.g);
            return;
        }
        if (m == 2) {
            com.xy.InputManager.b();
            com.xy.SmsSender.a();
            return;
        }
        if (com.xy.SmsSender.a() == 0) {
            com.xy.GameCanvas.a((byte)58, true);
            return;
        }
        if (com.xy.SmsSender.a() == 1) {
            GameConfig.i[0] = 1;
            this.V();
        }
    }

    private void z() {
        com.xy.SpriteAnimator.a(-1, -1);
        this.n = 0;
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            com.xy.SmsSender.a("buy game 1", GameConfig.g);
            return;
        }
        if (m == 2) {
            com.xy.InputManager.b();
            com.xy.SmsSender.a();
            return;
        }
        if (com.xy.SmsSender.a() == 0) {
            com.xy.GameCanvas.a((byte)58, true);
            return;
        }
        if (com.xy.SmsSender.a() == 1) {
            com.xy.GameCanvas.a((byte)56, true);
        }
    }

    private void A() {
        com.xy.SpriteAnimator.a(-1, -1);
        this.n = 0;
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            com.xy.SmsSender.a("revive", GameConfig.g);
            return;
        }
        if (m == 2) {
            com.xy.InputManager.b();
            com.xy.SmsSender.a();
            return;
        }
        if (com.xy.SmsSender.a() == 0) {
            com.xy.GameCanvas.a((byte)58, true);
            return;
        }
        if (com.xy.SmsSender.a() == 1) {
            com.xy.GameCanvas.a((byte)57, true);
        }
    }

    private void B() {
        com.xy.SpriteAnimator.a(0, -1);
        this.n = 0;
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            GameConfig.i[0] = 1;
            GameConfig.i[1] = 1;
            this.V();
        }
    }

    private void C() {
        com.xy.SpriteAnimator.a(0, -1);
        this.n = 0;
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            return;
        }
        if (com.xy.InputManager.SpriteAnimator[6] == 1) {
            com.xy.Player.Particle = (short)(com.xy.Player.Particle - 1);
            if (d % 2 == 0) {
                if (com.xy.Player.Particle < -2) {
                    com.xy.Player.Particle = (short)-2;
                }
            } else if (com.xy.Player.Particle < -3) {
                com.xy.Player.Particle = (short)-3;
            }
            e = true;
            com.xy.Player.InputManager = (short)3;
            com.xy.GameCanvas.a((byte)13, true);
        }
    }

    private void D() {
        com.xy.SpriteAnimator.a(0, -1);
        this.n = 0;
        if (++m == 1) {
            com.xy.SpriteAnimator.b();
            return;
        }
        if (com.xy.InputManager.SpriteAnimator[6] == 1) {
            switch (this.k) {
                case 0: {
                    com.xy.GameCanvas.a((byte)8, true);
                    return;
                }
                case 1: {
                    com.xy.GameCanvas.a((byte)8, true);
                    return;
                }
                case 2: {
                    com.xy.GameCanvas.a((byte)8, true);
                }
            }
        }
    }

    private void E() {
        if (++m == 1) {
            this.e = this.f = 0;
        }
        com.xy.SpriteAnimator.a(0, 3);
        this.R();
        if (this.i) {
            this.a(GameConfig.d.length);
            if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                switch (this.f) {
                    case 0: {
                        com.xy.GameCanvas.a(h, false);
                        break;
                    }
                    case 1: {
                        com.xy.Player.a();
                        e = false;
                        com.xy.GameCanvas.a((byte)13, true);
                        break;
                    }
                    case 2: {
                        if (++com.xy.SoundManager.SpriteAnimator > 3) {
                            com.xy.SoundManager.SpriteAnimator = 0;
                        }
                        com.xy.GameCanvas.b();
                        break;
                    }
                    case 3: {
                        GameConfig.h[0] = (byte)((GameConfig.h[0] + 1) % 2);
                        com.xy.GameCanvas.b();
                        break;
                    }
                    case 4: {
                        this.i = 1;
                        com.xy.GameCanvas.a((byte)27, true);
                        break;
                    }
                    case 5: {
                        com.xy.GameCanvas.a((byte)31, true);
                    }
                }
            } else if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a(h, false);
            }
        }
        com.xy.SoundManager.b();
    }

    private void F() {
        if (++m == 1) {
            this.e = this.f = 1;
        }
        com.xy.SpriteAnimator.a(0, 3);
        this.R();
        if (this.i) {
            this.a(2);
            if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                switch (this.f) {
                    case 0: {
                        com.xy.GameCanvas.a((byte)9, true);
                        break;
                    }
                    case 1: {
                        com.xy.GameCanvas.a((byte)16, true);
                    }
                }
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a((byte)16, true);
            }
        }
    }

    private void G() {
        GameCanvas x2;
        if (++m == 1) {
            this.p = 0;
            com.xy.Player.s = com.xy.Player.Boss1Frog - (com.xy.Player.q - com.xy.Player.Boss2DarkMage) * 100;
            if (com.xy.Player.s < 0) {
                com.xy.Player.s = 0;
            }
            if ((com.xy.Player.SmsTask = com.xy.Player.Boss4Xiaosage + com.xy.Player.Collectible * 100 + com.xy.Player.s) > GameConfig.b[d]) {
                GameConfig.b[com.xy.GameCanvas.Collectible] = com.xy.Player.SmsTask;
            }
            com.xy.Player.SmsSender = 0;
            for (int i2 = 0; i2 < GameConfig.b.length; ++i2) {
                com.xy.Player.SmsSender += GameConfig.b[i2];
            }
            this.T();
            if (com.xy.Player.Collectible >= 50) {
                GameConfig.d[com.xy.GameCanvas.Collectible] = 2;
            }
            x2 = this;
            int n2 = d + 1;
            while (n2 < GameConfig.d.length) {
                if (n2 >= GameConfig.d.length) continue;
                if (GameConfig.d[n2] == -1) {
                    ++n2;
                    continue;
                }
                if (GameConfig.d[n2] != 0) break;
                GameConfig.d[n2] = 1;
                break;
            }
            x2.U();
        } else {
            ++this.p;
            if (com.xy.InputManager.SpriteAnimator[4] == 1) {
                com.xy.GameCanvas.a((byte)21, true);
            }
        }
        x2 = this;
        switch (com.xy.Player.SpriteAnimator) {
            case 0: {
                x2.a.a(GameConfig.a[16], 1);
                return;
            }
            case 1: {
                x2.a.a(GameConfig.a[17], 1);
                return;
            }
            case 2: {
                x2.a.a(GameConfig.a[18], 1);
                return;
            }
            case 3: {
                x2.a.a(GameConfig.a[19], 1);
            }
        }
    }

    private void H() {
        com.xy.SpriteAnimator.a(-1, 1);
        h = (byte)18;
        if (++m > 20) {
            this.h = false;
        }
        if (b) {
            if (++l > 24) {
                b = false;
            }
            a = com.xy.SpriteAnimator.a(1, 3);
            b = com.xy.SpriteAnimator.a(1, 3);
            if (com.xy.SpriteAnimator.a(0, 1) == 0) {
                a = -a;
            }
            if (com.xy.SpriteAnimator.a(0, 1) == 0) {
                b = -b;
            }
        } else {
            a = 0;
            b = 0;
        }
        if (m != 1) {
            if (d) {
                ++this.q;
            }
            if (this.q > 20) {
                com.xy.GameCanvas.a((byte)17, true);
            }
            if (c % 16 == 0) {
                --com.xy.Player.Boss2DarkMage;
            }
            if (com.xy.Player.Boss2DarkMage <= 0) {
                com.xy.GameCanvas.a((byte)19, true);
                com.xy.Player.Boss2DarkMage = 0;
                com.xy.Player.SoundManager = 0;
                com.xy.Player.LeafParticle = (short)12;
            }
            com.xy.Player.b();
            com.xy.GameCanvas.X();
            switch (d) {
                case 1: {
                    this.a.a();
                    break;
                }
                case 3: {
                    this.a.a();
                    break;
                }
                case 5: {
                    this.a.a();
                    break;
                }
                case 7: {
                    this.a.a();
                    break;
                }
                case 9: {
                    this.a.a();
                    break;
                }
                case 11: {
                    this.a.a();
                    break;
                }
                case 13: {
                    this.a.a();
                    break;
                }
                case 15: {
                    this.a.a();
                }
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                com.xy.GameCanvas.a((byte)16, true);
            }
        }
        com.xy.GameCanvas.S();
        this.a.a(GameConfig.a[9], -1);
    }

    private void I() {
        if (++m != 1) {
            com.xy.Player.b();
            this.v();
        }
    }

    private void J() {
        if (++m == 1) {
            if (c != null) {
                c.b(0);
            }
        } else if (c.a() || com.xy.Player.Boss2DarkMage <= 0 && (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1)) {
            if (com.xy.Player.InputManager > 0) {
                e = false;
                com.xy.GameCanvas.a((byte)13, true);
            } else {
                this.k = 1;
                com.xy.GameCanvas.a((byte)32, true);
            }
        }
        com.xy.SpriteAnimator.a(0, -1);
    }

    private void K() {
        if (++m == 1) {
            this.e = this.f = 0;
        }
        com.xy.SpriteAnimator.a(0, -1);
        this.R();
        if (this.i) {
            this.a(2);
            if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                switch (this.f) {
                    case 0: {
                        com.xy.Player.a();
                        e = false;
                        com.xy.GameCanvas.a((byte)13, true);
                        return;
                    }
                    case 1: {
                        com.xy.GameCanvas.a((byte)9, true);
                    }
                }
            }
        }
    }

    private void L() {
        com.xy.SpriteAnimator.a(0, -1);
        this.R();
        if (++m == 1) {
            com.xy.Player.o = com.xy.Player.Boss1Frog;
        }
        if (this.i) {
            if (com.xy.Player.o > com.xy.Player.s) {
                com.xy.Player.o -= 100;
            }
            if (com.xy.Player.Projectile < com.xy.Player.Collectible) {
                com.xy.Player.Projectile = (short)(com.xy.Player.Projectile + 1);
            }
            if (com.xy.Player.o == com.xy.Player.s && com.xy.Player.Projectile == com.xy.Player.Collectible) {
                if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                    if (d == 0 && GameConfig.g[4] == 0) {
                        GameConfig.g[4] = 1;
                        com.xy.GameCanvas.b();
                        com.xy.GameCanvas.a((byte)45, true);
                        return;
                    }
                    if (d == 1 && GameConfig.f[1] == 0) {
                        com.xy.GameCanvas.a((byte)35, true);
                        GameConfig.f[1] = 1;
                        return;
                    }
                    if (d == 7 && GameConfig.f[2] == 0) {
                        com.xy.GameCanvas.a((byte)35, true);
                        GameConfig.f[2] = 1;
                        return;
                    }
                    if (d == 13 && GameConfig.f[3] == 0) {
                        com.xy.GameCanvas.a((byte)35, true);
                        GameConfig.f[3] = 1;
                        return;
                    }
                    this.M();
                    return;
                }
            } else if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                com.xy.Player.o = com.xy.Player.s;
                com.xy.Player.Projectile = com.xy.Player.Collectible;
            }
        }
    }

    private void M() {
        GameCanvas x2 = this;
        if (d == 15) {
            com.xy.GameCanvas.a((byte)37, true);
            return;
        }
        x2.O();
    }

    private void N() {
        com.xy.SpriteAnimator.a(0, -1);
        if (++m == 1) {
            this.j();
            this.g.a(false);
            switch (d) {
                case 1: {
                    GameConfig.f[1] = 1;
                    this.g.a(1);
                    this.g.b(0);
                    break;
                }
                case 7: {
                    GameConfig.f[2] = 1;
                    this.g.a(2);
                    this.g.b(0);
                    break;
                }
                case 13: {
                    GameConfig.f[3] = 1;
                    this.g.a(3);
                    this.g.b(0);
                }
            }
            this.U();
            return;
        }
        if (this.g.a() && (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1)) {
            this.M();
        }
    }

    private void O() {
        if (GameConfig.e[0] == 0) {
            System.out.println(" haveEnoughLeaf() " + com.xy.GameCanvas.a());
            if (com.xy.GameCanvas.a() == 2) {
                com.xy.GameCanvas.a((byte)36, true);
                GameConfig.e[0] = 1;
                return;
            }
            com.xy.GameCanvas.a((byte)11, true);
            return;
        }
        com.xy.GameCanvas.a((byte)11, true);
    }

    private static int a() {
        int n2;
        for (n2 = 0; n2 < GameConfig.d.length - 2; ++n2) {
            if (GameConfig.d[n2] != 0) continue;
            return 0;
        }
        for (n2 = 0; n2 < GameConfig.d.length - 2; ++n2) {
            if (GameConfig.d[n2] != 1) continue;
            return 1;
        }
        return 2;
    }

    private void P() {
        com.xy.SpriteAnimator.a(0, -1);
        if (++m == 1) {
            this.C = null;
            this.D = null;
            if (this.g != null) {
                this.g.a();
            }
            this.g = null;
            this.m();
            this.j();
            this.g.a(4);
            this.g.b(0);
            this.g.a(false);
            this.U();
            return;
        }
        if (this.g != null && this.g.a() && (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1)) {
            com.xy.GameCanvas.a((byte)11, true);
        }
    }

    private void Q() {
        if (++m == 1) {
            this.o();
            this.f = true;
            if (b == null) {
                GameCanvas x2 = this;
                this.a = new TextTyper();
                Object[] objectArray = new int[]{};
                x2.a.a(GameConfig.a + "endstory.dat", null, (int[])objectArray);
                Image[] imageArray = new Image[10];
                objectArray = imageArray;
                imageArray[0] = com.xy.SpriteAnimator.a(GameConfig.a + "open8");
                objectArray[1] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e0");
                objectArray[2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e1");
                objectArray[3] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e2");
                objectArray[4] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e3_1");
                objectArray[5] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e4");
                objectArray[6] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e5");
                objectArray[7] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "e6");
                objectArray[8] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "open9");
                objectArray[9] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "story_1");
                for (int i2 = 0; i2 < objectArray.length; ++i2) {
                    x2.a.a(i2, (Image)objectArray[i2]);
                }
                b = new GameRenderer(x2.a);
                b.b(0);
                b.a(false);
            }
            this.a = null;
            if (GameConfig.a == 128) {
                this.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[com.xy.GameStrings.SpriteAnimator.length - 1], 20, 25, 90);
            } else if (GameConfig.a == 176) {
                this.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[com.xy.GameStrings.SpriteAnimator.length - 1], 34, 80, 112);
            } else if (GameConfig.a == 208) {
                this.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[com.xy.GameStrings.SpriteAnimator.length - 1], 44, 80, 132);
            } else if (GameConfig.a == 240) {
                this.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[com.xy.GameStrings.SpriteAnimator.length - 1], 54, 108, 132);
            } else if (GameConfig.a == 320) {
                this.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[com.xy.GameStrings.SpriteAnimator.length - 1], 54, 84, 204);
            } else if (GameConfig.a == 360) {
                this.a = new com.xy.SpriteData(com.xy.GameStrings.SpriteAnimator[com.xy.GameStrings.SpriteAnimator.length - 1], 66, 216, 218);
            }
            this.a.a(22);
            this.a.b(2);
            this.n();
            if (this.B == null) {
                this.B = com.xy.SpriteAnimator.a(GameConfig.a + "p11");
            }
            if (this.D == null) {
                this.D = com.xy.SpriteAnimator.a(GameConfig.a + "p13");
            }
            if (this.C == null && GameConfig.a != 128) {
                this.C = com.xy.SpriteAnimator.a(GameConfig.a + "p12");
            }
            this.o = -360;
            com.xy.SpriteAnimator.b();
        } else {
            com.xy.SpriteAnimator.a(0, 2);
            ++this.o;
            if (this.o > 170) {
                this.o = -550;
            }
            if (com.xy.InputManager.SpriteAnimator[5] == 1) {
                this.O();
            }
            if (b != null && b.a() == 0 && b.b() == 0 && b.a()) {
                b.b(1);
                b.a(true);
            }
            if (com.xy.InputManager.SpriteAnimator[4] == 1 || com.xy.InputManager.SpriteAnimator[6] == 1) {
                if (this.a.a()) {
                    this.O();
                } else if (this.f && this.a.a == 3) {
                    this.f = false;
                    if (b != null) {
                        b.a(1);
                        b.b(0);
                        b.a(false);
                    }
                }
            }
        }
        if (GameConfig.a[10] == -1) {
            this.a.a(GameConfig.a[13], -1);
            return;
        }
        this.a.a(GameConfig.a[10], -1);
    }

    private void a(int n2) {
        if (com.xy.InputManager.SpriteAnimator[0] == 1) {
            if (this.f > 0) {
                this.f = (byte)(this.f - 1);
                return;
            }
            this.f = (byte)(n2 - 1);
            return;
        }
        if (com.xy.InputManager.SpriteAnimator[1] == 1) {
            if (this.f < n2 - 1) {
                this.f = (byte)(this.f + 1);
                return;
            }
            this.f = 0;
        }
    }

    private void R() {
        if (m == 1) {
            this.i = false;
            this.n = GameConfig.a;
        }
        if (m > 1) {
            this.n -= this.n / 3;
            if (this.n <= 5) {
                this.n -= 3;
            }
            if (this.n <= 0) {
                this.i = true;
                this.n = 0;
            }
        }
    }

    private static void S() {
        if (com.xy.Player.LeafParticle < GameConfig.b * 41 / 100 && d > com.xy.Player.InputManager - GameConfig.b * 41 / 100 && (d = com.xy.Player.InputManager - GameConfig.b * 41 / 100) < 0) {
            d = 0;
        }
        if ((com.xy.TileMap.Projectile = d - com.xy.TileMap.SpriteAnimator + ((com.xy.TileMap.SpriteAnimator << 1) - GameConfig.b - d) / 2) < 0) {
            com.xy.TileMap.Projectile = 0;
        }
    }

    private void T() {
        byte[] byArray = new byte[64];
        int n2 = 0;
        for (int i2 = 0; i2 < GameConfig.b.length; ++i2) {
            byte[] byArray2 = com.xy.SpriteAnimator.a(GameConfig.b[i2]);
            byArray[n2++] = byArray2[0];
            byArray[n2++] = byArray2[1];
            byArray[n2++] = byArray2[2];
            byArray[n2++] = byArray2[3];
        }
        this.a.a(1, byArray);
        this.a.a(2, com.xy.SpriteAnimator.a(com.xy.Player.SmsSender));
    }

    private void U() {
        this.b.a(1, GameConfig.f);
        this.b.a(2, GameConfig.d);
        this.b.a(3, GameConfig.e);
    }

    public static void b() {
        c.a(1, com.xy.SpriteAnimator.a(com.xy.SoundManager.SpriteAnimator));
        c.a(2, GameConfig.g);
        c.a(3, GameConfig.h);
    }

    private void V() {
        ((SaveManager)null).a(1, GameConfig.j);
        ((SaveManager)null).a(2, GameConfig.i);
    }

    private void W() {
        int n2;
        for (n2 = 0; n2 < GameConfig.b.length; ++n2) {
            GameConfig.b[n2] = 0;
        }
        com.xy.Player.SmsSender = 0;
        this.T();
        GameConfig.f[0] = 1;
        for (n2 = 1; n2 < GameConfig.f.length; ++n2) {
            GameConfig.f[n2] = 0;
        }
        GameConfig.d[0] = 1;
        for (n2 = 1; n2 < GameConfig.d.length; ++n2) {
            if (GameConfig.d[n2] == -1) continue;
            GameConfig.d[n2] = 0;
        }
        GameConfig.e[0] = 0;
        this.U();
        for (n2 = 0; n2 < GameConfig.g.length; ++n2) {
            GameConfig.g[n2] = 0;
        }
        com.xy.GameCanvas.b();
    }

    private static void X() {
        for (int i2 = 0; i2 < a.length; ++i2) {
            if (a[i2] == null) continue;
            int n2 = com.xy.GameCanvas.c(com.xy.GameCanvas.SpriteAnimator[i2].b);
            int n3 = n2;
            n3 = n2;
            n3 = n2 - d;
            if (n3 > GameConfig.b) {
                com.xy.GameCanvas.SpriteAnimator[i2] = null;
                continue;
            }
            if (n3 < -(com.xy.GameCanvas.SpriteAnimator[i2].e + GameConfig.b)) break;
            a[i2].a();
        }
    }

    private static void a(Graphics graphics) {
        for (int i2 = 0; i2 < a.length; ++i2) {
            if (a[i2] == null) continue;
            int n2 = com.xy.GameCanvas.c(com.xy.GameCanvas.SpriteAnimator[i2].b);
            int n3 = n2;
            n3 = n2;
            n3 = n2 - d;
            if (n3 < -2 * com.xy.GameCanvas.SpriteAnimator[i2].e) break;
            a[i2].a(graphics);
        }
    }

    private static void b(Graphics graphics) {
        for (int i2 = 0; i2 < a.length; ++i2) {
            if (a[i2] == null) continue;
            int n2 = com.xy.GameCanvas.c(com.xy.GameCanvas.SpriteAnimator[i2].b);
            int n3 = n2;
            n3 = n2;
            n3 = n2 - d;
            if (n3 < -com.xy.GameCanvas.SpriteAnimator[i2].e) break;
            a[i2].b(graphics);
        }
    }

    private void c(Graphics graphics) {
        if (GameConfig.a == 128) {
            com.xy.SpriteAnimator.b(graphics, 11332605);
        } else {
            com.xy.SpriteAnimator.b(graphics, 6149375);
        }
        this.d(graphics);
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        this.d.a(graphics, 0, 0);
        this.d.a();
    }

    private void d(Graphics graphics) {
        int n2 = 91;
        if (GameConfig.a != 128 && GameConfig.a != 176 && GameConfig.a != 208) {
            if (GameConfig.a == 240 || GameConfig.a == 320) {
                this.Y();
                n2 = 91;
            } else if (GameConfig.a == 360) {
                this.Y();
                n2 = 191;
            }
        }
        com.xy.SpriteAnimator.a(graphics, this.z, -14, 14);
        if (this.A != null) {
            int n3 = GameConfig.a + this.A.getWidth();
            com.xy.SpriteAnimator.a(graphics, this.A, -this.A.getWidth() + (Integer.MAX_VALUE - c) % n3, n2);
        }
    }

    private void Y() {
        if (this.z == null) {
            this.z = com.xy.SpriteAnimator.a(GameConfig.a + "p9");
        }
        if (this.A == null) {
            this.A = com.xy.SpriteAnimator.a(GameConfig.a + "p10");
        }
    }

    private void e(Graphics graphics) {
        this.c(graphics);
        int n2 = 0;
        int[] nArray = new int[4];
        int[] nArray2 = new int[4];
        int[] nArray3 = new int[2];
        if (GameConfig.a == 128) {
            this.b(graphics, 120, GameConfig.b - 5);
            nArray3[0] = 5;
            nArray3[1] = 25;
            n2 = 10;
            nArray[0] = 30;
            nArray[1] = 55;
            nArray[2] = 75;
            nArray[3] = 95;
            nArray2[0] = 95;
            nArray2[1] = 55;
            nArray2[2] = 75;
            nArray2[3] = 95;
        } else if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
            n2 = 25;
            nArray[0] = 40;
            nArray[1] = 90;
            nArray[2] = 115;
            nArray[3] = 154;
            nArray2[0] = 110;
            nArray2[1] = 90;
            nArray2[2] = 115;
            nArray2[3] = 154;
        } else if (GameConfig.a == 208) {
            this.b(graphics, 180, 204);
            nArray3[0] = 5;
            nArray3[1] = 40;
            n2 = 37;
            nArray[0] = 51;
            nArray[1] = 90;
            nArray[2] = 115;
            nArray[3] = 154;
            nArray2[0] = 150;
            nArray2[1] = 90;
            nArray2[2] = 115;
            nArray2[3] = 154;
        } else if (GameConfig.a == 240) {
            this.b(graphics, 220, 260);
            nArray3[0] = 40;
            nArray3[1] = 80;
            n2 = 36;
            nArray[0] = 50;
            nArray[1] = 135;
            nArray[2] = 165;
            nArray[3] = 217;
            nArray2[0] = 168;
            nArray2[1] = 138;
            nArray2[2] = 168;
            nArray2[3] = 220;
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
            nArray3[0] = 12;
            nArray3[1] = 66;
            n2 = 63;
            nArray[0] = 100;
            nArray[1] = 113;
            nArray[2] = 143;
            nArray[3] = 173;
            nArray2[0] = 205;
            nArray2[1] = 116;
            nArray2[2] = 146;
            nArray2[3] = 176;
        } else if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
            nArray3[0] = 119;
            nArray3[1] = 178;
            n2 = 56;
            nArray[0] = 110;
            nArray[1] = 272;
            nArray[2] = 322;
            nArray[3] = 390;
            nArray2[0] = 234;
            nArray2[1] = 275;
            nArray2[2] = 325;
            nArray2[3] = 393;
        }
        this.a(graphics, "分数", nArray3[0]);
        this.a(graphics, com.xy.GameStrings.SpriteAnimator[this.j], nArray3[1]);
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "上篇", nArray[0] + this.n, nArray[1], 20, 20, 9, 0, 20, 0);
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "下篇", nArray[0] + this.n, nArray[2], 20, 20, 9, 0, 20, 0);
        nArray3 = new int[2];
        for (int i2 = 0; i2 < 2; ++i2) {
            nArray3[i2] = (GameConfig.b[(this.j << 1) + i2] + "").length();
            com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + GameConfig.b[(this.j << 1) + i2], nArray2[0] + this.n, nArray2[i2 + 1], 11, S.getHeight(), 11, 0, 17, 0);
        }
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "累计", nArray[0] + this.n, nArray[3], 20, 20, 9, 0, 20, 0);
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.SmsSender, nArray2[0] + this.n, nArray2[3], 11, S.getHeight(), 11, 0, 17, 0);
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        if (this.j > 0) {
            com.xy.SpriteAnimator.a(graphics, n2 + this.n, GameConfig.b >> 1, 0, 2, 4);
        }
        if (this.j < GameConfig.b.length / 2 - 1) {
            com.xy.SpriteAnimator.a(graphics, GameConfig.a - n2 + this.n, GameConfig.b >> 1, 0, 3, 4);
        }
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void f(Graphics graphics) {
        this.c(graphics);
        int n2 = 0;
        if (GameConfig.a == 240) {
            this.b(graphics, 240, 280);
            n2 = 30;
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
            n2 = 70;
        } else if (GameConfig.a == 360) {
            this.b(graphics, 330, 550);
            n2 = 63;
        }
        this.a(graphics, "选择角色", n2);
        if (this.v != null) {
            int n3;
            int n4;
            n2 = this.v.getWidth();
            int n5 = this.v.getHeight() / 8;
            int n6 = 56;
            int n7 = 85;
            if (GameConfig.a == 360) {
                n6 = 84;
                n7 = 165;
            }
            for (n4 = 0; n4 < 4; ++n4) {
                n3 = (n4 + 4 * ((GameConfig.f[n4] + 1) % 2)) * n5;
                com.xy.SpriteAnimator.a(graphics, this.v, n6 + this.n, n7 + n4 * (n5 + 8), 0, n3, n2, n5);
            }
            n4 = 35;
            n3 = 95;
            n2 = this.F.getWidth();
            n6 = this.F.getHeight() / 4;
            if (GameConfig.a == 360) {
                n4 = 54;
                n3 = 190;
            }
            com.xy.SpriteAnimator.a(graphics, this.F, n4 + this.n, n3 + this.f * (n5 + 8), 0, c % 4 * n6, n2, n6);
        }
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void g(Graphics graphics) {
        int n2;
        com.xy.SpriteAnimator.b(graphics, 14736072);
        this.h.a(graphics, 0, 0);
        int n3 = 0;
        if (GameConfig.a == 128) {
            n3 = 18;
        } else if (GameConfig.a == 176 || GameConfig.a == 208) {
            n3 = 22;
        } else if (GameConfig.a == 240) {
            n3 = 32;
        } else if (GameConfig.a == 320) {
            n3 = 30;
        } else if (GameConfig.a == 360) {
            n3 = 48;
        }
        int n4 = 0;
        int n5 = 0;
        while (n5 < GameConfig.d.length && GameConfig.d[n5] != 0) {
            n4 = n5++;
        }
        n5 = 0;
        int n6 = 0;
        int n7 = 0;
        if (GameConfig.a == 176) {
            n5 = 20;
            n6 = 15;
            n7 = 10;
        }
        if (GameConfig.a == 208) {
            n5 = 38;
            n6 = 15;
            n7 = 10;
        } else if (GameConfig.a == 240) {
            n5 = 18;
            n6 = 29;
            n7 = 23;
        } else if (GameConfig.a == 320) {
            n5 = 53;
            n6 = 1;
            n7 = 0;
        } else if (GameConfig.a == 360) {
            n5 = 28;
            n6 = 123;
            n7 = 113;
        }
        int n8 = this.o.getWidth();
        int n9 = this.o.getHeight() / 8;
        for (n2 = 0; n2 <= n4 / 2; ++n2) {
            com.xy.SpriteAnimator.a(graphics, this.o, n5, n6 + n2 * n3, 0, n2 * n9, n8, n9);
        }
        n2 = this.p.getWidth();
        n4 = this.p.getHeight() / 10;
        com.xy.SpriteAnimator.a(graphics, this.p, n5 - 6, n7 + this.f / 2 * n3, 0, c / 2 % 10 * n4, n2, n4);
        n4 = 0;
        n5 = 0;
        n6 = this.s.getWidth();
        n7 = this.s.getHeight() / 5;
        n8 = 0;
        if (GameConfig.a == 128) {
            if (GameConfig.b == 128) {
                n4 = 86;
                n5 = 14;
            } else {
                n4 = 85;
                n5 = 33;
            }
            n7 = this.s.getHeight();
        } else if (GameConfig.a == 176) {
            n4 = 143;
            n5 = 16;
        } else if (GameConfig.a == 208) {
            n4 = 161;
            n5 = 16;
        } else if (GameConfig.a == 240) {
            n4 = 198;
            n5 = 32;
        } else if (GameConfig.a == 320) {
            n4 = 232;
            n5 = 4;
        } else if (GameConfig.a == 360) {
            n4 = 297;
            n5 = 126;
        }
        n9 = 0;
        for (n2 = 0; n2 < GameConfig.d.length; ++n2) {
            if (GameConfig.d[n2] == -1) continue;
            if (GameConfig.d[n2] == 2) {
                if (n2 == 0 || n2 == 1 || n2 == 2 || n2 == 3) {
                    n8 = 1;
                }
                if (n2 == 4 || n2 == 5 || n2 == 6 || n2 == 7 || n2 == 8 || n2 == 9) {
                    n8 = 0;
                }
                if (n2 == 10 || n2 == 11) {
                    n8 = 2;
                }
                if (n2 == 12 || n2 == 13) {
                    n8 = 3;
                }
                if (n2 == 14 || n2 == 15) {
                    n8 = 4;
                }
                if (GameConfig.a == 128) {
                    n8 = 0;
                }
                if (n9 % 2 == 0) {
                    com.xy.SpriteAnimator.a(graphics, this.s, n4, n5 + n9 / 2 * n3, 0, n8 * n7, n6 / 2, n7);
                } else {
                    com.xy.SpriteAnimator.a(graphics, this.s, n4 + n6 / 2, n5 + n9 / 2 * n3, n6 / 2, n8 * n7, n6 / 2, n7);
                }
            }
            ++n9;
        }
        int[] nArray = new int[2];
        n4 = 0;
        if (GameConfig.a == 128) {
            nArray[0] = 25;
            nArray[1] = 46;
            n4 = GameConfig.b == 128 ? 11 : 29;
        } else if (GameConfig.a == 176) {
            nArray[0] = 69;
            nArray[1] = 91;
            n4 = 14;
        } else if (GameConfig.a == 208) {
            nArray[0] = 87;
            nArray[1] = 109;
            n4 = 14;
        } else if (GameConfig.a == 240) {
            nArray[0] = 89;
            nArray[1] = 127;
            n4 = 31;
        } else if (GameConfig.a == 320) {
            nArray[0] = 125;
            nArray[1] = 163;
            n4 = 1;
        } else if (GameConfig.a == 360) {
            nArray[0] = 135;
            nArray[1] = 195;
            n4 = 123;
        }
        n5 = this.r.getWidth();
        n6 = this.r.getHeight() / 2;
        n7 = 0;
        for (n8 = 0; n8 < GameConfig.d.length; ++n8) {
            if (GameConfig.d[n8] == -1) continue;
            if (GameConfig.d[n8] == 0) {
                n9 = n7 / 2 % 2;
                com.xy.SpriteAnimator.a(graphics, this.r, nArray[n7 % 2], n4 + n7 / 2 * n3, 0, n9 * n6, n5, n6);
            }
            ++n7;
        }
        int[] nArray2 = new int[]{0, 0};
        n9 = 0;
        n4 = this.q.getWidth();
        if (GameConfig.a == 128) {
            nArray2[0] = 28;
            nArray2[1] = 48;
            n9 = GameConfig.b == 128 ? 15 : 33;
        } else if (GameConfig.a == 176) {
            nArray2[0] = 74;
            nArray2[1] = 99;
            n9 = 18;
        } else if (GameConfig.a == 208) {
            nArray2[0] = 92;
            nArray2[1] = 117;
            n9 = 18;
        } else if (GameConfig.a == 240) {
            nArray2[0] = 99;
            nArray2[1] = 134;
            n9 = 32;
        } else if (GameConfig.a == 320) {
            nArray2[0] = 133;
            nArray2[1] = 168;
            n9 = 5;
        } else if (GameConfig.a == 360) {
            nArray2[0] = 149;
            nArray2[1] = 201;
            n9 = 125;
        }
        n5 = this.q.getHeight() / 4;
        com.xy.SpriteAnimator.a(graphics, this.q, nArray2[this.f % 2], n9 + this.f / 2 * n3 - 5, 0, c / 2 % 4 * n5, n4, n5);
        if (GameConfig.a == 240 || GameConfig.a == 360) {
            if (this.f / 2 != this.g) {
                this.j = GameConfig.a;
            }
            this.g = (byte)(this.f / 2);
            if (this.j < -com.xy.SpriteAnimator.GameRenderer.stringWidth(com.xy.GameStrings.SpriteData[this.f / 2]) - 40) {
                this.j = GameConfig.a;
            }
            this.j -= 3;
            graphics.setColor(0);
            if (GameConfig.a == 240) {
                graphics.setClip(40, GameConfig.b - 50, GameConfig.a - 80, 50);
                graphics.drawString(com.xy.GameStrings.SpriteData[this.f / 2], this.j, GameConfig.b - com.xy.SpriteAnimator.GameRenderer.getHeight() - 2, 20);
            } else if (GameConfig.a == 360) {
                graphics.setClip(0, 560, GameConfig.a, 50);
                graphics.drawString(com.xy.GameStrings.SpriteData[this.f / 2], this.j, 565, 20);
            }
        }
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void h(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (c % 20 == this.c[i2]) {
                this.d[i2] = 1;
            }
            if (this.d[i2] == 1) {
                this.a[i2].a(graphics, this.a[i2], this.b[i2]);
                this.a[i2].a();
            }
            if (!this.a[i2].a()) continue;
            this.d[i2] = 2;
        }
        this.l();
    }

    private void i(Graphics graphics) {
        this.k(graphics);
        int[] nArray = new int[2];
        if (GameConfig.a == 128) {
            this.b(graphics, 120, GameConfig.b);
            nArray[0] = 7;
            nArray[1] = 26;
        } else if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
            nArray[1] = 55;
        } else if (GameConfig.a == 208) {
            this.b(graphics, 160, 204);
            nArray[0] = 5;
            nArray[1] = 58;
        } else if (GameConfig.a == 240) {
            this.b(graphics, 220, 260);
            nArray[0] = 40;
            nArray[1] = 110;
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
            nArray[0] = 13;
            nArray[1] = 62;
        } else if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
            nArray[0] = 125;
            nArray[1] = 220;
        }
        this.a(graphics, "暂停", nArray[0]);
        int[] nArray2 = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
        String[] stringArray = new String[GameConfig.d.length];
        for (int i2 = 0; i2 < GameConfig.d.length; ++i2) {
            stringArray[i2] = GameConfig.d[i2];
        }
        switch (com.xy.SoundManager.SpriteAnimator) {
            case 0: {
                stringArray[2] = GameConfig.d[2] + " 关";
                break;
            }
            case 1: {
                stringArray[2] = GameConfig.d[2] + " 小";
                break;
            }
            case 2: {
                stringArray[2] = GameConfig.d[2] + " 中";
                break;
            }
            case 3: {
                stringArray[2] = GameConfig.d[2] + " 大";
            }
        }
        stringArray[3] = GameConfig.h[0] == 1 ? GameConfig.c[1] + " 开" : GameConfig.c[1] + " 关";
        this.a(graphics, stringArray, nArray[1], nArray2);
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void j(Graphics graphics) {
        this.k(graphics);
        int[] nArray = new int[3];
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        if (GameConfig.a == 128) {
            this.b(graphics, 128, GameConfig.b);
            nArray[0] = 5;
            nArray[1] = -50;
            nArray[2] = -50;
            n2 = 17;
            n3 = 115;
            n4 = 30;
            n5 = 18;
        } else if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
            n5 = 21;
        } else if (GameConfig.a == 208) {
            this.b(graphics, 180, 204);
            nArray[0] = 8;
            nArray[1] = 30;
            nArray[2] = 48;
            n2 = 38;
            n3 = 145;
            n4 = 92;
            n5 = 21;
        } else if (GameConfig.a == 240) {
            this.b(graphics, 220, 260);
            nArray[0] = 40;
            nArray[1] = 76;
            nArray[2] = 98;
            n2 = 50;
            n3 = 196;
            n4 = 128;
            n5 = 28;
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
            nArray[0] = 13;
            nArray[1] = 47;
            nArray[2] = 65;
            n2 = 67;
            n3 = 252;
            n4 = 90;
            n5 = 25;
        } else if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
            nArray[0] = 122;
            nArray[1] = 191;
            nArray[2] = 233;
            n2 = 89;
            n3 = 280;
            n4 = 289;
            n5 = 32;
        }
        this.a(graphics, "分数统计", nArray[0]);
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, com.xy.GameStrings.SpriteAnimator[d / 2], (GameConfig.a >> 1) + this.n, nArray[1], 20, 20, 9, 0, 17, 0);
        String string = "上篇";
        if (d % 2 == 1) {
            string = "下篇";
        }
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, string, (GameConfig.a >> 1) + this.n, nArray[2], 20, 20, 9, 0, 17, 0);
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "分数", n2 + this.n, n4, 20, 20, 9, 0, 20, 0);
        int n6 = ("" + com.xy.Player.Boss4Xiaosage).length();
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.Boss4Xiaosage, n3 - n6 * 11 + this.n, n4, 11, S.getHeight(), 11, 0, 20, 0);
        com.xy.SpriteAnimator.a(graphics, a[7], n2 + this.n, n4 + n5, 0, 0, a[7].getWidth(), a[7].getHeight() / 4);
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.Projectile, n2 + a[7].getWidth() + 4 + this.n, n4 + n5 + 3, 11, S.getHeight(), 11, 0, 20, 0);
        n6 = ("" + com.xy.Player.Projectile).length() + 2;
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, com.xy.Player.Projectile + "00", n3 - n6 * 11 + this.n, n4 + n5 + 3, 11, S.getHeight(), 11, 0, 20, 0);
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "时间", n2 + this.n, n4 + n5 * 2, 20, 20, 9, 0, 20, 0);
        n6 = (com.xy.Player.o + "").length();
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.o, n3 - n6 * 11 + this.n, n4 + n5 * 2, 11, S.getHeight(), 11, 0, 20, 0);
        if (com.xy.Player.o == com.xy.Player.s && com.xy.Player.Projectile == com.xy.Player.Collectible) {
            com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "总分", n2 + this.n, n4 + n5 * 3, 20, 20, 9, 0, 20, 0);
            n6 = ("" + com.xy.Player.SmsTask).length();
            com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.SmsTask, n3 - n6 * 11 + this.n, n4 + n5 * 3, 11, S.getHeight(), 11, 0, 20, 0);
            com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "累计", n2 + this.n, n4 + n5 * 4, 20, 20, 9, 0, 20, 0);
            n6 = ("" + com.xy.Player.SmsSender).length();
            com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.SmsSender, n3 - n6 * 11 + this.n, n4 + n5 * 4, 11, S.getHeight(), 11, 0, 20, 0);
        }
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void k(Graphics object) {
        com.xy.SpriteAnimator.b((Graphics)object, 0xFFFFFF);
        this.q((Graphics)object);
        if (d == 5 && this.a != null) {
            this.a.b((Graphics)object);
        }
        com.xy.TileMap.b(0, com.xy.TileMap.Projectile);
        com.xy.GameCanvas.a((Graphics)object);
        com.xy.Player.a((Graphics)object);
        com.xy.GameCanvas.b((Graphics)object);
        com.xy.GameCanvas.p((Graphics)object);
        com.xy.GameCanvas.l((Graphics)object);
        com.xy.GameCanvas.m((Graphics)object);
        com.xy.GameCanvas.n((Graphics)object);
        com.xy.GameCanvas.o((Graphics)object);
        com.xy.GameCanvas.r((Graphics)object);
        Graphics graphics = object;
        object = this;
        if (m != null) {
            if (com.xy.Player.GameCanvas > 0) {
                int n2 = m.getWidth();
                com.xy.SpriteAnimator.a(graphics, m, (GameConfig.a - n2) / 2, 10, 0, 0, n2, 14);
                if (com.xy.Player.GameCanvas < 32 && com.xy.Player.GameCanvas % 4 < 2) {
                    com.xy.SpriteAnimator.a(graphics, m, (GameConfig.a - n2) / 2, 10, 0, 25, n2, 14);
                }
                com.xy.SpriteAnimator.a(graphics, m, (GameConfig.a - n2) / 2, 15, 0, 15, n2 * com.xy.Player.GameCanvas / 160, 5);
                com.xy.SpriteAnimator.b(graphics, ((GameCanvas)object).x, (GameConfig.a >> 2) + 1 + ((GameConfig.a >> 1) - 2) * com.xy.Player.GameCanvas / 160, 11);
                return;
            }
        } else if (com.xy.Player.GameCanvas > 0) {
            if (com.xy.Player.GameCanvas < 32 && com.xy.Player.GameCanvas % 4 >= 2) {
                super.a(graphics, 0xFFAA00, 140);
                return;
            }
            super.a(graphics, 21759, 16711541);
        }
    }

    private static void l(Graphics graphics) {
        if (a[7] != null) {
            com.xy.SpriteAnimator.a(graphics, a[7], 4, 2, 0, 0, a[7].getWidth(), a[7].getHeight() / 4);
        }
        int n2 = 0;
        int n3 = 0;
        if (GameConfig.a == 128) {
            n2 = 17;
            n3 = 0;
        } else if (GameConfig.a == 176) {
            n2 = 32;
            n3 = 4;
        } else if (GameConfig.a == 208) {
            n2 = 32;
            n3 = 4;
        } else if (GameConfig.a == 240) {
            n2 = 32;
            n3 = 4;
        } else if (GameConfig.a == 320) {
            n2 = 32;
            n3 = 4;
        } else if (GameConfig.a == 360) {
            n2 = 48;
            n3 = 10;
        }
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + com.xy.Player.Collectible, n2, n3, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void m(Graphics graphics) {
        int n2;
        if (com.xy.Player.SpriteAnimator == 3) {
            if (w != null && a[7] != null) {
                com.xy.SpriteAnimator.a(graphics, w, 2, a[7].getHeight() / 4 + 2);
            }
        } else {
            int[][] nArrayArray = new int[][]{{164, 0, 28, 23}, {148, 0, 28, 23}, {158, 0, 28, 24}, {0, 0, 0, 0}};
            if (GameConfig.a == 128) {
                nArrayArray[0][0] = 76;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 14;
                nArrayArray[0][3] = 12;
            } else if (GameConfig.a == 176 || GameConfig.a == 208) {
                nArrayArray[0][0] = 115;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 19;
                nArrayArray[0][3] = 16;
            } else if (GameConfig.a != 240 && GameConfig.a == 360) {
                nArrayArray[0][0] = 246;
                nArrayArray[0][1] = 0;
                nArrayArray[0][2] = 42;
                nArrayArray[0][3] = 34;
                nArrayArray[1][0] = 221;
                nArrayArray[1][1] = 0;
                nArrayArray[1][2] = 42;
                nArrayArray[1][3] = 33;
                nArrayArray[2][0] = 235;
                nArrayArray[2][1] = 0;
                nArrayArray[2][2] = 42;
                nArrayArray[2][3] = 35;
            }
            com.xy.SpriteAnimator.a(graphics, com.xy.Player.SpriteAnimator, 2, a[7].getHeight() / 4 + 6, nArrayArray[com.xy.Player.SpriteAnimator][0], nArrayArray[com.xy.Player.SpriteAnimator][1], nArrayArray[com.xy.Player.SpriteAnimator][2], nArrayArray[com.xy.Player.SpriteAnimator][3]);
        }
        if ((n2 = com.xy.Player.InputManager - 1) < 0) {
            n2 = 0;
        }
        int n3 = 0;
        int n4 = 0;
        if (GameConfig.a == 128) {
            n3 = 17;
            n4 = 14;
        } else if (GameConfig.a == 176) {
            n3 = 32;
            n4 = 24;
        } else if (GameConfig.a == 208) {
            n3 = 32;
            n4 = 20;
        } else if (GameConfig.a == 240) {
            n3 = 32;
            n4 = 29;
        } else if (GameConfig.a == 320) {
            n3 = 32;
            n4 = 29;
        } else if (GameConfig.a == 360) {
            n3 = 48;
            n4 = 47;
        }
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, "" + n2, n3, n4, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void n(Graphics graphics) {
        String string = "" + com.xy.Player.Boss2DarkMage % 60;
        if (string.length() == 1) {
            string = "0" + string;
        }
        string = com.xy.Player.Boss2DarkMage / 60 + ":" + string;
        int n2 = string.length();
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, string, GameConfig.a - n2 * 11, 2, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void o(Graphics graphics) {
        String string = "" + com.xy.Player.Boss4Xiaosage;
        int n2 = string.length();
        com.xy.SpriteAnimator.a(S, com.xy.GameStrings.Projectile, graphics, string, GameConfig.a - n2 * 11, 22, 11, S.getHeight(), 11, 0, 20, 0);
    }

    private static void p(Graphics graphics) {
        if (T != null && U != null) {
            int n2 = T.getHeight();
            int n3 = GameConfig.a - 13;
            int n4 = (GameConfig.b - n2) / 2;
            int n5 = n2 * (com.xy.TileMap.SpriteAnimator - GameConfig.b - com.xy.TileMap.Projectile) / (com.xy.TileMap.SpriteAnimator - GameConfig.b);
            com.xy.SpriteAnimator.a(graphics, T, n3, n4, 0, 0, 12, n2);
            com.xy.SpriteAnimator.a(graphics, T, n3 + 4, n4, 13, 0, 4, n2);
            com.xy.SpriteAnimator.a(graphics, T, n3, n4, 0, 0, 12, n2 - n5);
            com.xy.SpriteAnimator.a(graphics, U, n3 - U.getWidth(), n4 + n2 - n5 - U.getHeight() / 2 - 3);
            return;
        }
        int n6 = GameConfig.a - 8;
        int n7 = GameConfig.b >> 2;
        int n8 = GameConfig.b >> 1;
        graphics.setClip(n6, n7, 4, n8 + 1);
        graphics.setColor(0xFF0000);
        graphics.fillRect(n6 + 1, n7, 2, n8);
        int n9 = n8 * (com.xy.TileMap.SpriteAnimator - GameConfig.b - com.xy.TileMap.Projectile) / (com.xy.TileMap.SpriteAnimator - GameConfig.b);
        graphics.setColor(0xFFFF00);
        graphics.fillRect(n6 + 1, n7 + n8 - n9, 2, n9);
        graphics.setColor(0);
        graphics.drawRect(n6, n7, 3, n8);
        graphics.setClip(0, 0, 240, 320);
        com.xy.SpriteAnimator.a(graphics, GameConfig.a - 14, n7 + n8 - n9, 0, 3, 6);
        com.xy.SpriteAnimator.a(graphics, GameConfig.a - 15, n7 + n8 - n9, 0xFF6633, 3, 4);
    }

    private void q(Graphics object) {
        int n2 = (420 - GameConfig.b) * (com.xy.TileMap.SpriteAnimator - GameConfig.b - com.xy.TileMap.Projectile) / (com.xy.TileMap.SpriteAnimator - GameConfig.b);
        if (n2 > 420 - GameConfig.b) {
            n2 = 420 - GameConfig.b;
        }
        switch (d) {
            case 0: 
            case 1: {
                com.xy.SpriteAnimator.a((Graphics)object, this.N, GameConfig.a - this.N.getWidth(), GameConfig.b - 420 + n2);
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                com.xy.SpriteAnimator.a((Graphics)object, this.N, 0, GameConfig.b - 420 + n2);
                break;
            }
            case 7: {
                com.xy.SpriteAnimator.a((Graphics)object, this.N, 0, GameConfig.b - 420 + n2);
                com.xy.SpriteAnimator.a((Graphics)object, this.N, this.N.getWidth(), GameConfig.b - 420 + n2);
                com.xy.SpriteAnimator.a((Graphics)object, this.N, 2 * this.N.getWidth(), GameConfig.b - 420 + n2);
                break;
            }
            default: {
                com.xy.SpriteAnimator.a((Graphics)object, this.N, GameConfig.a - this.N.getWidth(), GameConfig.b - 420 + n2);
            }
        }
        switch (d) {
            case 2: 
            case 3: {
                com.xy.SpriteAnimator.a((Graphics)object, 2, this.c);
                return;
            }
            case 6: 
            case 7: {
                int n3;
                int n4 = GameConfig.b - 420 + n2;
                Graphics graphics = object;
                object = this;
                for (n3 = 0; n3 < ((GameCanvas)object).e.length; ++n3) {
                    if (com.xy.SpriteAnimator.a(0, 99) != 0) continue;
                    ((GameCanvas)object).a[n3] = true;
                }
                for (n3 = 0; n3 < ((GameCanvas)object).e.length; ++n3) {
                    if (((GameCanvas)object).a[n3]) {
                        if (c % 3 == 0) {
                            int n5 = n3;
                            ((GameCanvas)object).g[n5] = ((GameCanvas)object).g[n5] + 1;
                        }
                        if (((GameCanvas)object).g[n3] > 2) {
                            ((GameCanvas)object).g[n3] = 0;
                            ((GameCanvas)object).a[n3] = false;
                        }
                    }
                    com.xy.SpriteAnimator.a(graphics, ((GameCanvas)object).J, ((GameCanvas)object).e[n3], ((GameCanvas)object).f[n3] + n4, ((GameCanvas)object).g[n3] * ((GameCanvas)object).J.getWidth() / 3, 0, ((GameCanvas)object).J.getWidth() / 3, ((GameCanvas)object).J.getHeight());
                }
                return;
            }
            case 10: 
            case 11: {
                if (this.O != null) {
                    if (this.t == 1) {
                        ++this.s;
                        if (this.s >= 0) {
                            this.t = 0;
                        }
                    } else {
                        --this.s;
                        if (this.s <= GameConfig.a - this.O.getWidth()) {
                            this.t = 1;
                        }
                    }
                    com.xy.SpriteAnimator.a((Graphics)object, this.O, this.s, GameConfig.b - 420 + n2);
                }
                if (this.P == null) break;
                com.xy.SpriteAnimator.a((Graphics)object, this.P, GameConfig.a - this.P.getWidth(), GameConfig.b - 420 + n2);
            }
        }
    }

    private static void r(Graphics graphics) {
        if (com.xy.Player.Boss7ChickenClaw >= 0) {
            if (com.xy.Player.Boss7ChickenClaw % 4 < 2) {
                com.xy.SpriteAnimator.a(R, com.xy.GameStrings.SpriteData, graphics, a[0] + a[1], GameConfig.a / 2, GameConfig.b / 10, 25, 25, 11, 0, 17, 0);
            }
        } else {
            com.xy.GameCanvas.SpriteAnimator[0] = "";
            com.xy.GameCanvas.SpriteAnimator[1] = "";
        }
        --com.xy.Player.Boss7ChickenClaw;
    }

    private void a(Graphics graphics, int n2, int n3) {
        graphics.setClip(GameConfig.a >> 2, 10, GameConfig.a >> 1, 8);
        graphics.setColor(n2);
        graphics.fillRect(GameConfig.a >> 2, 10, GameConfig.a >> 1, 8);
        graphics.setColor(n3);
        graphics.fillRect((GameConfig.a >> 2) + 2, 12, ((GameConfig.a >> 1) - 2) * com.xy.Player.GameCanvas / 160, 4);
        com.xy.SpriteAnimator.b(graphics, this.x, (GameConfig.a >> 2) + 1 + ((GameConfig.a >> 1) - 2) * com.xy.Player.GameCanvas / 160, 7);
    }

    private void s(Graphics graphics) {
        this.c(graphics);
        if (GameConfig.a == 128) {
            this.b(graphics, 120, GameConfig.b - 5);
        } else if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
        } else if (GameConfig.a == 208) {
            this.b(graphics, 160, 204);
        } else if (GameConfig.a == 240) {
            this.b(graphics, 220, 260);
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
        } else if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
        }
        com.xy.SpriteAnimator.b(graphics, "正在获取积分", this.n + GameConfig.a / 2, GameConfig.b / 2, 0, 0xFEFEFE, 17);
    }

    private void t(Graphics graphics) {
        this.c(graphics);
        if (GameConfig.a == 128) {
            this.b(graphics, 120, GameConfig.b - 5);
        } else if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
        } else if (GameConfig.a == 208) {
            this.b(graphics, 160, 204);
        } else if (GameConfig.a == 240) {
            this.b(graphics, 230, 300);
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
            graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
            graphics.setColor(15394766);
            graphics.fillRect(42, 15, 236, 218);
        } else if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
        }
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, "QQ社区", 0, GameConfig.b - 20, 20, 20, 9, 0, 20, 1);
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void u(Graphics graphics) {
        this.c(graphics);
        if (GameConfig.a == 128) {
            this.b(graphics, 120, GameConfig.b - 5);
        } else if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
        } else if (GameConfig.a == 208) {
            this.b(graphics, 160, 204);
        } else if (GameConfig.a == 240) {
            this.b(graphics, 220, 260);
        } else if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
        } else if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
        }
        com.xy.SpriteAnimator.b(graphics, "获取QQ积分失败", this.n + GameConfig.a / 2, GameConfig.b / 2, 0, 0xFEFEFE, 17);
        com.xy.SpriteAnimator.a(graphics, 0);
    }

    private void a(Graphics graphics, String string, int n2) {
        com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, string, this.n + GameConfig.a / 2, n2, 20, 20, 9, 0, 17, 0);
    }

    private void a(Graphics graphics, String[] stringArray, int n2, int[] nArray) {
        int n3;
        this.f = n2;
        this.e = 26;
        this.g = stringArray.length;
        if (GameConfig.a == 360) {
            this.e = 41;
        }
        for (n3 = 0; n3 < this.g; ++n3) {
            com.xy.SpriteAnimator.a(Q, com.xy.GameStrings.SpriteAnimator, graphics, stringArray[n3], this.n + GameConfig.a / 2, n2 + n3 * this.e, 20, 20, 9, 2, 17, nArray[n3]);
        }
        if (this.i) {
            n3 = stringArray[this.f].length() * 20;
            int n4 = GameConfig.a / 2 - n3 / 2 - this.F.getWidth() - 15;
            if (n4 < 18) {
                n4 = 18;
            }
            n2 = n2 + 0 + this.f * this.e;
            if (GameConfig.a == 128) {
                com.xy.SpriteAnimator.a(graphics, this.F, n4, n2);
                return;
            }
            int n5 = this.F.getWidth();
            n3 = this.F.getHeight() / 4;
            com.xy.SpriteAnimator.a(graphics, this.F, n4, n2, 0, c % 4 * n3, n5, n3);
        }
    }

    private void b(Graphics graphics, int n2, int n3) {
        int n4 = (GameConfig.a - n2) / 2 + this.n;
        int n5 = (GameConfig.b - n3) / 2;
        int n6 = n3 - GameConfig.a[0][3] - GameConfig.a[2][3];
        int n7 = n2 - 2 * GameConfig.a[0][2];
        graphics.setColor(15783565);
        graphics.setClip(n4 + GameConfig.a[6][2] - 1, n5 + GameConfig.a[4][3] - 1, n7 + 2, n6 + 2);
        graphics.fillRect(n4 + GameConfig.a[6][2] - 1, n5 + GameConfig.a[4][3] - 1, n7 + 2, n6 + 2);
        if (this.L != null) {
            --this.r;
            if (this.r < 20 - this.L.getWidth()) {
                this.r = GameConfig.a;
            }
            graphics.setClip(20 + this.n, n5 + n3 - GameConfig.a[5][3] - this.K.getHeight() - this.L.getHeight(), GameConfig.a - 40 + this.n, this.L.getHeight());
            graphics.drawImage(this.L, this.r + this.n, n5 + n3 - GameConfig.a[5][3] - this.K.getHeight() - this.L.getHeight(), 20);
        }
        if (this.K != null) {
            com.xy.SpriteAnimator.b(graphics, this.K, GameConfig.a / 2 + this.n, n5 + n3 - GameConfig.a[5][3] - this.K.getHeight());
        }
        if (this.E == null) {
            graphics.setColor(15783565);
            graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
            graphics.fillRect(n4, n5, n2, n3);
            graphics.setColor(10323004);
            graphics.drawRect(n4, n5, n2, n3);
        } else {
            int n8;
            com.xy.SpriteAnimator.a(graphics, this.E, n4, n5, GameConfig.a[0][0], GameConfig.a[0][1], GameConfig.a[0][2], GameConfig.a[0][3]);
            com.xy.SpriteAnimator.a(graphics, this.E, n4 + n2 - GameConfig.a[1][2], n5, GameConfig.a[1][0], GameConfig.a[1][1], GameConfig.a[1][2], GameConfig.a[1][3]);
            com.xy.SpriteAnimator.a(graphics, this.E, n4, n5 + n3 - GameConfig.a[2][3], GameConfig.a[2][0], GameConfig.a[2][1], GameConfig.a[2][2], GameConfig.a[2][3]);
            com.xy.SpriteAnimator.a(graphics, this.E, n4 + n2 - GameConfig.a[3][2], n5 + n3 - GameConfig.a[3][3], GameConfig.a[3][0], GameConfig.a[3][1], GameConfig.a[3][2], GameConfig.a[3][3]);
            int n9 = n7 / GameConfig.a[4][2];
            for (n8 = 0; n8 < n9; ++n8) {
                com.xy.SpriteAnimator.a(graphics, this.E, n4 + GameConfig.a[0][2] + n8 * GameConfig.a[4][2], n5, GameConfig.a[4][0], GameConfig.a[4][1], GameConfig.a[4][2], GameConfig.a[4][3]);
                com.xy.SpriteAnimator.a(graphics, this.E, n4 + GameConfig.a[2][2] + n8 * GameConfig.a[5][2], n5 + n3 - GameConfig.a[5][3], GameConfig.a[5][0], GameConfig.a[5][1], GameConfig.a[5][2], GameConfig.a[5][3]);
            }
            n8 = n7 % GameConfig.a[4][2];
            if (n8 > 0) {
                com.xy.SpriteAnimator.a(graphics, this.E, n4 + GameConfig.a[0][2] + n9 * GameConfig.a[4][2], n5, GameConfig.a[4][0], GameConfig.a[4][1], n8, GameConfig.a[4][3]);
                com.xy.SpriteAnimator.a(graphics, this.E, n4 + GameConfig.a[2][2] + n9 * GameConfig.a[5][2], n5 + n3 - GameConfig.a[5][3], GameConfig.a[5][0], GameConfig.a[5][1], n8, GameConfig.a[5][3]);
            }
            for (n7 = 0; n7 < n6 / GameConfig.a[6][3]; ++n7) {
                com.xy.SpriteAnimator.a(graphics, this.E, n4, n5 + GameConfig.a[0][3] + n7 * GameConfig.a[6][3], GameConfig.a[6][0], GameConfig.a[6][1], GameConfig.a[6][2], GameConfig.a[6][3]);
                com.xy.SpriteAnimator.a(graphics, this.E, n4 + n2 - GameConfig.a[7][2], n5 + GameConfig.a[0][3] + n7 * GameConfig.a[7][3], GameConfig.a[7][0], GameConfig.a[7][1], GameConfig.a[7][2], GameConfig.a[7][3]);
            }
            n7 = n6 % GameConfig.a[6][3];
            if (n7 > 0) {
                com.xy.SpriteAnimator.a(graphics, this.E, n4, n5 + GameConfig.a[0][3] + n6 / GameConfig.a[6][3] * GameConfig.a[6][3], GameConfig.a[6][0], GameConfig.a[6][1], GameConfig.a[6][2], n7);
                com.xy.SpriteAnimator.a(graphics, this.E, n4 + n2 - GameConfig.a[7][2], n5 + GameConfig.a[0][3] + n6 / GameConfig.a[7][3] * GameConfig.a[7][3], GameConfig.a[7][0], GameConfig.a[7][1], GameConfig.a[7][2], n7);
            }
        }
        com.xy.SpriteAnimator.a(graphics, this.G, n4, n5);
        com.xy.SpriteAnimator.a(graphics, this.H, n4 + n2 - this.H.getWidth(), n5);
        com.xy.SpriteAnimator.a(graphics, this.I, n4 + n2 - this.I.getWidth(), n5 + n3 - this.I.getHeight());
    }

    private void a(Graphics graphics, String string) {
        if (GameConfig.a == 128) {
            this.b(graphics, 120, GameConfig.b - 5);
            if (GameConfig.b == 128) {
                com.xy.SpriteAnimator.a(graphics, string, 10 + this.n, 15, 102, 89, 0);
                return;
            }
            if (GameConfig.b == 149) {
                com.xy.SpriteAnimator.a(graphics, string, 10 + this.n, 15, 102, 89, 0);
                return;
            }
            com.xy.SpriteAnimator.a(graphics, string, 10 + this.n, 28, 102, 98, 0);
            return;
        }
        if (GameConfig.a == 176) {
            this.b(graphics, 160, 204);
            com.xy.SpriteAnimator.a(graphics, string, 32 + this.n, 44, 115, 130, 0);
            return;
        }
        if (GameConfig.a == 208) {
            this.b(graphics, 160, 204);
            com.xy.SpriteAnimator.a(graphics, string, 42 + this.n, 54, 128, 105, 0);
            return;
        }
        if (GameConfig.a == 240) {
            this.b(graphics, 220, 260);
            com.xy.SpriteAnimator.a(graphics, string, 42 + this.n, 74, 158, 185, 0);
            return;
        }
        if (GameConfig.a == 320) {
            this.b(graphics, 260, 240);
            com.xy.SpriteAnimator.a(graphics, string, 62 + this.n, 40, 198, 160, 0);
            return;
        }
        if (GameConfig.a == 360) {
            this.b(graphics, 320, 430);
            com.xy.SpriteAnimator.a(graphics, string, 76 + this.n, 178, 212, 320, 0);
        }
    }

    private void a(Graphics graphics, int n2) {
        if (this.i == 0) {
            return;
        }
        Image[] imageArray = new Image[6];
        Image[] imageArray2 = imageArray;
        imageArray[0] = this.b[0];
        imageArray2[1] = this.b[0];
        imageArray2[2] = this.b[2];
        imageArray2[3] = this.b[4];
        imageArray2[4] = this.b[6];
        imageArray2[5] = this.b[6];
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        if (((byte)n2 & 1) != 0) {
            imageArray2[0] = this.b[1];
        }
        if (((byte)n2 & 2) != 0) {
            imageArray2[1] = this.b[1];
        }
        if (((byte)n2 & 4) != 0) {
            imageArray2[2] = this.b[3];
        }
        if (((byte)n2 & 8) != 0) {
            imageArray2[3] = this.b[5];
        }
        if (((byte)n2 & 0x10) != 0) {
            imageArray2[4] = this.b[7];
        }
        if (((byte)n2 & 0x20) != 0) {
            imageArray2[5] = this.b[7];
        }
        graphics.drawImage(imageArray2[0], (GameConfig.a >> 1) - 82, GameConfig.b, 40);
        graphics.drawRegion(imageArray2[1], 0, 0, imageArray2[1].getWidth(), imageArray2[1].getHeight(), 2, (GameConfig.a >> 1) + 82, GameConfig.b, 36);
        graphics.drawImage(imageArray2[2], GameConfig.a >> 1, GameConfig.b, 33);
        graphics.drawImage(imageArray2[3], GameConfig.a >> 1, 0, 17);
        graphics.drawImage(imageArray2[4], (GameConfig.a >> 1) - 82, GameConfig.b - 90, 40);
        graphics.drawRegion(imageArray2[5], 0, 0, imageArray2[1].getWidth(), imageArray2[1].getHeight(), 2, (GameConfig.a >> 1) + 82, GameConfig.b - 90, 36);
    }

    public static int a(int n2) {
        return n2 - d;
    }

    public static int b(int n2) {
        return n2 * GameConfig.a >> 7;
    }

    public static int c(int n2) {
        return n2 * GameConfig.b >> 7;
    }

    static {
        b = false;
        l = 0;
        c = 0;
        m = 0;
        c = false;
        d = 0;
        a = new Projectile[300];
        a = new String[]{"", ""};
        a = new Image[19];
    }
}

