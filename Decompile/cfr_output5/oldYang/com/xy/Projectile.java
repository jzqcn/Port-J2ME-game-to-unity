/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.GameRenderer;
import com.xy.GameConfig;
import com.xy.Player;
import com.xy.GameCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
敌人/弹幕：有位置、方向、动画帧、碰撞检测，是关卡中的飞行物体
 */
public final class Projectile {
    private byte c;
    private static byte d = (byte)3;
    public short a;
    public short b;
    private short f;
    private short g;
    public byte a;
    private short h;
    public short c = 0;
    private byte e;
    public short d;
    public short e;
    private int a;
    public boolean a;
    private Image a;
    private boolean b;
    private static boolean c;
    public byte b;
    private int b = 0;
    private byte f;
    private static int c;
    private static int d;

    public Projectile(int n2, int n3, int n4, int n5, Image image) {
        this.h = this.a = (short)n2;
        this.b = (short)n3;
        this.a = (byte)n4;
        this.d = GameConfig.b[this.a][0];
        this.e = GameConfig.b[this.a][1];
        this.c = (short)n5;
        this.a = image;
        this.e = this.c > this.h ? (byte)1 : 0;
        if (this.a == 7) {
            this.a = com.xy.SpriteAnimator.a(0, 3);
        }
        if (this.a == 16) {
            if (GameConfig.a == 320) {
                this.b = (short)(this.b - 6);
            }
            if (GameConfig.a == 360) {
                this.b = (short)(this.b + 5);
            }
        }
    }

    public final boolean a(int n2, int n3) {
        int n4 = GameCanvas.c(this.b);
        return (n4 = GameCanvas.a(n4)) >= -this.e - 5 + n2 && n4 <= GameConfig.b + n3;
    }

    public final void a() {
        Object object;
        if (!this.a(-60, 0)) {
            return;
        }
        int n2 = (this.d << 7) / GameConfig.a;
        int n3 = (this.e << 7) / GameConfig.b;
        c = (Player.a << 7) / GameConfig.a;
        d = (Player.b << 7) / GameConfig.b;
        if (!Player.a) {
            object = this;
            if (((Projectile)object).c > 0) {
                if (((Projectile)object).e == 1) {
                    ((Projectile)object).a = (short)(((Projectile)object).a + 1);
                    if (((Projectile)object).c > ((Projectile)object).h) {
                        if (((Projectile)object).a > ((Projectile)object).c) {
                            ((Projectile)object).e = 0;
                        }
                    } else if (((Projectile)object).a > ((Projectile)object).h) {
                        ((Projectile)object).e = 0;
                    }
                } else if (((Projectile)object).e == 0) {
                    ((Projectile)object).a = (short)(((Projectile)object).a - 1);
                    if (((Projectile)object).h < ((Projectile)object).c) {
                        if (((Projectile)object).a < ((Projectile)object).h) {
                            ((Projectile)object).e = 1;
                        }
                    } else if (((Projectile)object).a < ((Projectile)object).c) {
                        ((Projectile)object).e = 1;
                    }
                }
            }
        }
        block0 : switch (this.a) {
            case 0: {
                if (Player.h != 2 && Player.h != 1) {
                    this.c = 0;
                    c = false;
                }
                if (Player.h != 10 && Player.h != 11 || Player.c <= this.a - (c >> 2) || Player.c >= this.a + n2 + (c >> 2) || Player.d <= this.b || Player.d >= this.b + 8) break;
                if (this.c == -2) {
                    Player.f = (short)-2;
                    c = true;
                } else if (this.c == -3) {
                    Player.f = (short)-3;
                    c = true;
                } else if (this.c == -10) {
                    if (this.b) {
                        this.b = false;
                        if (GameCanvas.d == 0 && GameConfig.g[1] == 0) {
                            GameConfig.g[1] = 1;
                            GameCanvas.b();
                            GameCanvas.a((byte)41, true);
                        }
                    }
                } else if (this.c == -11) {
                    if (this.b) {
                        this.b = false;
                        if (GameCanvas.d == 0 && GameConfig.g[2] == 0) {
                            GameConfig.g[2] = 1;
                            GameCanvas.b();
                            GameCanvas.a((byte)42, true);
                        }
                    }
                } else if (this.c == -12 && this.b) {
                    this.b = false;
                    if (GameCanvas.d == 0 && GameConfig.g[3] == 0) {
                        GameConfig.g[3] = 1;
                        GameCanvas.b();
                        GameCanvas.a((byte)44, true);
                    }
                }
                if (Player.a) {
                    Player.h = 0;
                    Player.d = this.b + 1;
                    Player.g = 0;
                    Player.h = 0;
                    return;
                }
                this.c = d;
                Player.h = 0;
                Player.d = this.b + this.c + 2;
                Player.g = (short)2;
                Player.h = (short)2;
                return;
            }
            case 1: {
                --this.a;
                if (Player.h != 2 && Player.h != 1) {
                    this.c = 0;
                }
                if (this.a > 0 || Player.h != 10 && Player.h != 11 || Player.c <= this.a - (c >> 2) || Player.c >= this.a + n2 + (c >> 2) || Player.d <= this.b || Player.d >= this.b + 8) break;
                this.a = 49;
                this.c = d;
                Player.h = 0;
                Player.d = this.b + this.c + 2;
                Player.g = (short)2;
                Player.h = (short)2;
                return;
            }
            case 2: {
                if (Player.h != 2 && Player.h != 1) {
                    this.c = 0;
                }
                if ((Player.h == 10 || Player.h == 11) && Player.c > this.a - (c >> 2) && Player.c < this.a + n2 + (c >> 2) && Player.d > this.b && Player.d < this.b + 8) {
                    this.c = d;
                    Player.h = 0;
                    Player.d = this.b + this.c + 2;
                    Player.g = (short)2;
                    Player.h = (short)2;
                }
                if (Player.w >= 0 || Player.x >= 0 || Player.h != 8 && Player.h != 9 && Player.h != 5 && Player.h != 6 || Player.c <= this.a || Player.c >= this.a + n2 || Player.d - d >= this.b + n3 || Player.d - d <= this.b - 10) break;
                Player.d = this.b - 2;
                Player.h = 0;
                Player.g = (short)11;
                return;
            }
            case 3: {
                --this.a;
                if (Player.h != 10 && Player.h != 11 || Player.c <= this.a - (c >> 2) || Player.c >= this.a + n2 + (c >> 2) || Player.d <= this.b || Player.d >= this.b + 8) break;
                this.a = 3;
                Player.d = this.b + d + 2;
                Player.h = 0;
                Player.g = (short)3;
                Player.h = (short)4;
                return;
            }
            case 4: {
                --this.a;
                if (Player.h != 8 && Player.h != 9 && Player.h != 5 && Player.h != 6 || Player.c <= this.a - (c >> 2) || Player.c >= this.a + n2 + (c >> 2) || Player.d - d >= this.b + n3 || Player.d - d <= this.b - 10) break;
                if (this.b) {
                    if (Player.c > this.a + n2 / 2 - 3 && Player.c < this.a + n2 / 2 + 3) {
                        this.a(1000);
                        this.a = 3;
                    } else if (Player.c > this.a + n2 / 2 - 6 && Player.c < this.a + n2 / 2 + 6) {
                        this.a(800);
                        this.a = 3;
                    } else if (Player.c > this.a + n2 / 2 - 9 && Player.c < this.a + n2 / 2 + 9) {
                        this.a(600);
                        this.a = 3;
                    } else if (Player.c > this.a && Player.c < this.a + n2) {
                        this.a(400);
                        this.a = 3;
                    }
                }
                Player.d = this.b - 2;
                Player.h = 0;
                Player.g = (short)9;
                return;
            }
            case 5: {
                if (Player.h == 12) {
                    return;
                }
                --this.a;
                if (!this.b || Player.d <= this.b - 6 || Player.d >= this.b + n3 + 6) break;
                if (Player.c > this.a + n2 / 2 - 3 && Player.c < this.a + n2 / 2 + 3) {
                    this.a(1000);
                    this.a = 3;
                    return;
                }
                if (Player.c > this.a + n2 / 2 - 6 && Player.c < this.a + n2 / 2 + 6) {
                    this.a(800);
                    this.a = 3;
                    return;
                }
                if (Player.c > this.a + n2 / 2 - 9 && Player.c < this.a + n2 / 2 + 9) {
                    this.a(600);
                    this.a = 3;
                    return;
                }
                if (Player.c <= this.a || Player.c >= this.a + n2) break;
                this.a(400);
                this.a = 3;
                return;
            }
            case 6: {
                switch (this.b) {
                    case 0: {
                        if (GameCanvas.a == null) break;
                        GameCanvas.a.b(0);
                        GameCanvas.a.a(true);
                        break;
                    }
                    case 1: {
                        if (GameCanvas.a == null || !GameCanvas.a.a()) break;
                        GameCanvas.a.b(2);
                        GameCanvas.a.a(true);
                        this.b = (byte)2;
                    }
                }
                if (c) {
                    this.c = d;
                    if (!this.b) break;
                    this.b = false;
                    if (GameCanvas.a != null) {
                        GameCanvas.a.b(1);
                        GameCanvas.a.a(false);
                    }
                    this.b = 1;
                    return;
                }
                this.c = 0;
                return;
            }
            case 7: {
                ++this.a;
                switch (this.b) {
                    case 0: {
                        if (Player.a == 2 && Player.x > 0 && this.a(30, 10)) {
                            object = com.xy.SpriteAnimator.a(this.a, (int)this.b, Player.c, Player.d, 2);
                            this.a = (short)(this.a + object[0]);
                            this.b = (short)(this.b + object[1]);
                        }
                        if ((Player.h == 13 || Player.h == 8 || Player.h == 9 || Player.h == 5 || Player.h == 6) && Player.c > this.a - (c >> 1) && Player.c < this.a + n2 + (c >> 1) && Player.d - d < this.b + n3 && Player.d - d > this.b - 10) {
                            this.a = 0;
                            this.b = 1;
                            Player.d = (short)(Player.d + 1);
                            Player.a = ++Player.k + "x100";
                            Player.j = Player.i;
                            Player.m += Player.k * 100;
                            com.xy.Projectile.c();
                        }
                        if (Player.h != 10 || Player.c <= this.a - (c >> 1) || Player.c >= this.a + n2 + (c >> 1) || Player.d <= this.b || Player.d >= this.b + 8) break;
                        this.a = 0;
                        this.b = 1;
                        Player.d = (short)(Player.d + 1);
                        Player.a = ++Player.k + "x100";
                        Player.j = Player.i;
                        Player.m += Player.k * 100;
                        com.xy.Projectile.c();
                        break block0;
                    }
                    case 1: {
                        if (GameConfig.a == 128) {
                            if (this.a < 4) break;
                            this.b = (byte)2;
                            break block0;
                        }
                        if (this.a < 9) break;
                        this.b = (byte)2;
                    }
                }
                return;
            }
            case 8: {
                ++this.a;
                return;
            }
            case 9: {
                ++this.a;
                switch (this.b) {
                    case 0: {
                        if (Player.h != 13 && Player.h != 8 && Player.h != 9 && Player.h != 5 && Player.h != 6 && Player.h != 10 || Player.c <= this.a - (c >> 1) || Player.c >= this.a + n2 + (c >> 1) || Player.d - d >= this.b + n3 || Player.d <= this.b) break;
                        this.b = false;
                        this.a = 0;
                        this.b = 1;
                        Player.x = 160;
                        GameCanvas.a((byte)43, true);
                        break block0;
                    }
                    case 1: {
                        if (this.a <= 8) break;
                        this.b = (byte)2;
                    }
                }
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                ++this.a;
                if (!this.b && this.a >= 3) {
                    this.b = true;
                }
                switch (this.b) {
                    case 0: {
                        if ((Player.h == 8 || Player.h == 9 || Player.h == 5 || Player.h == 6) && Player.c > this.a - (c >> 2) && Player.c < this.a + n2 + (c >> 2) && Player.d - d < this.b + n3 && Player.d - d > this.b - 10) {
                            this.b();
                        }
                        if (Player.h != 10 || Player.c <= this.a - (c >> 2) || Player.c >= this.a + n2 + (c >> 2) || Player.d <= this.b || Player.d >= this.b + 8) break;
                        if (Player.x > 0) {
                            this.b();
                            break block0;
                        }
                        Player.d = this.b + d + 2;
                        Player.h = 0;
                        Player.g = (short)11;
                        Player.h = (short)11;
                        break block0;
                    }
                    case 1: {
                        this.e = (byte)(this.a % 2);
                        this.a = this.f == 0 ? (short)(this.a - 3) : (short)(this.a + 3);
                        this.b = (short)(this.b + this.b);
                        this.b += 2;
                    }
                }
                return;
            }
            case 17: {
                return;
            }
            case 18: {
                ++this.a;
            }
        }
    }

    public final void b() {
        if (GameCanvas.a == 14) {
            Player.a = ++Player.l + "x2000";
            Player.j = Player.i;
            Player.m += Player.l * 2000;
        }
        this.b = 1;
        this.b = false;
        this.a = 0;
        this.f = this.a;
        this.g = this.b;
        this.b = -12;
        this.f = Player.c < this.a + (c >> 1) ? (byte)1 : 0;
        com.xy.SpriteAnimator.e();
    }

    private void a(int n2) {
        this.b = false;
        Player.u = 19;
        Player.Boss6DesertKing = n2;
        GameCanvas.a[0] = "奖励";
        GameCanvas.a[1] = "" + Player.Boss6DesertKing;
        Player.m += Player.Boss6DesertKing;
    }

    private static void c() {
        Player.u = 19;
        if (Player.b && Player.d >= 50) {
            Player.b = false;
            Player.e = (short)(Player.e + 1);
            GameCanvas.a[0] = "奖励生命";
            GameCanvas.a[1] = "";
        }
    }

    public final void a(Graphics graphics) {
        int n2 = GameCanvas.b(this.a);
        int n3 = GameCanvas.c(this.b);
        n3 = GameCanvas.a(n3);
        int n4 = GameCanvas.c(this.c);
        if (n3 < -this.e || n3 > GameConfig.b) {
            return;
        }
        block0 : switch (this.a) {
            case 0: {
                if (GameCanvas.d == 10 || GameCanvas.d == 11) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 - 4 + GameCanvas.b);
                    return;
                }
                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b);
                return;
            }
            case 1: {
                if (this.a == 49 || this.a <= 0) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.a[0], this.d, this.e);
                    return;
                }
                if (this.a == 48) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.a[1], this.d, this.e);
                    return;
                }
                if (this.a != 47) break;
                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.a[2], this.d, this.e);
                return;
            }
            case 2: {
                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b);
                return;
            }
            case 3: {
                if (this.a == 3 || this.a <= 0) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, 0, this.d, this.e);
                }
                if (this.a == 2) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, this.e, this.d, this.e);
                }
                if (this.a != 1) break;
                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, 2 * this.e, this.d, this.e);
                return;
            }
            case 4: {
                if (!this.b && this.a <= 0) {
                    return;
                }
                if (this.a == 2) {
                    com.xy.SpriteAnimator.a(graphics, GameCanvas.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.b[0], this.d, GameConfig.b[1] - GameConfig.b[0]);
                }
                if (this.a != 1) break;
                com.xy.SpriteAnimator.a(graphics, GameCanvas.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.b[1], this.d, this.a.getHeight() - GameConfig.b[1]);
                return;
            }
            case 5: {
                if (!this.b && this.a <= 0) {
                    return;
                }
                if (GameConfig.a == 128 || GameConfig.a == 176) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b);
                    return;
                }
                if (this.a == 3 || this.a <= 0) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.c[0], this.d, GameConfig.c[1] - GameConfig.c[0]);
                }
                if (this.a == 2) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.c[2], this.d, GameConfig.c[3] - GameConfig.c[2]);
                }
                if (this.a != 1) break;
                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, GameConfig.c[3], this.d, this.a.getHeight() - GameConfig.c[3]);
                return;
            }
            case 6: {
                if (GameConfig.a == 128 || GameConfig.a == 176) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 - this.e + GameCanvas.b);
                    return;
                }
                if (GameConfig.a == 208) {
                    com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 - this.e + GameCanvas.b, 0, this.a % 2 / 2 * this.e, this.d, this.e);
                    return;
                }
                if (GameConfig.a != 240 && GameConfig.a != 320 && GameConfig.a != 360) break;
                graphics.setClip(0, 0, GameConfig.a, GameConfig.b);
                GameCanvas.a.a(graphics, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b);
                GameCanvas.a.a();
                return;
            }
            case 7: {
                switch (this.b) {
                    case 0: {
                        com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b, 0, this.a % 8 / 2 * this.e, this.d, this.e);
                    }
                }
                return;
            }
            case 8: {
                return;
            }
            case 9: {
                n4 = this.a.getWidth();
                int n5 = this.a.getHeight() / 4;
                switch (this.b) {
                    case 0: {
                        com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, 0, this.a % 8 / 2 * n5, n4, n5);
                    }
                }
                return;
            }
            case 13: {
                switch (this.b) {
                    case 0: 
                    case 1: {
                        if (this.e == 0) {
                            if (this.a % 4 < 2) {
                                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, 0, this.e, this.d, this.e);
                                break block0;
                            }
                            com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.d, this.e, this.d, this.e);
                            break block0;
                        }
                        if (this.a % 4 < 2) {
                            com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, 0, 0, this.d, this.e);
                            break block0;
                        }
                        com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.d, 0, this.d, this.e);
                    }
                }
                return;
            }
            case 14: {
                switch (this.b) {
                    case 0: 
                    case 1: {
                        if (GameConfig.a == 128) {
                            com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.a % 2 * this.d, 0, this.d, this.e);
                            break block0;
                        }
                        com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.a % 4 * this.d, 0, this.d, this.e);
                    }
                }
                return;
            }
            case 16: {
                switch (this.b) {
                    case 0: 
                    case 1: {
                        if (this.a % 4 < 2) {
                            com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, 0, 0, this.d, this.e);
                            break block0;
                        }
                        com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.d, 0, this.d, this.e);
                    }
                }
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 15: {
                switch (this.b) {
                    case 0: 
                    case 1: {
                        if (this.e == 0) {
                            if (GameConfig.a == 128) {
                                com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, 0, this.e, this.d, this.e);
                                break block0;
                            }
                            com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.a % 2 * this.d, this.e, this.d, this.e);
                            break block0;
                        }
                        if (GameConfig.a == 128) {
                            com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, 0, 0, this.d, this.e);
                            break block0;
                        }
                        com.xy.SpriteAnimator.a(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, this.a % 2 * this.d, 0, this.d, this.e);
                    }
                }
                return;
            }
            case 17: {
                if (GameConfig.a == 128) {
                    com.xy.SpriteAnimator.c(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b);
                    return;
                }
                this.a = GameCanvas.a == 15 ? ++this.a : 4;
                if (this.a > 19) {
                    this.a = 19;
                }
                com.xy.SpriteAnimator.b(graphics, this.a, n2 + 4 + GameCanvas.a, n3 - this.a.getHeight() + 11 + GameCanvas.b, GameConfig.a[this.a % 5], 0, GameConfig.a[this.a % 5 + 1] - GameConfig.a[this.a % 5], this.a.getHeight());
                com.xy.SpriteAnimator.b(graphics, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b, GameConfig.a[5], 0, this.a.getWidth() - GameConfig.a[5], this.a.getHeight());
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(Graphics object) {
        int n2 = GameCanvas.b(this.a);
        int n3 = GameCanvas.c(this.b);
        n3 = GameCanvas.a(n3);
        n2 += GameCanvas.a;
        int n4 = GameCanvas.c(this.c);
        if (this.a == null || (n3 += GameCanvas.b) < -this.a.getHeight() || n3 > GameConfig.b) {
            return;
        }
        switch (this.a) {
            case 4: {
                if (!this.b && this.a <= 0) {
                    return;
                }
                if (this.a != 3 && this.a > 0) return;
                com.xy.SpriteAnimator.a((Graphics)object, this.a, n2 + GameCanvas.a, n3 + n4 + GameCanvas.b);
                return;
            }
            case 5: {
                if (GameConfig.a == 128 || GameConfig.a == 176) return;
                if (!this.b && this.a <= 0) {
                    return;
                }
                if (this.a != 3 && this.a > 0) return;
                int n5 = GameConfig.a == 128 ? -2 : (GameConfig.a == 176 || GameConfig.a == 208 ? -1 : 4);
                com.xy.SpriteAnimator.a((Graphics)object, this.a, n2 + GameCanvas.a, n3 + n4 + n5 + GameCanvas.b, 0, GameConfig.c[1], this.d, GameConfig.c[2] - GameConfig.c[1]);
                return;
            }
            case 7: {
                switch (this.b) {
                    case 1: {
                        if (GameConfig.a == 128) {
                            com.xy.SpriteAnimator.a((Graphics)object, GameCanvas.i, n2 - (this.d - GameConfig.b[7][0]) / 2 + GameCanvas.a, n3 + n4 - (this.e - GameConfig.b[7][1]) / 2 + GameCanvas.b);
                            return;
                        }
                        int n6 = GameCanvas.i.getWidth();
                        int n7 = GameCanvas.i.getHeight() / 3;
                        com.xy.SpriteAnimator.a((Graphics)object, GameCanvas.i, n2 - (n6 - GameConfig.b[7][0]) / 2 + GameCanvas.a, n3 + n4 - (n7 - GameConfig.b[7][1]) / 2 + GameCanvas.b, 0, this.a % 9 / 3 * n7, n6, n7);
                    }
                }
                return;
            }
            case 8: {
                if (this.a >= 20 || this.a % 2 != 0) return;
                com.xy.SpriteAnimator.a((Graphics)object, this.a, n2 + GameCanvas.a, GameConfig.b / 2);
                return;
            }
            case 9: {
                int n8 = this.a.getWidth();
                int n9 = this.a.getHeight() / 4;
                if (GameCanvas.c == null) return;
                n4 = GameCanvas.c.getWidth();
                int n10 = GameCanvas.c.getHeight() / 4;
                if (GameConfig.a == 176) {
                    n10 = GameCanvas.c.getHeight() / 2;
                }
                switch (this.b) {
                    case 1: {
                        com.xy.SpriteAnimator.a((Graphics)object, GameCanvas.c, n2 + (n8 - n4) / 2 + GameCanvas.a, n3 + (n9 - n10) / 2 + GameCanvas.b, 0, this.a / 2 * n10, n4, n10);
                    }
                }
                return;
            }
            case 18: {
                if (this.a >= 30 || this.a % 4 >= 2) return;
                com.xy.SpriteAnimator.a((Graphics)object, this.a, n2 + GameCanvas.a, n3 + GameCanvas.b);
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                switch (this.b) {
                    case 0: 
                    case 1: {
                        if (this.b) return;
                        Object object2 = object;
                        object = this;
                        n3 = GameCanvas.d.getWidth();
                        n4 = GameCanvas.d.getHeight() / 4;
                        if (GameConfig.a == 128 || GameConfig.a == 176) {
                            n4 = GameCanvas.d.getHeight() / 2;
                        }
                        com.xy.SpriteAnimator.a((Graphics)object2, GameCanvas.d, GameCanvas.b(((Projectile)object).f) - n3 / 2, GameCanvas.a(GameCanvas.c(((Projectile)object).g)) - n4 / 2, 0, ((Projectile)object).a * n4, n3, n4);
                    }
                }
            }
        }
    }
}

