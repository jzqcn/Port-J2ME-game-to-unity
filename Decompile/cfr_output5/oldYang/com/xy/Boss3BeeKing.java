/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Boss;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Boss3BeeKing
extends Boss {
    private static int e = 0;
    private static int f = 0;
    private byte b;
    private int g;
    private boolean c;
    private int h;
    private int[][] a;
    private Image[] a = new int[3][3];

    public Boss3BeeKing(int n2) {
        super(80);
        if (GameConfig.a != 128) {
            if (GameConfig.a == 176) {
                e = 104;
                f = 84;
            } else if (GameConfig.a == 208) {
                e = 103;
                f = 84;
            } else if (GameConfig.a == 240) {
                e = 104;
                f = 86;
            } else if (GameConfig.a == 320) {
                e = 103;
                f = 80;
            } else if (GameConfig.a == 360) {
                e = 103;
                f = 83;
            }
        }
        this.c((byte)0);
        this.b = 0;
        this.g = 0;
        this.c = true;
        for (n2 = 0; n2 < 3; ++n2) {
            this.a[n2][0] = -1;
        }
        this.f();
    }

    public final void f() {
        this.a = null;
        this.a = new Image[1];
        try {
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.a[0] = null;
            this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss3");
            this.a = (int[][])new TextTyper();
            this.a.a(GameConfig.a + "boss3.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.a.a(0, this.a[0]);
            }
            this.a = (int[][])new GameRenderer((TextTyper)this.a);
            this.a(0, true);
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
                this.a(0, false);
                return;
            }
            case 1: {
                this.c = true;
                this.b = 0;
                this.g = 0;
                return;
            }
            case 2: {
                this.h = 0;
            }
        }
    }

    public final void b(byte by) {
        block15: {
            switch (by) {
                case 0: {
                    if (!this.a.a()) break;
                    this.c((byte)1);
                    break;
                }
                case 1: {
                    Boss3BeeKing o2 = this;
                    if (o2.a != false || !o2.c) break;
                    o2.c = false;
                    if (o2.g > 0) {
                        o2.g = 0;
                        o2.b = (byte)(o2.b ^ 1);
                    }
                    ++o2.g;
                    if (o2.b == 0) {
                        o2.a.b(1);
                        o2.a.a(false);
                        break;
                    }
                    o2.a.b(2);
                    o2.a.a(false);
                    break;
                }
                case 2: {
                    if (this.h >= 32) {
                        GameCanvas.d = true;
                    }
                    ++this.h;
                }
            }
            int n2 = this.a();
            by = (byte)n2;
            if (n2 == 0) {
                if (Boss3BeeKing.b()) {
                    Player.d();
                    int n3 = Player.b;
                    Boss3BeeKing o3 = this;
                    if (o3.a == false) {
                        o3.a = (int[][])false;
                        o3.a = (int[][])true;
                        o3.a = o3.a - n3;
                        if (o3.a <= 0) {
                            o3.a = (int[][])false;
                            o3.c();
                        } else {
                            o3.b();
                        }
                    }
                    int n4 = Player.d;
                    n3 = Player.c;
                    o3 = this;
                    for (int i2 = 0; i2 < 3; ++i2) {
                        if (o3.a[i2][0] != -1) continue;
                        o3.a[i2][0] = 0;
                        o3.a[i2][1] = n3;
                        o3.a[i2][2] = n4;
                        break block15;
                    }
                    return;
                }
                this.i();
                return;
            }
            if (by == 2 || by == 1) {
                Boss3BeeKing.j();
            }
        }
    }

    public final void b() {
        this.a.b(3);
        this.a.a(true);
        this.c = true;
        this.g = 0;
        this.b = (byte)(this.b ^ 1);
    }

    public final void d() {
        this.c((byte)2);
        this.a.b(3);
        this.a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics, this.d + GameCanvas.a, this.e + GameCanvas.b);
            this.a.a();
            if (this.a.a()) {
                this.c = true;
            }
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.a[i2][0] == -1) continue;
            int n2 = GameCanvas.d.getWidth();
            int n3 = GameCanvas.d.getHeight() / 4;
            if (GameConfig.a == 128 || GameConfig.a == 176) {
                n3 = GameCanvas.d.getHeight() / 2;
            }
            com.xy.SpriteAnimator.a(graphics, GameCanvas.d, GameCanvas.b(this.a[i2][1]) - n2 / 2, GameCanvas.a(GameCanvas.c(this.a[i2][2])) - n3 / 2, 0, this.a[i2][0] * n3, n2, n3);
            int[] nArray = this.a[i2];
            nArray[0] = nArray[0] + 1;
            if (this.a[i2][0] != 3) continue;
            this.a[i2][0] = -1;
        }
    }

    public final void e() {
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.a[0] = null;
        }
    }
}

