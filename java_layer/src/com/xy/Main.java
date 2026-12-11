package com.xy;

import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class Main
extends MIDlet {
    public static Main instance;
    public static GameCanvas mainCanvas;

    public Main() {
        instance = this;
    }

    public void startApp() {
        System.out.println("-= startApp =-");
        if (mainCanvas == null) {
            mainCanvas = new GameCanvas();
            Display.getDisplay(this).setCurrent(mainCanvas);
            mainCanvas.startGameThread();
        }
        if (GameCanvas.isPaused && GameCanvas.gameState != 0) {
            GameCanvas.pendingGameState = (byte)38;
            GameCanvas.gameState = (byte)38;
        }
        GameCanvas.isPaused = false;
    }

    protected void pauseApp() {
        System.out.println("-= pauseApp =-");
        GameCanvas.isPaused = true;
        SoundManager.stopCurrentSound();
        if (GameCanvas.pendingGameState != 38) {
            GameCanvas.prevGameState = GameCanvas.gameState;
        }
        InputManager.reset();
    }

    protected void destroyApp(boolean unconditional) {
        System.out.println(" MainCanvas.gameState " + GameCanvas.gameState);
        if ((GameCanvas.gameState == 34 || GameCanvas.gameState == 39) && GameCanvas.isTouchPressed) {
            //GameRenderer.openUrl(GameConfig.moreGamesUrl);
        }
        this.notifyDestroyed();
    }

    public static void exitApp() {
        GameCanvas.isPaused = true;
        instance.destroyApp(false);
        instance = null;
    }
}