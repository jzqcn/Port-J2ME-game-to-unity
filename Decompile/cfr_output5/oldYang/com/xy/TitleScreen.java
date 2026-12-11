/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameConfig;
import com.xy.InputManager;
import com.xy.SoundManager;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class TitleScreen {
    private int a;
    private int b;
    private byte a;
    private Image a;
    private Image b;
    public static SpriteData a;
    public static SpriteAnimator a;
    private GameCanvas a = 0;

    public TitleScreen(GameCanvas x2) {
        this.a = x2;
        this.a = (byte)10;
        this.b = 35;
    }

    public final void a() {
        switch (this.a) {
            case 0: {
                ++this.a;
                if (this.a == null) {
                    this.a = com.xy.SpriteAnimator.a(GameConfig.a + "z1");
                }
                if (this.a != this.b) break;
                this.a = 0;
                this.a = 1;
                return;
            }
            case 1: {
                ++this.a;
                this.a = null;
                if (this.b == null) {
                    this.b = com.xy.SpriteAnimator.a(GameConfig.a + "z0");
                }
                if (this.a != this.b) break;
                this.a = 0;
                this.a = (byte)2;
                return;
            }
            case 2: {
                this.b = null;
                if (InputManager.a[4] == 1 || InputManager.a[6] == 1) {
                    if (SoundManager.a == 0) {
                        SoundManager.a = 2;
                    }
                    GameCanvas.a((byte)2, true);
                }
                if (InputManager.a[5] != 1) break;
                SoundManager.a = 0;
                GameCanvas.a((byte)2, true);
                return;
            }
            case 10: {
                ++this.a;
                if (this.a == 1) {
                    TitleScreen.b();
                }
                if (this.a != this.b) break;
                this.a = 0;
                a.c(1);
                this.a = (byte)11;
                return;
            }
            case 11: {
                if (InputManager.a[4] == 1 || InputManager.a[6] == 1) {
                    a.b(1);
                    if (SoundManager.a == 0) {
                        SoundManager.a = 2;
                    }
                    this.a = (byte)12;
                    this.a.a.a(GameConfig.a[15], 1);
                }
                if (InputManager.a[5] != 1) break;
                a.b(1);
                SoundManager.a = 0;
                this.a = (byte)12;
                return;
            }
            case 12: {
                if (!a.a()) break;
                GameCanvas.a((byte)2, true);
            }
        }
    }

    private static void b() {
        Object[] objectArray = new int[]{};
        a = new TextTyper();
        a.a(GameConfig.a + "g/gj.dat", null, (int[])objectArray);
        objectArray = GameConfig.a == 128 ? (Object[])new Image[7] : (Object[])new Image[12];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            objectArray[i2] = (int)com.xy.SpriteAnimator.a(GameConfig.a + "g/" + i2);
            a.a(i2, (Image)objectArray[i2]);
        }
        a = new GameRenderer(a);
        a.b(0);
        a.a(false);
    }

    public final void a(Graphics graphics) {
        switch (this.a) {
            case 0: {
                com.xy.SpriteAnimator.b(graphics, 0xFFFFFF);
                if (this.a == null) break;
                com.xy.SpriteAnimator.b(graphics, 0xFFFFFF);
                graphics.drawImage(this.a, GameConfig.a >> 1, GameConfig.b >> 1, 3);
                return;
            }
            case 1: {
                com.xy.SpriteAnimator.b(graphics, 0xFFFFFF);
                if (this.b == null) break;
                graphics.drawImage(this.b, GameConfig.a >> 1, GameConfig.b >> 1, 3);
                return;
            }
            case 2: {
                com.xy.SpriteAnimator.b(graphics, 0xFFFFFF);
                graphics.setColor(0);
                graphics.drawString("是", 1, GameConfig.b - 1, 36);
                graphics.drawString("否", GameConfig.a - 1, GameConfig.b - 1, 40);
                graphics.drawString("开启声音？", GameConfig.a >> 1, (GameConfig.b >> 1) + 20, 17);
                int n2 = GameConfig.b;
                int n3 = GameConfig.a;
                n3 = (n3 >> 1) - 32;
                n2 = (n2 >> 1) - 48;
                graphics.setColor(0x505050);
                graphics.fillRoundRect(n3 - 1, n2 - 1, 66, 66, 16, 16);
                graphics.setColor(0xFFFFFF);
                graphics.fillRoundRect(n3, n2, 64, 64, 16, 16);
                graphics.setColor(22708);
                graphics.fillRoundRect(n3 + 2, n2 + 2, 60, 60, 16, 16);
                graphics.setColor(0x505050);
                graphics.fillArc(n3 + 12, (n2 += 2) + 36, 16, 16, 0, 360);
                graphics.fillArc(n3 + 36, n2 + 32, 16, 16, 0, 360);
                graphics.drawLine(n3 + 12 + 8, n2 + 36 + 8, n3 + 12 + 16, n2 + 36 + 8);
                graphics.drawLine(n3 + 36 + 8, n2 + 32 + 8, n3 + 36 + 16, n2 + 32 + 8);
                graphics.fillRect(n3 + 24, n2 + 12, 4, 34);
                graphics.fillRect(n3 + 24, n2 + 12, 24, 4);
                graphics.fillRect(n3 + 48, n2 + 12, 4, 26);
                graphics.setColor(0xFFFFFF);
                graphics.fillArc((n3 -= 2) + 12, (n2 -= 2) + 36, 16, 16, 0, 360);
                graphics.fillArc(n3 + 36, n2 + 32, 16, 16, 0, 360);
                graphics.fillRect(n3 + 24, n2 + 12, 4, 34);
                graphics.fillRect(n3 + 24, n2 + 12, 24, 4);
                graphics.fillRect(n3 + 48, n2 + 12, 4, 26);
                return;
            }
            case 10: {
                com.xy.SpriteAnimator.b(graphics, 0);
                if (a == null) break;
                a.a(graphics, 0, 0);
                return;
            }
            case 11: {
                com.xy.SpriteAnimator.b(graphics, 0);
                a.a(graphics, 0, 0);
                return;
            }
            case 12: {
                com.xy.SpriteAnimator.b(graphics, 0);
                a.a(graphics, 0, 0);
                a.a();
            }
        }
    }
}

