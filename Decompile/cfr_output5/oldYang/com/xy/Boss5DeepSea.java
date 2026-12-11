/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Collectible;
import com.xy.Boss;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Boss5DeepSea
extends Boss {
    private Collectible[] a;
    private byte b;
    public Image a;
    private Image[] a;

    public Boss5DeepSea(int n2) {
        super(80);
        this.c((byte)0);
        this.b = 0;
        this.a = new Collectible[8];
        for (n2 = 0; n2 < 8; ++n2) {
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
            this.a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss5");
            this.a = new TextTyper();
            this.a.a(GameConfig.a + "boss5.dat", nArray, nArray2);
            for (int i2 = 0; i2 <= 0; ++i2) {
                this.a.a(0, this.a[0]);
            }
            this.a = new GameRenderer((TextTyper)this.a);
            this.a(0, true);
            this.a = com.xy.SpriteAnimator.a(GameConfig.a + "heart");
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
                this.b = 0;
                this.a(64, -10);
                this.a(1024);
                this.b(64, 32);
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                this.b = 0;
                this.b(96, 64);
                return;
            }
            case 4: {
                this.b(this.c >> 10, -10);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(byte by) {
        switch (by) {
            case 0: {
                if (!this.a()) break;
                this.c((byte)1);
                break;
            }
            case 1: {
                if (this.f < 16) break;
                this.c((byte)3);
                this.k();
                this.a(1, true);
                break;
            }
            case 2: {
                if (this.f < 48) break;
                this.c((byte)3);
                this.k();
                this.a(1, true);
                break;
            }
            case 3: {
                if (!this.a()) break;
                if (this.b == 0) {
                    this.b(64, 96);
                } else if (this.b == 1) {
                    this.b(32, 64);
                } else if (this.b == 2) {
                    this.b(64, 32);
                    this.k();
                } else {
                    this.c((byte)2);
                    this.a(0, true);
                }
                this.b = (byte)(this.b + 1);
                break;
            }
            case 4: {
                if (this.a()) {
                    GameCanvas.d = true;
                }
                for (by = 0; by < 8; by = (byte)(by + 1)) {
                    this.a[by] = null;
                }
                break;
            }
        }
        for (by = 0; by < 8; by = (byte)(by + 1)) {
            if (this.a[by] == null) continue;
            this.a[by].g();
        }
        int n2 = this.a();
        by = (byte)n2;
        if (n2 == 0) {
            if (!Boss5DeepSea.b()) {
                this.i();
                return;
            }
            Boss5DeepSea.h();
            short s2 = Player.b;
            Boss5DeepSea w2 = this;
            if (w2.a != false) return;
            w2.a = (Collectible[])false;
            w2.a = (Collectible[])true;
            w2.a -= s2;
            if (w2.a <= 0) {
                w2.a = (Collectible[])false;
                w2.c();
                return;
            }
            w2.b();
            return;
        }
        int n3 = 0;
        while (n3 < 8) {
            if (this.a[n3] != null) {
                int n4 = this.a[n3].a();
                by = (byte)n4;
                if (n4 == 0) {
                    Boss5DeepSea.j();
                    return;
                }
            }
            ++n3;
        }
    }

    public final void b() {
        this.a.b(2);
        this.a.a(true);
    }

    public final void d() {
        this.c((byte)4);
        this.a.b(2);
        this.a.a(true);
    }

    public final void c(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics, this.d + GameCanvas.a, this.e + GameCanvas.b);
            this.a.a();
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            if (this.a[i2] == null) continue;
            this.a[i2].a(graphics);
        }
    }

    private void k() {
        for (int i2 = 0; i2 < 3; ++i2) {
            int n2;
            for (n2 = 0; n2 < 8 && this.a[n2] != null; ++n2) {
            }
            if (n2 >= 8) {
                return;
            }
            this.a[n2] = new Collectible(this.c >> 10, this.d >> 10, this);
        }
    }

    public final void a(Collectible d2) {
        for (int i2 = 0; i2 < 8; ++i2) {
            if (this.a[i2] != d2) continue;
            this.a[i2] = null;
            return;
        }
    }

    public final void e() {
        System.out.println("release boss  5 ");
        super.e();
        for (int i2 = 0; i2 <= 0; ++i2) {
            this.a[0] = null;
        }
    }
}

