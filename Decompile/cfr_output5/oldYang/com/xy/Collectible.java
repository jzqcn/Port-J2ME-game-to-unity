/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.GameConfig;
import com.xy.GameEntity;
import com.xy.Player;
import com.xy.Boss5DeepSea;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Collectible
extends GameEntity {
    private int a;
    private int b;
    private Boss5DeepSea a;

    public Collectible(int n2, int n3, Boss5DeepSea w2) {
        this.a(n2, n3);
        this.a(1228);
        this.c((byte)0);
        this.a = w2;
        this.b = 0;
    }

    public final void a(byte by) {
        switch (by) {
            case 0: {
                this.a = com.xy.SpriteAnimator.a(64, 96);
                this.a();
                this.b = 0;
            }
        }
    }

    public final void b(byte by) {
        switch (by) {
            case 0: {
                if (this.a <= 0) {
                    this.a.a(this);
                    return;
                }
                if (this.a()) {
                    this.a();
                }
                --this.a;
            }
        }
    }

    public final void a(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        int n2 = this.b / 3;
        int n3 = this.a.a.getWidth();
        int n4 = this.a.a.getHeight() / 2;
        com.xy.SpriteAnimator.a(graphics, this.a.a, this.d - n3 / 2, this.e - n4 / 2, 0, n2 * n4, n3, n4);
        this.b = (this.b + 1) % 6;
    }

    private void a() {
        int n2 = com.xy.SpriteAnimator.a(0, 127);
        int n3 = com.xy.SpriteAnimator.a(0, 127);
        this.b(n2, n3);
    }

    public final int a() {
        if (Player.f > this.d - 15 && Player.f < this.d + 15 && Player.g > this.e - 15 && Player.g < this.e + 15) {
            return 0;
        }
        return -1;
    }
}

