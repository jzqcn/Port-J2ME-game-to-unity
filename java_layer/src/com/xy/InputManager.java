
package com.xy;

public final class InputManager {
    private static long lastInputTime;
    private static int holdCounter;
    private static int lastKeyIndex;
    public static byte[] keyStates;
    private static byte[] keyTransitions;
    private static int repeatDelay;

    public static void onKeyPress(int keyCode) {
        long now = System.currentTimeMillis();
        if (now - lastInputTime < 0L) {
            return;
        }
        lastInputTime = now;
        int idx = -1;
        switch (keyCode) {
            case -3: case 50: case 116: case 87: case 119: { // W
                idx = 0; break;
            }
            case -4: case 56: case 98: case 83: case 115: { // S
                idx = 1; break;
            }
            case -2: case 52: case 102: case 65: case 97: { // A
                idx = 2; break;
            }
            case -1: case 54: case 104: case 68: case 100: { // D
                idx = 3; break;
            }
            case -5: case 53: case 103: case 10: case 32: { // Enter, Space
                idx = 4; break;
            }
            case -7: case 75: case 107: { idx = 5; break; }
            case -6: case 74: case 106: { idx = 6; break; }
            case 48: case 109: { idx = 7; break; }
            case 49: case 114: { idx = 8; break; }
            case 51: case 121: { idx = 9; break; }
            case 55: case 118: { idx = 10; break; }
            case 57: case 110: { idx = 11; break; }
            case 42: case 117: { idx = 12; break; }
            case 35: { idx = 13; break; }
        }
        if (idx >= 0 && lastKeyIndex == idx && holdCounter <= 0) {
            InputManager.keyStates[idx] = 3;
            return;
        }
        if (idx >= 0) {
            holdCounter = 0;
            lastKeyIndex = idx;
            InputManager.keyStates[idx] = 1;
            InputManager.keyTransitions[idx] = 0;
        }
    }

    public static void onKeyRelease(int keyCode) {
        int idx = -1;
        switch (keyCode) {
            case -3: case 50: case 116: case 87: case 119: { idx = 0; break; }
            case -4: case 56: case 98: case 83: case 115: { idx = 1; break; }
            case -2: case 52: case 102: case 65: case 97: { idx = 2; break; }
            case -1: case 54: case 104: case 68: case 100: { idx = 3; break; }
            case -5: case 53: case 103: case 10: case 32: { idx = 4; break; }
            case -7: case 75: case 107: { idx = 5; break; }
            case -6: case 74: case 106: { idx = 6; break; }
            case 48: case 109: { idx = 7; break; }
            case 49: case 114: { idx = 8; break; }
            case 51: case 121: { idx = 9; break; }
            case 55: case 118: { idx = 10; break; }
            case 57: case 110: { idx = 11; break; }
            case 42: case 117: { idx = 12; break; }
            case 35: { idx = 13; break; }
        }
        if (idx >= 0) {
            if (keyStates[idx] == 1) {
                InputManager.keyTransitions[idx] = -1;
                return;
            }
            InputManager.keyStates[idx] = -1;
            InputManager.keyTransitions[idx] = 0;
        }
    }

    public static void update() {
        ++holdCounter;
        for (int i = 0; i <= 13; ++i) {
            if (keyTransitions[i] == 0) {
                switch (keyStates[i]) {
                    case -1: { InputManager.keyStates[i] = 0; break; }
                    case 1:  { InputManager.keyStates[i] = 2; break; }
                    case 3:  { InputManager.keyStates[i] = 4; break; }
                }
                continue;
            }
            InputManager.keyStates[i] = keyTransitions[i];
            InputManager.keyTransitions[i] = 0;
        }
    }

    // Reset all key states
    public static void reset() {
        holdCounter = 0;
        lastKeyIndex = -1;
        for (int i = 0; i < keyStates.length; ++i) {
            InputManager.keyStates[i] = 0;
            InputManager.keyTransitions[i] = 0;
        }
    }

    static {
        lastInputTime = 0L;
        lastKeyIndex = -1;
        keyStates = new byte[14];
        keyTransitions = new byte[14];
        repeatDelay = 0;
    }
}