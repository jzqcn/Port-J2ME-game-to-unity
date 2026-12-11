/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Boss;
import com.xy.Player;
import com.xy.GameCanvas;
import com.xy.TileMap;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Boss2DarkMage
extends Boss {
    private static int e = 0;
    private static int f = 0;
    private int g;
    private int h;
    private TextTyper b;
    private SpriteAnimator b;
    private Image[] a;
    private int[] a = new int[]{0, 3, 0, 3, 1, 2, 1, 2};
    private int i = 0;

    public Boss2DarkMage(int n2) {
        super(80);
        if (GameConfig.a != 128) {
            if (GameConfig.a == 176) {
                e = 64;
                f = 80;
            } else if (GameConfig.a == 208) {
                e = 64;
                f = 82;
            } else if (GameConfig.a == 240) {
                e = 64;
                f = 82;
            } else if (GameConfig.a == 320) {
                e = 64;
                f = 110;
            } else if (GameConfig.a == 360) {
                e = 64;
                f = 65;
            }
        }
        this.c((byte)0);
        this.f();
    }

    public final void f() {
        this.a = null;
        this.a = new Image[1];
        try {
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.a[0] = null;
            this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss2");
            this.a = new TextTyper();
            this.a.a(GameConfig.a + "boss2_0.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.a.a(0, this.a[0]);
            }
            this.a = new GameRenderer((TextTyper)this.a);
            this.a(0, true);
            int[] nArray3 = new int[]{0};
            nArray2 = new int[]{};
            this.b = new TextTyper();
            this.b.a(GameConfig.a + "boss2_1.dat", nArray3, nArray2);
            for (int i3 = 0; i3 <= 0; ++i3) {
                this.b.a(0, this.a[0]);
            }
            this.b = new GameRenderer(this.b);
            this.b.b(0);
            this.b.a(true);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(byte by) {
        switch (by) {
            case 0: {
                this.a(e, f);
                return;
            }
            case 1: {
                this.a(1, true);
                return;
            }
            case 2: {
                this.i = 1;
                this.a(2, true);
                return;
            }
            case 3: {
                this.a.b(6);
                this.a.a(true);
                this.g = 0;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(byte by) {
        block14: {
            switch (by) {
                case 0: {
                    if (GameCanvas.a != 18) break;
                    this.c((byte)1);
                    break;
                }
                case 1: {
                    if (this.f < 20) break;
                    this.c((byte)2);
                    break;
                }
                case 2: {
                    if (this.a != false) break;
                    this.h = (this.h + 11) % 1440;
                    break;
                }
                case 3: {
                    if (this.g >= 32) {
                        GameCanvas.d = true;
                    }
                    ++this.g;
                }
            }
            if (by != 2) return;
            int n2 = this.a();
            by = (byte)n2;
            if (n2 == 0) {
                if (Boss2DarkMage.b()) {
                    Boss2DarkMage.h();
                    short s2 = Player.b;
                    Boss2DarkMage p2 = this;
                    if (p2.a != false) return;
                    p2.a = (Image[])false;
                    p2.a = (Image[])true;
                    p2.a -= s2;
                    if (p2.a <= 0) {
                        p2.a = (Image[])false;
                        p2.c();
                        return;
                    }
                    p2.b();
                    return;
                }
                this.i();
                return;
            }
            Boss2DarkMage p3 = this;
            if (p3.a != 2) return;
            int n3 = 0;
            while (n3 < 2) {
                short[][] sArray = p3.b.a(0, p3.b.d(), n3, 0, 0, 0, 0, 0);
                if (sArray != null && sArray.length != 0) {
                    for (int i2 = 0; i2 < sArray.length; ++i2) {
                        if (Player.f <= p3.d + sArray[i2][0] || Player.f >= p3.d + sArray[i2][0] + sArray[i2][2] || Player.g <= p3.e + sArray[i2][1] || Player.g - Player.b >= p3.e + sArray[i2][1] + sArray[i2][3]) {
                            continue;
                        }
                        break block14;
                    }
                }
                ++n3;
            }
            return;
        }
        boolean bl = true;
        if (!bl) return;
        Boss2DarkMage.j();
    }

    public final void b() {
        this.a.b(6);
        this.a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.a.b(6);
        this.a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics, (int)(this.b + GameCanvas.a), this.c - TileMap.c + GameCanvas.b);
            this.a.a();
        }
    }

    public final void e(Graphics graphics) {
        if (this.a != 2) {
            return;
        }
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        this.b.a(graphics, (int)this.b, this.c);
        if (this.a == false) {
            this.b.a();
        }
        if (this.b.c() == 8) {
            Boss2DarkMage p2 = this;
            p2.a.b(2 + p2.a[p2.i]);
            p2.a.a(true);
            p2.b.b(p2.a[p2.i]);
            p2.b.a(false);
            p2.i = p2.i < p2.a.length - 1 ? ++p2.i : 0;
        }
        if (GameCanvas.a == 18) {
            this.d(graphics);
        }
    }

    public final void e() {
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.a[0] = null;
        }
    }
}

