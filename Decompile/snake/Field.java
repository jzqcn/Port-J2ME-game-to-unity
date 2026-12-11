/*
 * Decompiled with CFR 0.152.
 */
import com.hellomoto.fullscreen.FullCn;
import java.util.Date;
import java.util.Random;
import javax.microedition.lcdui.Graphics;

public class Field
extends FullCn
implements Runnable {
    private final int KEY_LEFT;
    private final int KEY_RIGHT;
    private final int KEY_UP;
    private final int KEY_DOWN;
    private final int X;
    private final int Y;
    private final int START;
    private final int PLAY;
    private final int END;
    private final int SLOW;
    private final int MEDIUM;
    private final int FAST;
    private Thread thread = new Thread(this);
    private Random random = new Random(new Date().getTime());
    private int lastKey = 1;
    private int gridSize = 8;
    private int snakeLength = 5;
    private int xApple;
    private int yApple;
    private int[] xSnake;
    private int[] ySnake;
    private int xSize = (this.getWidth() - 1) / this.gridSize;
    private int ySize = (this.getHeight() - 1) / this.gridSize;
    private int xLeft = (this.getWidth() - 1 - this.xSize * this.gridSize) / 2;
    private int yLeft = (this.getHeight() - 1 - this.ySize * this.gridSize) / 2;
    private int xRemove;
    private int yRemove;
    private int gameState = 0;
    private int gameSpeed = 250;
    private int points;
    private boolean paintField = false;
    private boolean paintApple = false;
    private boolean paintBackground = true;
    private boolean gamePaused = false;

    public Field() {
        this.KEY_LEFT = 0;
        this.KEY_RIGHT = 1;
        this.KEY_UP = 2;
        this.KEY_DOWN = 3;
        this.X = 0;
        this.Y = 1;
        this.START = 0;
        this.PLAY = 1;
        this.END = 2;
        this.SLOW = 500;
        this.MEDIUM = 250;
        this.FAST = 150;
        this.resetGame();
        this.thread.start();
    }

    protected void pause() {
        if (this.gameState == 1) {
            this.gamePaused ^= true;
        }
    }

    private void resetGame() {
        this.lastKey = 1;
        this.points = 0;
        this.snakeLength = 5;
        this.xRemove = 0;
        this.yRemove = 0;
        this.xSnake = new int[this.xSize * this.ySize];
        this.ySnake = new int[this.ySize * this.xSize];
        int index = 0;
        while (index < this.snakeLength) {
            this.xSnake[index] = 5 - index;
            this.ySnake[index] = 1;
            ++index;
        }
        this.randomizeApple();
    }

    private void randomizeApple() {
        boolean goodApple = false;
        while (!goodApple) {
            goodApple = true;
            int index = 0;
            while (index < 2) {
                int integer = this.random.nextInt();
                if ((integer = Math.abs(integer)) == Integer.MIN_VALUE) {
                    integer = Integer.MAX_VALUE;
                }
                switch (index) {
                    case 0: {
                        this.xApple = integer % this.xSize;
                        break;
                    }
                    case 1: {
                        this.yApple = integer % this.ySize;
                        break;
                    }
                }
                ++index;
            }
            int index2 = 0;
            while (index2 < this.snakeLength) {
                if (this.xSnake[index2] == this.xApple && this.ySnake[index2] == this.yApple) {
                    goodApple = false;
                }
                ++index2;
            }
        }
    }

    public void keyPressed(int keyCode) {
        switch (this.getGameAction(keyCode)) {
            case 2: {
                if (this.gameState != 1 || this.gamePaused || this.xSnake[0] - 1 == this.xSnake[1]) break;
                this.lastKey = 0;
                break;
            }
            case 5: {
                if (this.gameState != 1 || this.gamePaused || this.xSnake[0] + 1 == this.xSnake[1]) break;
                this.lastKey = 1;
                break;
            }
            case 1: {
                if (this.gameState != 1 || this.gamePaused || this.ySnake[0] - 1 == this.ySnake[1]) break;
                this.lastKey = 2;
                break;
            }
            case 6: {
                if (this.gameState != 1 || this.gamePaused || this.ySnake[0] + 1 == this.ySnake[1]) break;
                this.lastKey = 3;
                break;
            }
            case 8: {
                if (this.gameState != 1) break;
                this.pause();
                break;
            }
        }
        switch (keyCode) {
            case 49: 
            case 50: 
            case 51: {
                if (this.gameState == 1) break;
                switch (keyCode) {
                    case 49: {
                        this.gameSpeed = 500;
                        break;
                    }
                    case 50: {
                        this.gameSpeed = 250;
                        break;
                    }
                    case 51: {
                        this.gameSpeed = 150;
                        break;
                    }
                }
                this.gameState = 1;
                this.resetGame();
                this.paintField = true;
                this.paintApple = true;
                this.repaint();
                break;
            }
        }
    }

    public void run() {
        while (true) {
            int xSnakeChange = 0;
            int ySnakeChange = 0;
            if (!this.gamePaused) {
                switch (this.lastKey) {
                    case 0: {
                        if (this.xSnake[0] - 1 < 0) {
                            this.gameState = 2;
                            this.paintBackground = true;
                        }
                        --xSnakeChange;
                        break;
                    }
                    case 1: {
                        if (this.xSnake[0] + 1 > this.xSize - 1) {
                            this.gameState = 2;
                            this.paintBackground = true;
                        }
                        ++xSnakeChange;
                        break;
                    }
                    case 2: {
                        if (this.ySnake[0] - 1 < 0) {
                            this.gameState = 2;
                            this.paintBackground = true;
                        }
                        --ySnakeChange;
                        break;
                    }
                    case 3: {
                        if (this.ySnake[0] + 1 > this.ySize - 1) {
                            this.gameState = 2;
                            this.paintBackground = true;
                        }
                        ++ySnakeChange;
                        break;
                    }
                }
                int index = 0;
                while (index < this.snakeLength) {
                    if (this.xSnake[0] + xSnakeChange == this.xSnake[index] && this.ySnake[0] + ySnakeChange == this.ySnake[index]) {
                        this.gameState = 2;
                        this.paintBackground = true;
                        break;
                    }
                    ++index;
                }
                if (this.gameState == 1) {
                    this.xRemove = this.xSnake[this.snakeLength - 1];
                    this.yRemove = this.ySnake[this.snakeLength - 1];
                    int index2 = this.snakeLength;
                    while (index2 > 0) {
                        this.xSnake[index2] = this.xSnake[index2 - 1];
                        this.ySnake[index2] = this.ySnake[index2 - 1];
                        --index2;
                    }
                    this.xSnake[0] = this.xSnake[0] + xSnakeChange;
                    this.ySnake[0] = this.ySnake[0] + ySnakeChange;
                    if (this.xSnake[0] == this.xApple && this.ySnake[0] == this.yApple) {
                        this.xSnake[this.snakeLength] = this.xSnake[this.snakeLength - 1];
                        this.ySnake[this.snakeLength] = this.ySnake[this.snakeLength - 1];
                        this.paintApple = true;
                        this.points += this.snakeLength;
                        ++this.snakeLength;
                        this.randomizeApple();
                    }
                }
            }
            this.repaint();
            try {
                Thread.sleep(this.gameSpeed);
                continue;
            }
            catch (Exception exception) {
                continue;
            }
            break;
        }
    }

    public void paint(Graphics graphics) {
        if (this.paintField) {
            graphics.setColor(103, 156, 222);
            graphics.fillRect(0, 0, this.getWidth(), this.getHeight());
            graphics.setColor(255, 255, 255);
            graphics.fillRect(this.xLeft, this.yLeft, this.xSize * this.gridSize, this.ySize * this.gridSize);
            graphics.setColor(223, 223, 223);
            int index = 0;
            while (index < this.xSize + 1) {
                graphics.fillRect(this.xLeft + index * this.gridSize, this.yLeft, 1, this.ySize * this.gridSize + 1);
                ++index;
            }
            int index2 = 0;
            while (index2 < this.ySize + 1) {
                graphics.fillRect(this.xLeft, this.yLeft + index2 * this.gridSize, this.xSize * this.gridSize + 1, 1);
                ++index2;
            }
            graphics.setColor(80, 127, 184);
            graphics.drawRect(this.xLeft, this.yLeft, this.xSize * this.gridSize, this.ySize * this.gridSize);
            graphics.setColor(103, 156, 222);
            int index3 = 1;
            while (index3 < this.snakeLength) {
                graphics.fillRect(this.xLeft + this.xSnake[index3] * this.gridSize + 1, this.yLeft + this.ySnake[index3] * this.gridSize + 1, this.gridSize - 1, this.gridSize - 1);
                ++index3;
            }
            this.paintField = false;
        } else if (this.paintBackground) {
            graphics.setColor(80, 127, 184);
            graphics.fillRect(0, 0, this.getWidth(), this.getHeight() - 15);
            graphics.setColor(255, 255, 255);
            graphics.fillRect(0, this.getHeight() - 15, this.getWidth(), 15);
            this.paintBackground = false;
        }
        switch (this.gameState) {
            case 0: {
                graphics.setColor(255, 255, 255);
                graphics.drawString("Press", 5, 2, 20);
                graphics.drawString("1 | Slow", 8, 19, 20);
                graphics.drawString("2 | Medium", 8, 31, 20);
                graphics.drawString("3 | Fast", 8, 43, 20);
                break;
            }
            case 1: {
                graphics.setColor(255, 255, 255);
                graphics.fillRect(this.xLeft + this.xRemove * this.gridSize + 1, this.yLeft + this.yRemove * this.gridSize + 1, this.gridSize - 1, this.gridSize - 1);
                if (this.paintApple) {
                    graphics.setColor(93, 187, 95);
                    graphics.fillRect(this.xLeft + this.xApple * this.gridSize + 1, this.yLeft + this.yApple * this.gridSize + 1, this.gridSize - 1, this.gridSize - 1);
                    this.paintApple = false;
                }
                graphics.setColor(103, 156, 222);
                graphics.fillRect(this.xLeft + this.xSnake[1] * this.gridSize + 1, this.yLeft + this.ySnake[1] * this.gridSize + 1, this.gridSize - 1, this.gridSize - 1);
                graphics.fillRect(this.xLeft + this.xSnake[this.snakeLength - 1] * this.gridSize + 1, this.yLeft + this.ySnake[this.snakeLength - 1] * this.gridSize + 1, this.gridSize - 1, this.gridSize - 1);
                graphics.setColor(80, 127, 184);
                graphics.fillRect(this.xLeft + this.xSnake[0] * this.gridSize + 1, this.yLeft + this.ySnake[0] * this.gridSize + 1, this.gridSize - 1, this.gridSize - 1);
                break;
            }
            case 2: {
                graphics.setColor(255, 255, 255);
                graphics.drawString("Press", 5, 2, 20);
                graphics.drawString("1 | Slow", 8, 19, 20);
                graphics.drawString("2 | Medium", 8, 31, 20);
                graphics.drawString("3 | Fast", 8, 43, 20);
                graphics.setColor(0, 0, 0);
                graphics.drawString(Integer.toString(this.points), this.getWidth() / 2, this.getHeight() - 15, 17);
                break;
            }
        }
    }
}

