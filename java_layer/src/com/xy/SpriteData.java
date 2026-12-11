package com.xy;
import java.io.DataInputStream;
import java.io.InputStream;

import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class SpriteData {
    private static Font fontSmall;
    private static Font fontMedium;
    private static Font fontLarge;
    private byte[] flipLut;
    private boolean isLoaded;
    Object[][] spriteData;
    private Object[][] imageInfo;
    Image[] images;
    private String[][] textData;

    static {
        fontSmall = Font.getFont(0, 0, 8);
        fontMedium = Font.getFont(0, 0, 16);
        fontLarge = Font.getFont(0, 0, 16);
    }

    public SpriteData() {
        byte[] byArray = new byte[8];
        byArray[1] = 6;
        byArray[2] = 2;
        byArray[3] = 4;
        byArray[4] = 1;
        byArray[5] = 7;
        byArray[6] = 3;
        byArray[7] = 5;
        this.flipLut = byArray;
    }

    public final void setImage(int i, Image image) {
        this.images[i] = image;
    }

    public final void clearImages() {

        for (int i = 0; i < this.images.length; i++) {
            this.images[i] = null;
        }
        System.gc();
    }

    private void loadSpriteData(DataInputStream dataInputStream, int dataId) {
        try {
            int n3;
            int n4;
            this.spriteData[dataId] = new Object[3];
            int n5 = dataInputStream.readByte() ;
            Object[][] objectArray2 = new Object[n5][3];
            int n6 = 0;
            while (n6 < n5) {
                int n7 = dataInputStream.readByte();
                Object[][] tileDefs = new Object[n7][3];
                n4 = 0;
                while (n4 < n7) {
                    byte[] typeByte = new byte[1];
                    typeByte[0] = dataInputStream.readByte();
                    tileDefs[n4][0] = typeByte;
                    byte[] byArray2 = null;
                    Object tileData = null;
                    if (typeByte[0] == 0) {
                        byArray2 = new byte[3];
                        short[] coords = new short[2];
                        tileData = coords;
                        byArray2[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                    } else if (typeByte[0] == 1) {
                        short[] coords = new short[4];
                        tileData = coords;
                        byArray2 = new byte[3];
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                        byArray2[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        coords[2] = dataInputStream.readShort();
                        coords[3] = dataInputStream.readShort();
                    } else if (typeByte[0] == 2) {
                        short[] coords = new short[4];
                        tileData = coords;
                        byArray2 = new byte[3];
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                        byArray2[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        coords[2] = dataInputStream.readShort();
                        coords[3] = dataInputStream.readShort();
                    } else if (typeByte[0] == 3) {
                        short[] coords = new short[2];
                        tileData = coords;
                        byte[] byArray3 = new byte[7];
                        byArray2 = byArray3;
                        byArray3[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        byArray2[2] = dataInputStream.readByte();
                        byArray2[3] = dataInputStream.readByte();
                        byArray2[4] = dataInputStream.readByte();
                        byArray2[5] = dataInputStream.readByte();
                        byArray2[6] = dataInputStream.readByte();
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                    } else if (typeByte[0] == 4) {
                        short[] coords = new short[4];
                        tileData = coords;
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                        coords[2] = dataInputStream.readShort();
                        coords[3] = dataInputStream.readShort();
                    } else if (typeByte[0] == 5) {
                        short[] coords = new short[2];
                        tileData = coords;
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                    } else if (typeByte[0] == 6) {
                        short[] coords = new short[2];
                        tileData = coords;
                        byte[] byArray4 = new byte[2];
                        byArray2 = byArray4;
                        byArray4[0] = dataInputStream.readByte();
                        byArray2[1] = dataInputStream.readByte();
                        coords[0] = dataInputStream.readShort();
                        coords[1] = dataInputStream.readShort();
                    }
                    tileDefs[n4][1] = byArray2;
                    tileDefs[n4][2] = tileData;
                    ++n4;
                }
                objectArray2[n6][0] = tileDefs;
                n4 = dataInputStream.readByte() & 0xFF;
                Object[] animSeqs = new Object[n4];
                n3 = 0;
                while (n3 < n4) {
                    int n8 = dataInputStream.readByte() & 0xFF;
                    Object[] objectArray3 = new Object[n8];
                    n7 = 0;
                    while (n7 < n8) {
                        short[] sArray = new short[4];
                        sArray[0] = dataInputStream.readShort();
                        sArray[1] = dataInputStream.readShort();
                        sArray[2] = dataInputStream.readShort();
                        sArray[3] = dataInputStream.readShort();
                        objectArray3[n7] = sArray;
                        ++n7;
                    }
                    animSeqs[n3] = objectArray3;
                    ++n3;
                }
                objectArray2[n6][1] = animSeqs;
                n3 = dataInputStream.readByte() & 0xFF;
                Object[] collData = new Object[n3];
                int n9 = 0;
                while (n9 < n3) {
                    n7 = dataInputStream.readByte() & 0xFF;
                    Object[] collSub = new Object[n7];
                    n4 = 0;
                    while (n4 < n7) {
                        short[] sArray = new short[2];
                        sArray[0] = dataInputStream.readShort();
                        sArray[1] = dataInputStream.readShort();
                        collSub[n4] = sArray;
                        ++n4;
                    }
                    collData[n9] = collSub;
                    ++n9;
                }
                objectArray2[n6][2] = collData;
                ++n6;
            }
            this.spriteData[dataId][0] = objectArray2;
            n6 = dataInputStream.readByte() & 0xFF;
            Object[] objectArray4 = new Object[n6];
            int n10 = 0;
            while (n10 < n6) {
                n4 = dataInputStream.readByte() & 0xFF;
                Object[][] frameOffsets = new Object[n4][2];
                n3 = 0;
                while (n3 < n4) {
                    byte[] byArray = new byte[2];
                    byArray[0] = dataInputStream.readByte();
                    byArray[1] = dataInputStream.readByte();
                    frameOffsets[n3][0] = byArray;
                    short[] sArray = new short[2];
                    sArray[0] = dataInputStream.readShort();
                    sArray[1] = dataInputStream.readShort();
                    frameOffsets[n3][1] = sArray;
                    ++n3;
                }
                objectArray4[n10] = frameOffsets;
                ++n10;
            }
            this.spriteData[dataId][1] = objectArray4;
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }

    public final boolean load(String resourceName, int[] actionIds, int[] imageIds) {
        this.isLoaded = false;
        InputStream is = this.getClass().getResourceAsStream(resourceName);
        if (is == null) {
            return false;
        }
        DataInputStream dis = new DataInputStream(is);
        try {
            int disCount;
            int dataCount = dis.readByte() & 0xFF;
            this.spriteData = null;
            System.gc();
            this.spriteData = new Object[dataCount][];
            int num = 0;
            int actionIndex = 0;
            while (num < dataCount) {
                disCount = dis.readInt();
                if (actionIds == null || actionIndex < actionIds.length && actionIds[actionIndex] == num) {
                    this.loadSpriteData(dis, num);
                    ++actionIndex;
                } else {
                    dis.skip(disCount);
                }
                ++num;
            }
            this.imageInfo = new Object[dis.readByte() & 0xFF][2];
            this.images = new Image[this.imageInfo.length];
            num = 0;
            while (num < this.imageInfo.length) {
                short[][] sArray = new short[dis.readByte() & 0xFF][4];
                disCount = 0;
                while (disCount < sArray.length) {
                    int n6 = 0;
                    while (n6 < sArray[disCount].length) {
                        sArray[disCount][n6] = dis.readShort();
                        ++n6;
                    }
                    ++disCount;
                }
                this.imageInfo[num][0] = dis.readUTF();
                this.imageInfo[num][1] = sArray;
                ++num;
            }
            this.textData = new String[dis.readByte() & 0xFF][];
            num = 0;
            while (num < this.textData.length) {
                this.textData[num] = new String[dis.readByte() & 0xFF];
                int n7 = 0;
                while (n7 < this.textData[num].length) {
                    this.textData[num][n7] = dis.readUTF();
                    ++n7;
                }
                ++num;
            }
            if (imageIds == null) {
                num = 0;
                while (num < this.imageInfo.length) {
                    this.loadImage(num);
                    ++num;
                }
            } else {
                num = 0;
                while (num < imageIds.length) {
                    this.loadImage(imageIds[num]);
                    ++num;
                }
            }
            dis.close();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        this.isLoaded = true;
        return this.isLoaded;
    }

    private Image loadImage(int id) {
        if (id >= this.images.length || id < 0) {
            return null;
        }
        if (this.images[id] == null) {
            try {
                this.images[id] = Image.createImage((String) this.imageInfo[id][0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.images[id];
    }

    public final short[] getCollisionRect(int action, int direction, int frameIdx, int rectIdx, int offsetX, int offsetY, int flip, int flipX, int flipY) {
        Object[] objectArray = (Object[])((Object[][])this.spriteData[action][0])[direction][1];
        if (frameIdx >= objectArray.length) {
            return null;
        }
        if (rectIdx >= (objectArray = (Object[])objectArray[frameIdx]).length) {
            return null;
        }
        int rectX = flipX + ((short[])objectArray[rectIdx])[0];
        int rectY = flipY + ((short[])objectArray[rectIdx])[1];
        if ((flip & 2) > 0) {
            rectX = -rectX - ((short[])objectArray[rectIdx])[2] + 1;
        }
        if ((flip & 4) > 0) {
            rectY = -rectY - ((short[])objectArray[rectIdx])[3] + 1;
        }
        short[] result = new short[4];
        result[0] = (short)(rectX + offsetX);
        result[1] = (short)(rectY + offsetY);
        result[2] = ((short[])objectArray[rectIdx])[2];
        result[3] = ((short[])objectArray[rectIdx])[3];
        return result;
    }

    public final short[][] getCollisionRects8(int action, int direction, int frameIdx, int rectIdx, int offsetX, int offsetY, int flip, int flipX) {
        Object[] animData = (Object[])((Object[][])this.spriteData[0][0])[direction][1];
        if (frameIdx >= animData.length) {
            return null;
        }
        short[][] result = new short[((Object[])animData[frameIdx]).length][];
        int i = 0;
        while (i < result.length) {
            result[i] = this.getCollisionRect(0, direction, frameIdx, i, 0, 0, 0, 0, 0);
            ++i;
        }
        return result;
    }

    private void drawFrame(Graphics graphics, int x, int y, Image[] imageArray, int action, int direction, int flip, int offsetX, int offsetY) {
        this.drawFrame(graphics, x, y, imageArray, action, direction, flip, offsetX, offsetY, 0);
    }

    // type 6 的 tile 会引用同一份 .dat 里另一个 action / tile 组，必须递归绘制。
    // depth 用于防止数据里出现互相引用时无限递归。
    private void drawFrame(Graphics graphics, int x, int y, Image[] imageArray, int action, int direction, int flip, int offsetX, int offsetY, int depth) {
        if (depth > 4 || this.spriteData == null
                || action < 0 || action >= this.spriteData.length
                || this.spriteData[action] == null) {
            return;
        }
        Object[][] tileSets = (Object[][]) this.spriteData[action][0];
        if (tileSets == null || direction < 0 || direction >= tileSets.length
                || tileSets[direction] == null) {
            return;
        }
        Object[][] tiles = (Object[][]) tileSets[direction][0];
        if (tiles == null) {
            return;
        }
        int i = 0;
        while (i < tiles.length) {
            switch (((byte[])tiles[i][0])[0]) {
                case 0: {
                    int flipResult = flip;
                    int imgIdx = ((byte[])tiles[i][1])[0] & 0xFF;
                    Image img = imageArray != null && imageArray.length > imgIdx && imageArray[imgIdx] != null ? imageArray[imgIdx] : this.loadImage(imgIdx);
                    if (img == null) break;
                    int subIdx = ((byte[])tiles[i][1])[1] & 0xFF;
                    short[] imgInfo = ((short[][])this.imageInfo[imgIdx][1])[subIdx];
                    int tileFlip = ((byte[])tiles[i][1])[2];
                    int tileOffX = ((short[])tiles[i][2])[0];
                    int tileOffY = ((short[])tiles[i][2])[1];
                    int drawX = offsetX + tileOffX;
                    int drawY = offsetY + tileOffY;
                    if ((tileFlip & 1) > 0) {
                        if ((flip & 2) > 0 && (flip & 4) > 0) {
                            drawX = -drawX - imgInfo[3] + 1;
                            drawY = -drawY - imgInfo[2] + 1;
                        } else if ((flip & 2) > 0) {
                            drawX = -drawX - imgInfo[3] + 1;
                            flipResult = flip & 0xFFFFFFFD | 4;
                        } else if ((flip & 4) > 0) {
                            drawY = -drawY - imgInfo[2] + 1;
                            flipResult = flip & 0xFFFFFFFB | 2;
                        }
                    } else {
                        if ((flip & 2) > 0) {
                            drawX = -drawX - imgInfo[2] + 1;
                        }
                        if ((flip & 4) > 0) {
                            drawY = -drawY - imgInfo[3] + 1;
                        }
                        if ((flip & 1) > 0) {
                            int tmp = drawY;
                            drawY = -drawX - imgInfo[2] + 1;
                            drawX = tmp;
                        }
                    }
                    graphics.drawRegion(img, (int)imgInfo[0], (int)imgInfo[1], (int)imgInfo[2], (int)imgInfo[3], this.flipLut[tileFlip ^ flipResult], x + drawX, y + drawY, 0);
                    break;
                }
                case 1: {
                    byte[] colorData = (byte[])tiles[i][1];
                    short[] rectData = (short[])tiles[i][2];
                    int rectX = offsetX + rectData[2];
                    int rectY = offsetY + rectData[3];
                    if ((flip & 2) > 0) {
                        rectX = -rectX - rectData[0] + 1;
                    }
                    if ((flip & 4) > 0) {
                        rectY = -rectY - rectData[1] + 1;
                    }
                    graphics.setColor(colorData[0] & 0xFF, colorData[1] & 0xFF, colorData[2] & 0xFF);
                    graphics.fillRect(x + rectX, y + rectY, (int)rectData[0], (int)rectData[1]);
                    break;
                }
                case 2: {
                    byte[] colorData = (byte[])tiles[i][1];
                    short[] rectData = (short[])tiles[i][2];
                    int rectX = offsetX + rectData[2];
                    int rectY = offsetY + rectData[3];
                    if ((flip & 2) > 0) {
                        rectX = -rectX - rectData[0] + 1;
                    }
                    if ((flip & 4) > 0) {
                        rectY = -rectY - rectData[1] + 1;
                    }
                    graphics.setColor(colorData[0] & 0xFF, colorData[1] & 0xFF, colorData[2] & 0xFF);
                    graphics.drawRect(x + rectX, y + rectY, (int)rectData[0], (int)rectData[1]);
                    break;
                }
                case 3: {
                    byte[] textInfo = (byte[])tiles[i][1];
                    if (this.textData == null || this.textData[textInfo[0]] == null || this.textData[textInfo[0]][textInfo[1]] == null) break;
                    short[] textPos = (short[])tiles[i][2];
                    graphics.setColor(textInfo[2] & 0xFF, textInfo[3] & 0xFF, textInfo[4] & 0xFF);
                    if (textInfo[5] == 0) {
                        graphics.setFont(fontSmall);
                    } else if (textInfo[5] == 1) {
                        graphics.setFont(fontMedium);
                    } else if (textInfo[5] == 2) {
                        graphics.setFont(fontLarge);
                    }
                    if (textInfo[6] == 0) {
                        graphics.drawString(this.textData[textInfo[0]][textInfo[1]], x + offsetX + textPos[0], y + offsetY + textPos[1], 20);
                        break;
                    }
                    if (textInfo[6] == 1) {
                        graphics.drawString(this.textData[textInfo[0]][textInfo[1]], x + offsetX + textPos[0], y + offsetY + textPos[1], 17);
                        break;
                    }
                    if (textInfo[6] != 2) break;
                    graphics.drawString(this.textData[textInfo[0]][textInfo[1]], x + offsetX + textPos[0], y + offsetY + textPos[1], 24);
                    break;
                }
                case 4: {
                    break;
                }
                case 5: {
                    break;
                }
                case 6: {
                    byte[] ref = (byte[])tiles[i][1];
                    short[] refPos = (short[])tiles[i][2];
                    // 原版 (cfr_output5/oldYang/SpriteData.java:471) 这里是递归绘制
                    // ref[0] 号 action 的 ref[1] 号 tile 组；移植时被误写成 getCollisionRect(...)，
                    // 该分支什么都不画 —— 开场动画从第 8 帧起就全是空白。
                    this.drawFrame(graphics, x, y, imageArray,
                            ref[0] & 0xFF, ref[1] & 0xFF, flip,
                            offsetX + refPos[0], offsetY + refPos[1], depth + 1);
                    break;
                }
            }
            ++i;
        }
    }

    public final void advancePage() {}

    public final void draw(Graphics graphics, int x, int y, Image[] imageArray, int action, int direction, int frame, int flip) {
        if (action >= this.spriteData.length) {
            return;
        }
        Object[] sequences = (Object[])this.spriteData[action][1];
        if (direction >= sequences.length) {
            return;
        }
        Object[][] frameOffsets = (Object[][])sequences[direction];
        if (frame >= frameOffsets.length) {
            return;
        }
        int dirIndex = ((byte[])frameOffsets[frame][0])[0] & 0xFF;
        short offX = ((short[])frameOffsets[frame][1])[0];
        short offY = ((short[])frameOffsets[frame][1])[1];
        this.drawFrame(graphics, x, y, imageArray, action, dirIndex, flip, (int)offX, (int)offY);
    }
}