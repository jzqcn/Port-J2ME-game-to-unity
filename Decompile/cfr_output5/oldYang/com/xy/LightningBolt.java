/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.GameConfig;
import com.xy.GameEntity;
import com.xy.Player;
import com.xy.Boss1Frog;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LightningBolt
extends GameEntity {
    private Boss1Frog a;
    private int a;

    public LightningBolt(int n2, int n3, int n4, Boss1Frog r2) {
        this.a(n2, n3);
        this.a(4096);
        int n5 = n4;
        n4 = n3;
        n3 = n2;
        LightningBolt j2 = this;
        int n6 = 0;
        int n7 = 0;
        switch (n5) {
            case 0: {
                n6 = 148;
                n7 = n4 + (148 - n3);
                break;
            }
            case 1: {
                n6 = 148;
                n7 = n4 - (148 - n3);
                break;
            }
            case 2: {
                n6 = -20;
                n7 = n4 - (n3 - -20);
                break;
            }
            case 3: {
                n6 = -20;
                n7 = n4 + (n3 - -20);
            }
        }
        j2.b(n6, n7);
        this.a = r2;
        this.a = 0;
        this.c((byte)0);
    }

    public final void a(byte by) {
        switch (by) {
            case 0: {
                this.a = 0;
            }
        }
    }

    public final void b(byte by) {
        switch (by) {
            case 0: {
                if (!this.a()) break;
                this.a.a(this);
            }
        }
    }

    public final void a(Graphics graphics) {
        graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
        int n2 = this.a.a.getWidth();
        int n3 = this.a.a.getHeight() / 3;
        com.xy.SpriteAnimator.a(graphics, this.a.a, this.d - n2 / 2, this.e - n3 / 2, 0, this.a * n3, n2, n3);
        this.a = (this.a + 1) % 3;
    }

    public final int a() {
        if (Player.f > this.d - 20 && Player.f < this.d + 20 && Player.g > this.e - 20 && Player.g < this.e + 20) {
            return 0;
        }
        return -1;
    }
}

