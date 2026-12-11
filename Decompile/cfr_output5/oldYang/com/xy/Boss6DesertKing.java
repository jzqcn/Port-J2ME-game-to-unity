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
public final class Boss6DesertKing
extends Boss {
    private byte b;
    private int e;
    private static final int[] a = new int[]{24, 40, 96, 64, 64, 80};
    private Projectile[] a;
    private Image[] a;

    public Boss6DesertKing(int n2) {
        super(80);
        this.c((byte)0);
        this.b = 0;
        this.e = 0;
        this.a = new Projectile[2];
        for (n2 = 0; n2 < 2; ++n2) {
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
            this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss6");
            this.a = (int[])new TextTyper();
            this.a.a(GameConfig.a + "boss6.dat", nArray, nArray2);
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
                this.b(32, 32);
                this.b = 0;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.b = 0;
                this.b(96, 32);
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
                if (!this.a()) break;
                if (this.b == 0) {
                    this.b(32, 32);
                    this.b = 1;
                    break;
                }
                this.b(96, 32);
                this.b = 0;
                break;
            }
            case 3: {
                if (this.a()) {
                    GameCanvas.d = true;
                }
                for (n3 = 0; n3 < 2; ++n3) {
                    this.a[n3] = null;
                }
                break;
            }
        }
        if (by != 3 && this.e == 0) {
            Boss6DesertKing v2 = this;
            for (n2 = 0; n2 < 2; ++n2) {
                if (v2.a[n2] != null) continue;
                v2.a[n2] = new Projectile(a[n2 * 2], a[n2 * 2 + 1], 16, a[n2 * 2], GameCanvas.a[16]);
            }
        }
        this.e = (this.e + 1) % 80;
        if ((by == 1 || by == 2) && (n3 = this.a()) == 0) {
            if (Boss6DesertKing.b()) {
                Boss6DesertKing.h();
                n2 = Player.b;
                Boss6DesertKing v3 = this;
                if (v3.a == false) {
                    v3.a = (int[])false;
                    v3.a = (int[])true;
                    v3.a = v3.a - n2;
                    if (v3.a <= 0) {
                        v3.a = (int[])false;
                        v3.c();
                    } else {
                        v3.b();
                    }
                }
            } else {
                this.i();
            }
        }
        int[][] nArray = GameCanvas.a();
        for (by = 0; by < 2; by = (byte)(by + 1)) {
            if (this.a[by] == null) continue;
            this.a[by].a();
            if (this.a[by].b != 0) continue;
            this.a[by].a = (short)nArray[by][0];
            this.a[by].b = (short)nArray[by][1];
        }
        for (by = 0; by < 2; by = (byte)(by + 1)) {
            if (this.a[by] == null || !Boss6DesertKing.a(this.a[by])) continue;
            this.a[by] = null;
        }
    }

    public final void b() {
        this.a.b(1);
        this.a.a(true);
    }

    public final void d() {
        this.c((byte)3);
        this.a.b(1);
        this.a.a(true);
    }

    public final void c(Graphics graphics) {
        for (int i2 = 0; i2 < 2; ++i2) {
            if (this.a[i2] == null) continue;
            this.a[i2].a(graphics);
            this.a[i2].b(graphics);
        }
        if (this.a != null) {
            graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
            this.a.a(graphics, this.d + GameCanvas.a, this.e + GameCanvas.b);
            this.a.a();
        }
    }

    public final void e() {
        System.out.println("release boss  6 ");
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.a[0] = null;
        }
    }
}

