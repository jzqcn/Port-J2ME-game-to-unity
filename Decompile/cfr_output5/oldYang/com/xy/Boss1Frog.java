/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Boss;
import com.xy.LightningBolt;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Boss1Frog
extends Boss {
    private byte b;
    private static final short[] a = new short[]{32, 32, 32, 96, 96, 96, 96, 32};
    public Image a;
    private int e;
    private int f;
    private LightningBolt[] a;
    private Image[] a;

    public Boss1Frog(int n2) {
        super(n2);
        this.c((byte)0);
        this.a = new LightningBolt[16];
        for (n2 = 0; n2 < 16; ++n2) {
            this.a[n2] = null;
        }
        this.b = 0;
        this.f();
    }

    public void f() {
        this.a = null;
        this.a = GameConfig.a == 128 ? new Image[1] : new Image[3];
        try {
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.a[0] = null;
            this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss1");
            if (GameConfig.a != 128) {
                this.a[1] = null;
                this.a[1] = com.xy.SpriteAnimator.a(GameConfig.a + "lightning");
                this.a[2] = null;
                this.a[2] = com.xy.SpriteAnimator.a(GameConfig.a + "light2");
            }
            this.a = (short[])new TextTyper();
            this.a.a(GameConfig.a + "boss1.dat", nArray, nArray2);
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                this.a.a(i2, this.a[i2]);
            }
            this.a = (short[])new GameRenderer((TextTyper)this.a);
            this.a(0, true);
            this.a = com.xy.SpriteAnimator.a(GameConfig.a + "lightningball");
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
                this.a(150, 32);
                this.a(4096);
                this.b(a[2 * this.b], a[2 * this.b + 1]);
                return;
            }
            case 1: {
                this.e = 0;
                this.f = com.xy.SpriteAnimator.a(3, 6);
                if (this.a != false) {
                    this.b = 1;
                    this.b = 1;
                    return;
                }
                this.a(1, true);
                return;
            }
            case 2: {
                this.a(0, true);
                this.b = (byte)((this.b + 1) % 4);
                this.b(a[2 * this.b], a[2 * this.b + 1]);
                return;
            }
            case 3: {
                this.b(this.c >> 10, -10);
            }
        }
    }

    public void b(byte by) {
        int n2;
        switch (by) {
            case 0: {
                if (!this.a()) break;
                this.a(1024);
                this.c((byte)1);
                break;
            }
            case 1: {
                if (this.f >= 32) {
                    if (this.a != false) break;
                    this.c((byte)2);
                    break;
                }
                Boss1Frog r2 = this;
                if (r2.a != false || r2.f <= 0) break;
                if (r2.e == 0) {
                    int n3;
                    Boss1Frog r3 = r2;
                    for (n3 = 0; n3 < 16 && r3.a[n3] != null; ++n3) {
                    }
                    if (n3 < 16) {
                        r3.a[n3] = new LightningBolt(r3.c >> 10, (r3.d >> 10) - 10, r3.b, r3);
                    }
                    --r2.f;
                }
                r2.e = (r2.e + 1) % 6;
                break;
            }
            case 2: {
                if (!this.a()) break;
                this.c((byte)1);
                break;
            }
            case 3: {
                if (!this.a()) break;
                GameCanvas.d = true;
            }
        }
        for (n2 = 0; n2 < 16; ++n2) {
            if (this.a[n2] == null) continue;
            this.a[n2].g();
        }
        if (by == 1 || by == 2) {
            n2 = this.a();
            if (n2 == 0) {
                if (Boss1Frog.b()) {
                    Boss1Frog.h();
                    this.b(Player.b);
                    return;
                }
                this.i();
                return;
            }
            for (by = 0; by < 16; by = (byte)(by + 1)) {
                if (this.a[by] == null || (n2 = this.a[by].a()) != 0) continue;
                Boss1Frog.j();
                return;
            }
        }
    }

    public void c(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics, this.d + GameCanvas.a, this.e + GameCanvas.b);
            this.a.a();
        }
        for (int i2 = 0; i2 < 16; ++i2) {
            if (this.a[i2] == null) continue;
            this.a[i2].a(graphics);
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

    public final void a(LightningBolt j2) {
        for (int i2 = 0; i2 < 16; ++i2) {
            if (this.a[i2] != j2) continue;
            this.a[i2] = null;
            return;
        }
    }

    public void b(int n2) {
        if (this.a != false) {
            return;
        }
        this.a = (short[])false;
        this.a = (short[])true;
        this.a = this.a - n2;
        if (this.a <= 0) {
            this.a = (short[])false;
            this.c();
            return;
        }
        this.b();
    }

    public void e() {
        System.out.println("release boss  2 ");
        super.e();
        if (this.a != null) {
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                this.a[i2] = null;
            }
        }
    }
}

