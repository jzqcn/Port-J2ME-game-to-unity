/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.Projectile;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Boss0Wolf {
    private int a;
    private int b;
    private int c;
    private short a;
    private short b;
    private short c;
    private short d;
    private short e;
    private short f;
    private byte a;
    private int d;
    private static byte b;
    private byte c;
    public SpriteData a;
    public SpriteAnimator a;
    private int[] a;
    private int[] b = 80;
    private Projectile[] a;
    private int e = 80;
    Image[] a = 80;

    public Boss0Wolf(int n2) {
        this.b = new int[0];
        this.a = new Projectile[4];
        b = 0;
        this.a = (short)64;
        this.b = (short)-10;
        this.a = (byte)com.xy.SpriteAnimator.a(0, 1);
        Object object = this;
        try {
            ((Boss0Wolf)object).a = null;
            ((Boss0Wolf)object).a = new Image[1];
            ((Boss0Wolf)object).a[0] = null;
            ((Boss0Wolf)object).a[0] = com.xy.SpriteAnimator.a(GameConfig.a + "boss0");
            ((Boss0Wolf)object).a = new TextTyper();
            ((Boss0Wolf)object).a.a(GameConfig.a + "boss0.dat", ((Boss0Wolf)object).a, ((Boss0Wolf)object).b);
            ((Boss0Wolf)object).a.a(0, ((Boss0Wolf)object).a[0]);
            ((Boss0Wolf)object).a = new GameRenderer(((Boss0Wolf)object).a);
            ((Boss0Wolf)object).a.b(0);
            ((Boss0Wolf)object).a.a(true);
            ((Boss0Wolf)object).a = 0;
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a() {
        int n2;
        Boss0Wolf s2;
        b = (byte)this.c++;
        switch (b) {
            case 0: {
                this.b = (short)(this.b + 2);
                if (this.b <= 32) break;
                this.c = 1;
                break;
            }
            case 1: {
                s2 = this;
                n2 = 0;
                short[] sArray = s2.a.a(0, s2.a.d(), 0, 0, 0, 0, 0, 0, 0);
                if (sArray != null && Player.f > s2.e + sArray[0] && Player.f < s2.e + sArray[0] + sArray[2] && Player.g > s2.f + sArray[1] && Player.g - Player.b < s2.f + sArray[1] + sArray[3]) {
                    n2 = 1;
                }
                if (n2 != 0) {
                    if (Player.h == 5 || Player.h == 6) {
                        Player.c();
                        this.a -= Player.b;
                        this.c = 0;
                        this.a.b(1);
                        this.a.a(true);
                        this.c = (byte)2;
                    } else if (Player.h == 10) {
                        Player.h = 0;
                        Player.g = (short)11;
                        Player.h = (short)11;
                    }
                }
                this.b();
                break;
            }
            case 2: {
                if (this.c > 20) {
                    this.a.b(0);
                    this.a.a(true);
                    this.c = 1;
                }
                if (this.a > 0) {
                    this.b();
                    break;
                }
                this.d = 0;
                Player.m += 10000;
                this.c = (byte)3;
                GameCanvas.b = true;
                break;
            }
            case 3: {
                ++this.d;
                Player.a = true;
                for (int i2 = 0; i2 < this.a.length; ++i2) {
                    this.a[i2] = null;
                }
                if (this.d <= 20) break;
                this.b = (short)(this.b - 1);
                if (this.b >= -10) break;
                GameCanvas.d = true;
            }
        }
        s2 = this;
        ++s2.e;
        if (s2.e > 80) {
            for (n2 = 0; n2 < s2.a.length; ++n2) {
                if (s2.a[n2] != null) continue;
                int n3 = com.xy.SpriteAnimator.a(50, 80);
                int[] nArray = new int[]{-30, -50, 128, 148};
                int[] nArray2 = new int[]{108, 118, 10, 20};
                int n4 = com.xy.SpriteAnimator.a(0, 3);
                s2.a[n2] = new Projectile(nArray[n4], n3, 10, nArray2[n4], GameCanvas.a[10]);
            }
            s2.e = 0;
        }
        for (n2 = 0; n2 < s2.a.length; ++n2) {
            if (s2.a[n2] == null) continue;
            s2.a[n2].a();
        }
        for (n2 = 0; n2 < s2.a.length; ++n2) {
            int n5;
            int n6;
            if (s2.a[n2] == null || (n6 = GameCanvas.a(n5 = GameCanvas.c(s2.a[n2].b))) <= GameConfig.b) continue;
            s2.a[n2] = null;
        }
        this.c = (short)GameCanvas.b(this.a);
        this.d = (short)GameCanvas.c(this.b);
        this.e = this.c;
        this.f = (short)GameCanvas.a(this.d);
    }

    private void b() {
        if (this.a == 0) {
            this.a = (short)(this.a - 2);
            if (this.a < 25) {
                this.a = 1;
                return;
            }
        } else {
            this.a = (short)(this.a + 2);
            if (this.a > 102) {
                this.a = 0;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(Graphics graphics) {
        int n2;
        this.c = (short)GameCanvas.b(this.a);
        this.d = (short)GameCanvas.c(this.b);
        this.e = this.c;
        this.f = (short)GameCanvas.a(this.d);
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        this.a.a(graphics, this.c + GameCanvas.a, this.d + GameCanvas.b);
        this.a.a();
        Graphics graphics2 = graphics;
        Boss0Wolf s2 = this;
        for (n2 = 0; n2 < s2.a.length; ++n2) {
            if (s2.a[n2] == null) continue;
            s2.a[n2].a(graphics2);
            s2.a[n2].b(graphics2);
        }
        if (b == 2 && this.c % 2 != 0) {
            graphics2 = graphics;
            s2 = this;
            if (GameCanvas.m != null && GameCanvas.n != null) {
                n2 = GameCanvas.m.getWidth();
                com.xy.SpriteAnimator.a(graphics2, GameCanvas.n, (GameConfig.a - n2) / 2 - GameCanvas.n.getWidth() + 4, GameConfig.b - 20);
                com.xy.SpriteAnimator.a(graphics2, GameCanvas.m, (GameConfig.a - n2) / 2, GameConfig.b - 20, 0, 25, n2, 14);
                com.xy.SpriteAnimator.a(graphics2, GameCanvas.m, (GameConfig.a - n2) / 2, GameConfig.b - 15, 0, 20, n2 * s2.a / s2.b, 5);
                return;
            }
            graphics2.setClip(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
            graphics2.setColor(0xFFFF9C);
            graphics2.fillRect(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
            graphics2.setColor(65535);
            graphics2.fillRect((GameConfig.a >> 2) + 2, GameConfig.b - 9, ((GameConfig.a >> 1) - 4) * s2.a / s2.b, 4);
            return;
        }
        this.b(graphics);
    }

    private void b(Graphics graphics) {
        if (GameCanvas.m != null && GameCanvas.n != null) {
            int n2 = GameCanvas.m.getWidth();
            com.xy.SpriteAnimator.a(graphics, GameCanvas.n, (GameConfig.a - n2) / 2 - GameCanvas.n.getWidth() + 4, GameConfig.b - 20);
            com.xy.SpriteAnimator.a(graphics, GameCanvas.m, (GameConfig.a - n2) / 2, GameConfig.b - 20, 0, 0, n2, 14);
            com.xy.SpriteAnimator.a(graphics, GameCanvas.m, (GameConfig.a - n2) / 2, GameConfig.b - 15, 0, 20, n2 * this.a / this.b, 5);
            return;
        }
        graphics.setClip(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
        graphics.setColor(100);
        graphics.fillRect(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
        graphics.setColor(0xFF0000);
        graphics.fillRect((GameConfig.a >> 2) + 2, GameConfig.b - 9, ((GameConfig.a >> 1) - 4) * this.a / this.b, 4);
    }
}

