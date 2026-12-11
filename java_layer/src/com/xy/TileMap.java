package com.xy;

import java.io.DataInputStream;

import javax.microedition.lcdui.Image;

public final class TileMap {
    private static boolean isLoaded;
    private static byte tileWidth;
    private static byte tileHeight;
    private static int mapCols;
    private static int mapRows;
    public static int totalTilesPerRow;
    public static int scrollX;
    public static int scrollY;
    public static Image tilesetImage;
    private static int tilesPerRow;
    private static short[] fgTileIndices;
    private static short[] bgTileIndices;
    private static byte[] fgTileFlags;
    private static byte[] bgTileFlags;
    private static Image bufferImage;
    private static int viewportWidth;
    private static int viewportHeight;
    private static int viewWidth;
    private static int viewHeight;
    private static Image collisionImage;

    public static void setTilesetImage(Image image) {
        System.gc();
        tilesetImage = image;
    }

    public static void setViewport(int width, int height) {
        try {
            bufferImage = Image.createImage(tileWidth, tileWidth);
            bufferImage.getGraphics();
            viewWidth = width;
            viewHeight = height;
            viewportWidth = viewWidth + 2 * tileWidth;
            viewportHeight = viewHeight + 2 * tileWidth;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void reset() {
        mapCols = 0;
        mapRows = 0;
        tileHeight = 0;
        tileWidth = 0;
        fgTileIndices = null;
        fgTileFlags = null;
        bgTileIndices = null;
        bgTileFlags = null;
        tilesPerRow = 0;
        System.gc();
    }

    static boolean load(String resourceName, boolean unused) {
        boolean result;
        try {
            int i;
            DataInputStream dis = new DataInputStream(TileMap.class.getResourceAsStream(resourceName));
            dis.readByte();
            mapRows = dis.readShort();
            mapCols = dis.readShort();
            tileHeight = dis.readByte();
            tileWidth = dis.readByte();
            int totalTiles = mapRows * mapCols;
            totalTilesPerRow = tileHeight * mapRows;
            fgTileIndices = new short[totalTiles];
            fgTileFlags = new byte[totalTiles];
            for (i = 0; i < totalTiles; ++i) {
                TileMap.fgTileIndices[i] = dis.readShort();
            }
            dis.read(fgTileFlags);
            bgTileIndices = new short[totalTiles];
            bgTileFlags = new byte[totalTiles];
            for (i = 0; i < totalTiles; ++i) {
                TileMap.bgTileIndices[i] = dis.readShort();
            }
            dis.read(bgTileFlags);
            tilesPerRow = tilesetImage.getWidth() / tileWidth;
            dis.close();
            result = true;
            System.gc();
        } catch (Exception e) {
            result = false;
            e.printStackTrace();
        }
        return result;
    }

    public static void drawBackground(int scrollX, int scrollY) {
        if (tileWidth == 0) {
            return;
        }
        int startCol = scrollX / tileWidth;
        int endCol = startCol + viewWidth / tileWidth + 1;
        int startRow = scrollY / tileHeight;
        int endRow = startRow + viewHeight / tileHeight + 1;
        int drawY = startRow * tileHeight - scrollY;
        while (startRow <= endRow) {
            int drawX = startCol * tileWidth - scrollX;
            for (int col = startCol; col <= endCol && col < mapCols && startRow < mapRows; ++col) {
                if (col < 0) continue;
                int tileIdx = bgTileIndices[startRow * mapCols + col];
                if (tileIdx >= 0) {
                    GameCanvas.bufferGraphics.setClip(drawX, drawY, tileWidth, tileHeight);
                    GameCanvas.bufferGraphics.clipRect(drawX, drawY, tileWidth, tileHeight);
                    int tileFlag = bgTileFlags[startRow * mapCols + col];
                    int srcY = tileIdx / tilesPerRow * tileHeight;
                    int srcX = tileIdx % tilesPerRow * tileWidth;
                    if ((tileFlag & 0xF0) == 0) {
                        GameCanvas.bufferGraphics.drawImage(tilesetImage, drawX - srcX, drawY - srcY, 20);
                    } else {
                        int transform = 0;
                        switch (tileFlag & 0xF0) {
                            case 16: {
                                transform = 3;
                                srcY = tilesetImage.getHeight() - srcY - tileHeight;
                                srcX = tilesetImage.getWidth() - srcX - tileWidth;
                                break;
                            }
                            case 32: {
                                transform = 1;
                                srcY = tilesetImage.getHeight() - srcY - tileHeight;
                                break;
                            }
                            case 64: {
                                transform = 2;
                                srcX = tilesetImage.getWidth() - srcX - tileWidth;
                            }
                        }
                        int destX = drawX - srcX;
                        int destY = drawY - srcY;
                        GameCanvas.bufferGraphics.drawRegion(tilesetImage, 0, 0, tilesetImage.getWidth(), tilesetImage.getHeight(), transform, destX, destY, 20);
                    }
                }
                drawX += tileWidth;
            }
            drawY += tileHeight;
            ++startRow;
        }
    }

    static {
        isLoaded = false;
        tilesetImage = null;
        fgTileIndices = null;
        bgTileIndices = null;
        fgTileFlags = null;
        bgTileFlags = null;
        bufferImage = null;
        viewportWidth = 0;
        viewportHeight = 0;
        viewWidth = 0;
        viewHeight = 0;
        collisionImage = null;
    }
}