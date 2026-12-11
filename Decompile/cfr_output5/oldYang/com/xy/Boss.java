/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.GameEntity;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Boss
extends GameEntity {
    public int a;
    private int e;
    public SpriteData a;
    public SpriteAnimator a;
    public boolean a;
    public short a;
    public int b;
    public boolean b;

    public Boss(int n2) {
        this.a = n2;
        this.e = n2;
        this.a = 0;
        this.a = false;
    }

    public final void a() {
        Boss i2 = this;
        if (i2.a) {
            i2.a = (short)(i2.a + 1);
            if (i2.a >= 32) {
                i2.a = false;
                i2.a = 0;
                i2.a(i2.b, i2.b);
            }
        }
        this.g();
    }

    public final void b(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        this.c(graphics);
        if (GameCanvas.a == 18) {
            this.d(graphics);
        }
    }

    public void c(Graphics graphics) {
    }

    public final void a(int n2, boolean bl) {
        this.b = n2;
        this.b = bl;
        if (this.a != null) {
            this.a.b(this.b);
            this.a.a(this.b);
        }
    }

    public void b() {
    }

    public final void c() {
        this.a = false;
        this.a = 0;
        Player.a = true;
        Player.m += 10000;
        GameCanvas.b = true;
        this.d();
    }

    public void d() {
    }

    public final int a() {
        if (Player.h != 5 && Player.h != 6 && Player.h != 10 && Player.h != 8) {
            return -1;
        }
        for (int i2 = 0; i2 < 5; ++i2) {
            short[][] sArray = this.a.a(0, this.a.d(), i2, 0, 0, 0, 0, 0);
            if (sArray == null || sArray.length == 0) continue;
            for (int i3 = 0; i3 < sArray.length; ++i3) {
                if (Player.f <= this.d + sArray[i3][0] || Player.f >= this.d + sArray[i3][0] + sArray[i3][2] || Player.g <= this.e + sArray[i3][1] || Player.g - Player.b >= this.e + sArray[i3][1] + sArray[i3][3]) continue;
                return i2;
            }
        }
        return -1;
    }

    public final void d(Graphics graphics) {
        graphics.setClip(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
        if (this.a && this.a % 2 == 1) {
            if (GameCanvas.m != null && GameCanvas.n != null) {
                int n2 = GameCanvas.m.getWidth();
                com.xy.SpriteAnimator.a(graphics, GameCanvas.n, (GameConfig.a - n2) / 2 - GameCanvas.n.getWidth() + 4, GameConfig.b - 20);
                com.xy.SpriteAnimator.a(graphics, GameCanvas.m, (GameConfig.a - n2) / 2, GameConfig.b - 20, 0, 25, n2, 14);
                com.xy.SpriteAnimator.a(graphics, GameCanvas.m, (GameConfig.a - n2) / 2, GameConfig.b - 15, 0, 20, n2 * this.a / this.e, 5);
                return;
            }
            graphics.setClip(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
            graphics.setColor(0xFFFF9C);
            graphics.fillRect(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
            graphics.setColor(65535);
            graphics.fillRect((GameConfig.a >> 2) + 2, GameConfig.b - 9, ((GameConfig.a >> 1) - 4) * this.a / this.e, 4);
            return;
        }
        if (GameCanvas.m != null && GameCanvas.n != null) {
            int n3 = GameCanvas.m.getWidth();
            com.xy.SpriteAnimator.a(graphics, GameCanvas.n, (GameConfig.a - n3) / 2 - GameCanvas.n.getWidth() + 4, GameConfig.b - 20);
            com.xy.SpriteAnimator.a(graphics, GameCanvas.m, (GameConfig.a - n3) / 2, GameConfig.b - 20, 0, 0, n3, 14);
            com.xy.SpriteAnimator.a(graphics, GameCanvas.m, (GameConfig.a - n3) / 2, GameConfig.b - 15, 0, 20, n3 * this.a / this.e, 5);
            return;
        }
        graphics.setClip(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
        graphics.setColor(100);
        graphics.fillRect(GameConfig.a >> 2, GameConfig.b - 11, GameConfig.a >> 1, 8);
        graphics.setColor(0xFF0000);
        graphics.fillRect((GameConfig.a >> 2) + 2, GameConfig.b - 9, ((GameConfig.a >> 1) - 4) * this.a / this.e, 4);
    }

    public void e() {
        this.a.a();
        this.a = null;
        this.a = null;
    }
}

