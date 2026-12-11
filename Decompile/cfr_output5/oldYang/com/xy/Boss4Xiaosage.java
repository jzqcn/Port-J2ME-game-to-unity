/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Projectile;
import com.xy.Boss;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Boss4Xiaosage
extends Boss {
    private byte b;
    private int e;
    private int f;
    private int g;
    private static final int[] a = new int[]{24, 74, 56, 74, 88, 74};
    private Projectile[] a;
    private Image[] a;

    public Boss4Xiaosage(int n2) {
        super(80);
        this.c((byte)0);
        this.b = 0;
        this.g = 0;
        this.a = new Projectile[3];
        for (n2 = 0; n2 < 3; ++n2) {
            this.a[n2] = null;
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
            this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss4");
            this.a = (int[])new TextTyper();
            this.a.a(GameConfig.a + "boss4.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.a.a(0, this.a[0]);
            }
            this.a = (int[])new GameRenderer((TextTyper)this.a);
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
                this.a(32, -10);
                this.a(1024);
                this.b(32, 48);
                this.b = 0;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.e = com.xy.SpriteAnimator.a(32, 80);
                this.f = 16;
                this.b = 0;
                this.b(96, 48);
                return;
            }
            case 3: {
                this.b(this.c >> 10, -10);
            }
        }
    }

    public final void b(byte by) {
        int n2;
        int n3;
        int n4;
        switch (by) {
            case 0: {
                if (!this.a()) break;
                this.c((byte)1);
                break;
            }
            case 1: {
                if (this.f < 16) break;
                this.c((byte)2);
                break;
            }
            case 2: {
                if (this.a()) {
                    if (this.b == 0) {
                        this.b(32, 48);
                        this.b = 1;
                    } else {
                        this.b(96, 48);
                        this.b = 0;
                    }
                }
                if (this.e > 0) {
                    --this.e;
                    break;
                }
                if (this.f > 0) {
                    if (this.f == 16 && this.a == false) {
                        this.a(1, true);
                    }
                    --this.f;
                    break;
                }
                if (this.a == false) {
                    this.a(0, true);
                }
                this.e = com.xy.SpriteAnimator.a(32, 80);
                this.f = 16;
                break;
            }
            case 3: {
                if (this.a()) {
                    GameCanvas.d = true;
                }
                for (n4 = 0; n4 < 3; ++n4) {
                    this.a[n4] = null;
                }
                break;
            }
        }
        if (by != 3 && this.g == 0) {
            Boss4Xiaosage m2 = this;
            for (n3 = 0; n3 < 3; ++n3) {
                if (m2.a[n3] != null) continue;
                m2.a[n3] = new Projectile(a[n3 * 2], a[n3 * 2 + 1], 14, a[n3 * 2], GameCanvas.a[14]);
            }
        }
        this.g = (this.g + 1) % 160;
        if ((by == 1 || by == 2) && (n4 = this.a()) == 0) {
            if (Boss4Xiaosage.b()) {
                Boss4Xiaosage.h();
                n3 = Player.b;
                Boss4Xiaosage m3 = this;
                if (m3.a == false) {
                    m3.a = (int[])false;
                    m3.a = (int[])true;
                    m3.a = m3.a - n3;
                    if (m3.a <= 0) {
                        m3.a = (int[])false;
                        m3.c();
                    } else {
                        m3.b();
                    }
                }
            } else {
                this.i();
            }
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.a[n2] == null) continue;
            this.a[n2].a();
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.a[n2] == null || !Boss4Xiaosage.a(this.a[n2])) continue;
            this.a[n2] = null;
        }
    }

    public final void b() {
        this.a.b(2);
        this.a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.a.b(2);
        this.a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics, this.d + GameCanvas.a, this.e + GameCanvas.b);
            this.a.a();
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.a[i2] == null) continue;
            this.a[i2].a(graphics);
            this.a[i2].b(graphics);
        }
    }

    public final void e() {
        System.out.println("release boss  4 ");
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.a[0] = null;
        }
    }
}

