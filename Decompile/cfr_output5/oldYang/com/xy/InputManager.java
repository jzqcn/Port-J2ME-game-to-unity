/*
 * Decompiled with CFR 0.152.
 */
package com.xy;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class InputManager {
    private static long a = 0L;
    private static int a;
    private static int b;
    public static byte[] a;
    private static byte[] b;
    private static int c;

    public static void a(int n2) {
        long l2 = System.currentTimeMillis();
        if (l2 - a < 0L) {
            return;
        }
        a = System.currentTimeMillis();
        int n3 = -1;
        switch (n2) {
            case -3: 
            case 50: 
            case 116: {
                n3 = 0;
                break;
            }
            case -4: 
            case 56: 
            case 98: {
                n3 = 1;
                break;
            }
            case -2: 
            case 52: 
            case 102: {
                n3 = 2;
                break;
            }
            case -1: 
            case 54: 
            case 104: {
                n3 = 3;
                break;
            }
            case -5: 
            case 53: 
            case 103: {
                n3 = 4;
                break;
            }
            case -7: {
                n3 = 5;
                break;
            }
            case -6: {
                n3 = 6;
                break;
            }
            case 48: 
            case 109: {
                n3 = 7;
                break;
            }
            case 49: 
            case 114: {
                n3 = 8;
                break;
            }
            case 51: 
            case 121: {
                n3 = 9;
                break;
            }
            case 55: 
            case 118: {
                n3 = 10;
                break;
            }
            case 57: 
            case 110: {
                n3 = 11;
                break;
            }
            case 42: 
            case 117: {
                n3 = 12;
                break;
            }
            case 35: 
            case 106: {
                n3 = 13;
            }
        }
        if (n3 >= 0 && b == n3 && a <= 0) {
            InputManager.a[n3] = 3;
            return;
        }
        if (n3 >= 0) {
            a = 0;
            b = n3;
            InputManager.a[n3] = 1;
            InputManager.b[n3] = 0;
        }
    }

    public static void b(int n2) {
        int n3 = -1;
        switch (n2) {
            case -3: 
            case 50: 
            case 116: {
                n3 = 0;
                break;
            }
            case -4: 
            case 56: 
            case 98: {
                n3 = 1;
                break;
            }
            case -2: 
            case 52: 
            case 102: {
                n3 = 2;
                break;
            }
            case -1: 
            case 54: 
            case 104: {
                n3 = 3;
                break;
            }
            case -5: 
            case 53: 
            case 103: {
                n3 = 4;
                break;
            }
            case -7: {
                n3 = 5;
                break;
            }
            case -6: {
                n3 = 6;
                break;
            }
            case 48: 
            case 109: {
                n3 = 7;
                break;
            }
            case 49: 
            case 114: {
                n3 = 8;
                break;
            }
            case 51: 
            case 121: {
                n3 = 9;
                break;
            }
            case 55: 
            case 118: {
                n3 = 10;
                break;
            }
            case 57: 
            case 110: {
                n3 = 11;
                break;
            }
            case 42: 
            case 117: {
                n3 = 12;
                break;
            }
            case 35: 
            case 106: {
                n3 = 13;
            }
        }
        if (n3 >= 0) {
            if (a[n3] == 1) {
                InputManager.b[n3] = -1;
                return;
            }
            InputManager.a[n3] = -1;
            InputManager.b[n3] = 0;
        }
    }

    public static void a() {
        ++a;
        for (int i2 = 0; i2 <= 13; ++i2) {
            if (b[i2] == 0) {
                switch (a[i2]) {
                    case -1: {
                        InputManager.a[i2] = 0;
                        break;
                    }
                    case 1: {
                        InputManager.a[i2] = 2;
                        break;
                    }
                    case 3: {
                        InputManager.a[i2] = 4;
                    }
                }
                continue;
            }
            InputManager.a[i2] = b[i2];
            InputManager.b[i2] = 0;
        }
    }

    public static void b() {
        a = 0;
        b = -1;
        for (int i2 = 0; i2 < a.length; ++i2) {
            InputManager.a[i2] = 0;
            InputManager.b[i2] = 0;
        }
    }

    static {
        b = -1;
        a = new byte[14];
        b = new byte[14];
        c = 0;
    }
}

