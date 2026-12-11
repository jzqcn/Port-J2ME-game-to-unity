/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Projectile;
import com.xy.Boss1Frog;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Boss7ChickenClaw
extends Boss1Frog {
    private int e = 0;
    private static final int[] a = new int[]{-30, 40, GameConfig.a * 54 / 100, 168, 80, GameConfig.a * 19 / 100};
    private Projectile[] a;
    private Image[] a = new Projectile[2];

    public Boss7ChickenClaw(int n2) {
        super(80);
        for (n2 = 0; n2 < 2; ++n2) {
            this.a[n2] = null;
        }
        this.f();
    }

    public final void f() {
        try {
            if (GameConfig.a == 128) {
                this.a = null;
                this.a = new Image[1];
                this.a[0] = null;
                this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss7");
            } else {
                this.a = null;
                this.a = new Image[2];
                this.a[0] = null;
                this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss7");
                this.a[1] = null;
                this.a[1] = com.xy.SpriteAnimator.a(GameConfig.a + "lightning");
            }
            int[] nArray = new int[]{0};
            int[] nArray2 = new int[]{};
            this.a = (int[])new TextTyper();
            this.a.a(GameConfig.a + "boss7.dat", nArray, nArray2);
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                this.a.a(i2, this.a[i2]);
            }
            this.a = (int[])new GameRenderer((TextTyper)this.a);
            this.a(0, true);
            this.a = (int[])com.xy.SpriteAnimator.a(GameConfig.a + "lightningball");
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void b(byte by) {
        int n2;
        super.b(by);
        if (by == 3) {
            for (by = 0; by < 2; by = (byte)(by + 1)) {
                this.a[by] = null;
            }
        } else if (this.e == 0) {
            Boss7ChickenClaw u2 = this;
            for (int i2 = 0; i2 < 2; ++i2) {
                if (u2.a[i2] != null) continue;
                if (GameCanvas.a[11] == null) {
                    GameCanvas.a[11] = GameConfig.a == 128 ? com.xy.SpriteAnimator.a(GameConfig.a + "e0") : com.xy.SpriteAnimator.a(GameConfig.a + "e1");
                }
                u2.a[i2] = new Projectile(a[i2 * 3], a[i2 * 3 + 1], 11, a[i2 * 3 + 2], GameCanvas.a[11]);
            }
        }
        this.e = (this.e + 1) % 160;
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.a[n2] == null) continue;
            this.a[n2].a();
        }
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.a[n2] == null || !Boss7ChickenClaw.a(this.a[n2])) continue;
            this.a[n2] = null;
        }
    }

    public final void c(Graphics graphics) {
        super.c(graphics);
        for (int i2 = 0; i2 < 2; ++i2) {
            if (this.a[i2] == null) continue;
            this.a[i2].a(graphics);
            this.a[i2].b(graphics);
        }
    }

    public final void b(int n2) {
        if (this.a != false) {
            return;
        }
        this.a = (int[])false;
        this.a = (int[])true;
        this.a = this.a - n2;
        if (this.a <= 0) {
            this.a = (int[])false;
            this.c();
            return;
        }
        this.b();
    }

    public final void e() {
        super.e();
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2] = null;
        }
    }
}

