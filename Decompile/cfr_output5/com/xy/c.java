/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

import com.xy.a;
import com.xy.ac;
import com.xy.q;
import com.xy.x;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class c {
    private byte var_byte_c = 0;
    private static byte var_byte_d;
    public short var_short_a;
    public short var_short_b;
    private short var_short_f;
    private short g;
    public byte var_byte_a;
    private short h;
    public short var_short_c;
    private byte var_byte_e;
    public short var_short_d;
    public short var_short_e;
    private int var_int_a;
    public boolean var_boolean_a;
    private Image var_javax_microedition_lcdui_Image_a;
    private boolean var_boolean_b = true;
    private static boolean var_boolean_c;
    public byte var_byte_b = 0;
    private int var_int_b;
    private byte var_byte_f;
    private static int var_int_c;
    private static int var_int_d;

    public c(int n2, int n3, int n4, int n5, Image image) {
        this.h = this.var_short_a = (short)n2;
        this.var_short_b = (short)n3;
        this.var_byte_a = (byte)n4;
        this.var_short_d = ac.var_short_arr_arr_b[this.var_byte_a][0];
        this.var_short_e = ac.var_short_arr_arr_b[this.var_byte_a][1];
        this.var_short_c = (short)n5;
        this.var_javax_microedition_lcdui_Image_a = image;
        this.var_byte_e = this.var_short_c > this.h ? (byte)1 : 0;
        if (this.var_byte_a == 7) {
            this.var_int_a = com.xy.a.int_a(0, 3);
        }
        if (this.var_byte_a == 16) {
            if (ac.var_int_a == 320) {
                this.var_short_b = (short)(this.var_short_b - 6);
            }
            if (ac.var_int_a == 360) {
                this.var_short_b = (short)(this.var_short_b + 5);
            }
        }
    }

    public final boolean a(int n2, int n3) {
        int n4 = x.c(this.var_short_b);
        return (n4 = x.int_a(n4)) >= -this.var_short_e - 5 + n2 && n4 <= ac.var_int_b + n3;
    }

    public final void a() {
        Object object;
        if (!this.a(-60, 0)) {
            return;
        }
        int n2 = (this.var_short_d << 7) / ac.var_int_a;
        int n3 = (this.var_short_e << 7) / ac.var_int_b;
        var_int_c = (q.var_int_a << 7) / ac.var_int_a;
        var_int_d = (q.var_int_b << 7) / ac.var_int_b;
        if (!q.var_boolean_a) {
            object = this;
            if (((c)object).var_short_c > 0) {
                if (((c)object).var_byte_e == 1) {
                    ((c)object).var_short_a = (short)(((c)object).var_short_a + 1);
                    if (((c)object).var_short_c > ((c)object).h) {
                        if (((c)object).var_short_a > ((c)object).var_short_c) {
                            ((c)object).var_byte_e = 0;
                        }
                    } else if (((c)object).var_short_a > ((c)object).h) {
                        ((c)object).var_byte_e = 0;
                    }
                } else if (((c)object).var_byte_e == 0) {
                    ((c)object).var_short_a = (short)(((c)object).var_short_a - 1);
                    if (((c)object).h < ((c)object).var_short_c) {
                        if (((c)object).var_short_a < ((c)object).h) {
                            ((c)object).var_byte_e = 1;
                        }
                    } else if (((c)object).var_short_a < ((c)object).var_short_c) {
                        ((c)object).var_byte_e = 1;
                    }
                }
            }
        }
        block0 : switch (this.var_byte_a) {
            case 0: {
                if (q.var_short_h != 2 && q.var_short_h != 1) {
                    this.var_byte_c = 0;
                    var_boolean_c = false;
                }
                if (q.var_short_h != 10 && q.var_short_h != 11 || q.var_int_c <= this.var_short_a - (var_int_c >> 2) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 2) || q.var_int_d <= this.var_short_b || q.var_int_d >= this.var_short_b + 8) break;
                if (this.var_short_c == -2) {
                    q.var_short_f = (short)-2;
                    var_boolean_c = true;
                } else if (this.var_short_c == -3) {
                    q.var_short_f = (short)-3;
                    var_boolean_c = true;
                } else if (this.var_short_c == -10) {
                    if (this.var_boolean_b) {
                        this.var_boolean_b = false;
                        if (x.var_byte_d == 0 && ac.var_byte_arr_g[1] == 0) {
                            ac.var_byte_arr_g[1] = 1;
                            x.b();
                            x.a((byte)41, true);
                        }
                    }
                } else if (this.var_short_c == -11) {
                    if (this.var_boolean_b) {
                        this.var_boolean_b = false;
                        if (x.var_byte_d == 0 && ac.var_byte_arr_g[2] == 0) {
                            ac.var_byte_arr_g[2] = 1;
                            x.b();
                            x.a((byte)42, true);
                        }
                    }
                } else if (this.var_short_c == -12 && this.var_boolean_b) {
                    this.var_boolean_b = false;
                    if (x.var_byte_d == 0 && ac.var_byte_arr_g[3] == 0) {
                        ac.var_byte_arr_g[3] = 1;
                        x.b();
                        x.a((byte)44, true);
                    }
                }
                if (q.var_boolean_a) {
                    q.var_int_h = 0;
                    q.var_int_d = this.var_short_b + 1;
                    q.var_short_g = 0;
                    q.var_short_h = 0;
                    return;
                }
                this.var_byte_c = var_byte_d;
                q.var_int_h = 0;
                q.var_int_d = this.var_short_b + this.var_byte_c + 2;
                q.var_short_g = (short)2;
                q.var_short_h = (short)2;
                return;
            }
            case 1: {
                --this.var_int_a;
                if (q.var_short_h != 2 && q.var_short_h != 1) {
                    this.var_byte_c = 0;
                }
                if (this.var_int_a > 0 || q.var_short_h != 10 && q.var_short_h != 11 || q.var_int_c <= this.var_short_a - (var_int_c >> 2) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 2) || q.var_int_d <= this.var_short_b || q.var_int_d >= this.var_short_b + 8) break;
                this.var_int_a = 49;
                this.var_byte_c = var_byte_d;
                q.var_int_h = 0;
                q.var_int_d = this.var_short_b + this.var_byte_c + 2;
                q.var_short_g = (short)2;
                q.var_short_h = (short)2;
                return;
            }
            case 2: {
                if (q.var_short_h != 2 && q.var_short_h != 1) {
                    this.var_byte_c = 0;
                }
                if ((q.var_short_h == 10 || q.var_short_h == 11) && q.var_int_c > this.var_short_a - (var_int_c >> 2) && q.var_int_c < this.var_short_a + n2 + (var_int_c >> 2) && q.var_int_d > this.var_short_b && q.var_int_d < this.var_short_b + 8) {
                    this.var_byte_c = var_byte_d;
                    q.var_int_h = 0;
                    q.var_int_d = this.var_short_b + this.var_byte_c + 2;
                    q.var_short_g = (short)2;
                    q.var_short_h = (short)2;
                }
                if (q.w >= 0 || q.x >= 0 || q.var_short_h != 8 && q.var_short_h != 9 && q.var_short_h != 5 && q.var_short_h != 6 || q.var_int_c <= this.var_short_a || q.var_int_c >= this.var_short_a + n2 || q.var_int_d - var_int_d >= this.var_short_b + n3 || q.var_int_d - var_int_d <= this.var_short_b - 10) break;
                q.var_int_d = this.var_short_b - 2;
                q.var_int_h = 0;
                q.var_short_g = (short)11;
                return;
            }
            case 3: {
                --this.var_int_a;
                if (q.var_short_h != 10 && q.var_short_h != 11 || q.var_int_c <= this.var_short_a - (var_int_c >> 2) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 2) || q.var_int_d <= this.var_short_b || q.var_int_d >= this.var_short_b + 8) break;
                this.var_int_a = 3;
                q.var_int_d = this.var_short_b + var_byte_d + 2;
                q.var_int_h = 0;
                q.var_short_g = (short)3;
                q.var_short_h = (short)4;
                return;
            }
            case 4: {
                --this.var_int_a;
                if (q.var_short_h != 8 && q.var_short_h != 9 && q.var_short_h != 5 && q.var_short_h != 6 || q.var_int_c <= this.var_short_a - (var_int_c >> 2) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 2) || q.var_int_d - var_int_d >= this.var_short_b + n3 || q.var_int_d - var_int_d <= this.var_short_b - 10) break;
                if (this.var_boolean_b) {
                    if (q.var_int_c > this.var_short_a + n2 / 2 - 3 && q.var_int_c < this.var_short_a + n2 / 2 + 3) {
                        this.a(1000);
                        this.var_int_a = 3;
                    } else if (q.var_int_c > this.var_short_a + n2 / 2 - 6 && q.var_int_c < this.var_short_a + n2 / 2 + 6) {
                        this.a(800);
                        this.var_int_a = 3;
                    } else if (q.var_int_c > this.var_short_a + n2 / 2 - 9 && q.var_int_c < this.var_short_a + n2 / 2 + 9) {
                        this.a(600);
                        this.var_int_a = 3;
                    } else if (q.var_int_c > this.var_short_a && q.var_int_c < this.var_short_a + n2) {
                        this.a(400);
                        this.var_int_a = 3;
                    }
                }
                q.var_int_d = this.var_short_b - 2;
                q.var_int_h = 0;
                q.var_short_g = (short)9;
                return;
            }
            case 5: {
                if (q.var_short_h == 12) {
                    return;
                }
                --this.var_int_a;
                if (!this.var_boolean_b || q.var_int_d <= this.var_short_b - 6 || q.var_int_d >= this.var_short_b + n3 + 6) break;
                if (q.var_int_c > this.var_short_a + n2 / 2 - 3 && q.var_int_c < this.var_short_a + n2 / 2 + 3) {
                    this.a(1000);
                    this.var_int_a = 3;
                    return;
                }
                if (q.var_int_c > this.var_short_a + n2 / 2 - 6 && q.var_int_c < this.var_short_a + n2 / 2 + 6) {
                    this.a(800);
                    this.var_int_a = 3;
                    return;
                }
                if (q.var_int_c > this.var_short_a + n2 / 2 - 9 && q.var_int_c < this.var_short_a + n2 / 2 + 9) {
                    this.a(600);
                    this.var_int_a = 3;
                    return;
                }
                if (q.var_int_c <= this.var_short_a || q.var_int_c >= this.var_short_a + n2) break;
                this.a(400);
                this.var_int_a = 3;
                return;
            }
            case 6: {
                switch (this.var_byte_b) {
                    case 0: {
                        if (x.var_a_a == null) break;
                        x.var_a_a.b(0);
                        x.var_a_a.a(true);
                        break;
                    }
                    case 1: {
                        if (x.var_a_a == null || !x.var_a_a.boolean_a()) break;
                        x.var_a_a.b(2);
                        x.var_a_a.a(true);
                        this.var_byte_b = (byte)2;
                    }
                }
                if (var_boolean_c) {
                    this.var_byte_c = var_byte_d;
                    if (!this.var_boolean_b) break;
                    this.var_boolean_b = false;
                    if (x.var_a_a != null) {
                        x.var_a_a.b(1);
                        x.var_a_a.a(false);
                    }
                    this.var_byte_b = 1;
                    return;
                }
                this.var_byte_c = 0;
                return;
            }
            case 7: {
                ++this.var_int_a;
                switch (this.var_byte_b) {
                    case 0: {
                        if (q.var_short_a == 2 && q.x > 0 && this.a(30, 10)) {
                            object = com.xy.a.a(this.var_short_a, (int)this.var_short_b, q.var_int_c, q.var_int_d, 2);
                            this.var_short_a = (short)(this.var_short_a + object[0]);
                            this.var_short_b = (short)(this.var_short_b + object[1]);
                        }
                        if ((q.var_short_h == 13 || q.var_short_h == 8 || q.var_short_h == 9 || q.var_short_h == 5 || q.var_short_h == 6) && q.var_int_c > this.var_short_a - (var_int_c >> 1) && q.var_int_c < this.var_short_a + n2 + (var_int_c >> 1) && q.var_int_d - var_int_d < this.var_short_b + n3 && q.var_int_d - var_int_d > this.var_short_b - 10) {
                            this.var_int_a = 0;
                            this.var_byte_b = 1;
                            q.var_short_d = (short)(q.var_short_d + 1);
                            q.var_java_lang_String_a = ++q.k + "x100";
                            q.j = q.var_int_i;
                            q.m += q.k * 100;
                            com.xy.c.c();
                        }
                        if (q.var_short_h != 10 || q.var_int_c <= this.var_short_a - (var_int_c >> 1) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 1) || q.var_int_d <= this.var_short_b || q.var_int_d >= this.var_short_b + 8) break;
                        this.var_int_a = 0;
                        this.var_byte_b = 1;
                        q.var_short_d = (short)(q.var_short_d + 1);
                        q.var_java_lang_String_a = ++q.k + "x100";
                        q.j = q.var_int_i;
                        q.m += q.k * 100;
                        com.xy.c.c();
                        break block0;
                    }
                    case 1: {
                        if (ac.var_int_a == 128) {
                            if (this.var_int_a < 4) break;
                            this.var_byte_b = (byte)2;
                            break block0;
                        }
                        if (this.var_int_a < 9) break;
                        this.var_byte_b = (byte)2;
                    }
                }
                return;
            }
            case 8: {
                ++this.var_int_a;
                return;
            }
            case 9: {
                ++this.var_int_a;
                switch (this.var_byte_b) {
                    case 0: {
                        if (q.var_short_h != 13 && q.var_short_h != 8 && q.var_short_h != 9 && q.var_short_h != 5 && q.var_short_h != 6 && q.var_short_h != 10 || q.var_int_c <= this.var_short_a - (var_int_c >> 1) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 1) || q.var_int_d - var_int_d >= this.var_short_b + n3 || q.var_int_d <= this.var_short_b) break;
                        this.var_boolean_b = false;
                        this.var_int_a = 0;
                        this.var_byte_b = 1;
                        q.x = 160;
                        x.a((byte)43, true);
                        break block0;
                    }
                    case 1: {
                        if (this.var_int_a <= 8) break;
                        this.var_byte_b = (byte)2;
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
                ++this.var_int_a;
                if (!this.var_boolean_b && this.var_int_a >= 3) {
                    this.var_boolean_b = true;
                }
                switch (this.var_byte_b) {
                    case 0: {
                        if ((q.var_short_h == 8 || q.var_short_h == 9 || q.var_short_h == 5 || q.var_short_h == 6) && q.var_int_c > this.var_short_a - (var_int_c >> 2) && q.var_int_c < this.var_short_a + n2 + (var_int_c >> 2) && q.var_int_d - var_int_d < this.var_short_b + n3 && q.var_int_d - var_int_d > this.var_short_b - 10) {
                            this.b();
                        }
                        if (q.var_short_h != 10 || q.var_int_c <= this.var_short_a - (var_int_c >> 2) || q.var_int_c >= this.var_short_a + n2 + (var_int_c >> 2) || q.var_int_d <= this.var_short_b || q.var_int_d >= this.var_short_b + 8) break;
                        if (q.x > 0) {
                            this.b();
                            break block0;
                        }
                        q.var_int_d = this.var_short_b + var_byte_d + 2;
                        q.var_int_h = 0;
                        q.var_short_g = (short)11;
                        q.var_short_h = (short)11;
                        break block0;
                    }
                    case 1: {
                        this.var_byte_e = (byte)(this.var_int_a % 2);
                        this.var_short_a = this.var_byte_f == 0 ? (short)(this.var_short_a - 3) : (short)(this.var_short_a + 3);
                        this.var_short_b = (short)(this.var_short_b + this.var_int_b);
                        this.var_int_b += 2;
                    }
                }
                return;
            }
            case 17: {
                return;
            }
            case 18: {
                ++this.var_int_a;
            }
        }
    }

    public final void b() {
        if (x.var_byte_a == 14) {
            q.var_java_lang_String_a = ++q.l + "x2000";
            q.j = q.var_int_i;
            q.m += q.l * 2000;
        }
        this.var_byte_b = 1;
        this.var_boolean_b = false;
        this.var_int_a = 0;
        this.var_short_f = this.var_short_a;
        this.g = this.var_short_b;
        this.var_int_b = -12;
        this.var_byte_f = q.var_int_c < this.var_short_a + (var_int_c >> 1) ? (byte)1 : 0;
        com.xy.a.e();
    }

    private void a(int n2) {
        this.var_boolean_b = false;
        q.u = 19;
        q.v = n2;
        x.var_java_lang_String_arr_a[0] = "\u5956\u52b1";
        x.var_java_lang_String_arr_a[1] = "" + q.v;
        q.m += q.v;
    }

    private static void c() {
        q.u = 19;
        if (q.var_boolean_b && q.var_short_d >= 50) {
            q.var_boolean_b = false;
            q.var_short_e = (short)(q.var_short_e + 1);
            x.var_java_lang_String_arr_a[0] = "\u5956\u52b1\u751f\u547d";
            x.var_java_lang_String_arr_a[1] = "";
        }
    }

    public final void a(Graphics graphics) {
        int n2 = x.b(this.var_short_a);
        int n3 = x.c(this.var_short_b);
        n3 = x.int_a(n3);
        int n4 = x.c(this.var_byte_c);
        if (n3 < -this.var_short_e || n3 > ac.var_int_b) {
            return;
        }
        block0 : switch (this.var_byte_a) {
            case 0: {
                if (x.var_byte_d == 10 || x.var_byte_d == 11) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 - 4 + x.var_int_b);
                    return;
                }
                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b);
                return;
            }
            case 1: {
                if (this.var_int_a == 49 || this.var_int_a <= 0) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_a[0], this.var_short_d, this.var_short_e);
                    return;
                }
                if (this.var_int_a == 48) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_a[1], this.var_short_d, this.var_short_e);
                    return;
                }
                if (this.var_int_a != 47) break;
                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_a[2], this.var_short_d, this.var_short_e);
                return;
            }
            case 2: {
                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b);
                return;
            }
            case 3: {
                if (this.var_int_a == 3 || this.var_int_a <= 0) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, 0, this.var_short_d, this.var_short_e);
                }
                if (this.var_int_a == 2) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, this.var_short_e, this.var_short_d, this.var_short_e);
                }
                if (this.var_int_a != 1) break;
                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, 2 * this.var_short_e, this.var_short_d, this.var_short_e);
                return;
            }
            case 4: {
                if (!this.var_boolean_b && this.var_int_a <= 0) {
                    return;
                }
                if (this.var_int_a == 2) {
                    com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_b[0], this.var_short_d, ac.var_byte_arr_b[1] - ac.var_byte_arr_b[0]);
                }
                if (this.var_int_a != 1) break;
                com.xy.a.a(graphics, x.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_b[1], this.var_short_d, this.var_javax_microedition_lcdui_Image_a.getHeight() - ac.var_byte_arr_b[1]);
                return;
            }
            case 5: {
                if (!this.var_boolean_b && this.var_int_a <= 0) {
                    return;
                }
                if (ac.var_int_a == 128 || ac.var_int_a == 176) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b);
                    return;
                }
                if (this.var_int_a == 3 || this.var_int_a <= 0) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_c[0], this.var_short_d, ac.var_byte_arr_c[1] - ac.var_byte_arr_c[0]);
                }
                if (this.var_int_a == 2) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_c[2], this.var_short_d, ac.var_byte_arr_c[3] - ac.var_byte_arr_c[2]);
                }
                if (this.var_int_a != 1) break;
                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, ac.var_byte_arr_c[3], this.var_short_d, this.var_javax_microedition_lcdui_Image_a.getHeight() - ac.var_byte_arr_c[3]);
                return;
            }
            case 6: {
                if (ac.var_int_a == 128 || ac.var_int_a == 176) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 - this.var_short_e + x.var_int_b);
                    return;
                }
                if (ac.var_int_a == 208) {
                    com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 - this.var_short_e + x.var_int_b, 0, this.var_int_a % 2 / 2 * this.var_short_e, this.var_short_d, this.var_short_e);
                    return;
                }
                if (ac.var_int_a != 240 && ac.var_int_a != 320 && ac.var_int_a != 360) break;
                graphics.setClip(0, 0, ac.var_int_a, ac.var_int_b);
                x.var_a_a.a(graphics, n2 + x.var_int_a, n3 + n4 + x.var_int_b);
                x.var_a_a.void_a();
                return;
            }
            case 7: {
                switch (this.var_byte_b) {
                    case 0: {
                        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b, 0, this.var_int_a % 8 / 2 * this.var_short_e, this.var_short_d, this.var_short_e);
                    }
                }
                return;
            }
            case 8: {
                return;
            }
            case 9: {
                n4 = this.var_javax_microedition_lcdui_Image_a.getWidth();
                int n5 = this.var_javax_microedition_lcdui_Image_a.getHeight() / 4;
                switch (this.var_byte_b) {
                    case 0: {
                        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, 0, this.var_int_a % 8 / 2 * n5, n4, n5);
                    }
                }
                return;
            }
            case 13: {
                switch (this.var_byte_b) {
                    case 0: 
                    case 1: {
                        if (this.var_byte_e == 0) {
                            if (this.var_int_a % 4 < 2) {
                                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, 0, this.var_short_e, this.var_short_d, this.var_short_e);
                                break block0;
                            }
                            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_short_d, this.var_short_e, this.var_short_d, this.var_short_e);
                            break block0;
                        }
                        if (this.var_int_a % 4 < 2) {
                            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, 0, 0, this.var_short_d, this.var_short_e);
                            break block0;
                        }
                        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_short_d, 0, this.var_short_d, this.var_short_e);
                    }
                }
                return;
            }
            case 14: {
                switch (this.var_byte_b) {
                    case 0: 
                    case 1: {
                        if (ac.var_int_a == 128) {
                            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_int_a % 2 * this.var_short_d, 0, this.var_short_d, this.var_short_e);
                            break block0;
                        }
                        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_int_a % 4 * this.var_short_d, 0, this.var_short_d, this.var_short_e);
                    }
                }
                return;
            }
            case 16: {
                switch (this.var_byte_b) {
                    case 0: 
                    case 1: {
                        if (this.var_int_a % 4 < 2) {
                            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, 0, 0, this.var_short_d, this.var_short_e);
                            break block0;
                        }
                        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_short_d, 0, this.var_short_d, this.var_short_e);
                    }
                }
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 15: {
                switch (this.var_byte_b) {
                    case 0: 
                    case 1: {
                        if (this.var_byte_e == 0) {
                            if (ac.var_int_a == 128) {
                                com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, 0, this.var_short_e, this.var_short_d, this.var_short_e);
                                break block0;
                            }
                            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_int_a % 2 * this.var_short_d, this.var_short_e, this.var_short_d, this.var_short_e);
                            break block0;
                        }
                        if (ac.var_int_a == 128) {
                            com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, 0, 0, this.var_short_d, this.var_short_e);
                            break block0;
                        }
                        com.xy.a.a(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, this.var_int_a % 2 * this.var_short_d, 0, this.var_short_d, this.var_short_e);
                    }
                }
                return;
            }
            case 17: {
                if (ac.var_int_a == 128) {
                    com.xy.a.c(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b);
                    return;
                }
                this.var_int_a = x.var_byte_a == 15 ? ++this.var_int_a : 4;
                if (this.var_int_a > 19) {
                    this.var_int_a = 19;
                }
                com.xy.a.b(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + 4 + x.var_int_a, n3 - this.var_javax_microedition_lcdui_Image_a.getHeight() + 11 + x.var_int_b, ac.var_short_arr_a[this.var_int_a % 5], 0, ac.var_short_arr_a[this.var_int_a % 5 + 1] - ac.var_short_arr_a[this.var_int_a % 5], this.var_javax_microedition_lcdui_Image_a.getHeight());
                com.xy.a.b(graphics, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b, ac.var_short_arr_a[5], 0, this.var_javax_microedition_lcdui_Image_a.getWidth() - ac.var_short_arr_a[5], this.var_javax_microedition_lcdui_Image_a.getHeight());
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(Graphics object) {
        int n2 = x.b(this.var_short_a);
        int n3 = x.c(this.var_short_b);
        n3 = x.int_a(n3);
        n2 += x.var_int_a;
        int n4 = x.c(this.var_byte_c);
        if (this.var_javax_microedition_lcdui_Image_a == null || (n3 += x.var_int_b) < -this.var_javax_microedition_lcdui_Image_a.getHeight() || n3 > ac.var_int_b) {
            return;
        }
        switch (this.var_byte_a) {
            case 4: {
                if (!this.var_boolean_b && this.var_int_a <= 0) {
                    return;
                }
                if (this.var_int_a != 3 && this.var_int_a > 0) return;
                com.xy.a.a((Graphics)object, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + x.var_int_b);
                return;
            }
            case 5: {
                if (ac.var_int_a == 128 || ac.var_int_a == 176) return;
                if (!this.var_boolean_b && this.var_int_a <= 0) {
                    return;
                }
                if (this.var_int_a != 3 && this.var_int_a > 0) return;
                int n5 = ac.var_int_a == 128 ? -2 : (ac.var_int_a == 176 || ac.var_int_a == 208 ? -1 : 4);
                com.xy.a.a((Graphics)object, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + n4 + n5 + x.var_int_b, 0, ac.var_byte_arr_c[1], this.var_short_d, ac.var_byte_arr_c[2] - ac.var_byte_arr_c[1]);
                return;
            }
            case 7: {
                switch (this.var_byte_b) {
                    case 1: {
                        if (ac.var_int_a == 128) {
                            com.xy.a.a((Graphics)object, x.var_javax_microedition_lcdui_Image_i, n2 - (this.var_short_d - ac.var_short_arr_arr_b[7][0]) / 2 + x.var_int_a, n3 + n4 - (this.var_short_e - ac.var_short_arr_arr_b[7][1]) / 2 + x.var_int_b);
                            return;
                        }
                        int n6 = x.var_javax_microedition_lcdui_Image_i.getWidth();
                        int n7 = x.var_javax_microedition_lcdui_Image_i.getHeight() / 3;
                        com.xy.a.a((Graphics)object, x.var_javax_microedition_lcdui_Image_i, n2 - (n6 - ac.var_short_arr_arr_b[7][0]) / 2 + x.var_int_a, n3 + n4 - (n7 - ac.var_short_arr_arr_b[7][1]) / 2 + x.var_int_b, 0, this.var_int_a % 9 / 3 * n7, n6, n7);
                    }
                }
                return;
            }
            case 8: {
                if (this.var_int_a >= 20 || this.var_int_a % 2 != 0) return;
                com.xy.a.a((Graphics)object, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, ac.var_int_b / 2);
                return;
            }
            case 9: {
                int n8 = this.var_javax_microedition_lcdui_Image_a.getWidth();
                int n9 = this.var_javax_microedition_lcdui_Image_a.getHeight() / 4;
                if (x.var_javax_microedition_lcdui_Image_c == null) return;
                n4 = x.var_javax_microedition_lcdui_Image_c.getWidth();
                int n10 = x.var_javax_microedition_lcdui_Image_c.getHeight() / 4;
                if (ac.var_int_a == 176) {
                    n10 = x.var_javax_microedition_lcdui_Image_c.getHeight() / 2;
                }
                switch (this.var_byte_b) {
                    case 1: {
                        com.xy.a.a((Graphics)object, x.var_javax_microedition_lcdui_Image_c, n2 + (n8 - n4) / 2 + x.var_int_a, n3 + (n9 - n10) / 2 + x.var_int_b, 0, this.var_int_a / 2 * n10, n4, n10);
                    }
                }
                return;
            }
            case 18: {
                if (this.var_int_a >= 30 || this.var_int_a % 4 >= 2) return;
                com.xy.a.a((Graphics)object, this.var_javax_microedition_lcdui_Image_a, n2 + x.var_int_a, n3 + x.var_int_b);
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                switch (this.var_byte_b) {
                    case 0: 
                    case 1: {
                        if (this.var_boolean_b) return;
                        Object object2 = object;
                        object = this;
                        n3 = x.var_javax_microedition_lcdui_Image_d.getWidth();
                        n4 = x.var_javax_microedition_lcdui_Image_d.getHeight() / 4;
                        if (ac.var_int_a == 128 || ac.var_int_a == 176) {
                            n4 = x.var_javax_microedition_lcdui_Image_d.getHeight() / 2;
                        }
                        com.xy.a.a((Graphics)object2, x.var_javax_microedition_lcdui_Image_d, x.b(((c)object).var_short_f) - n3 / 2, x.int_a(x.c(((c)object).g)) - n4 / 2, 0, ((c)object).var_int_a * n4, n3, n4);
                    }
                }
            }
        }
    }

    static {
        var_byte_d = (byte)3;
    }
}

