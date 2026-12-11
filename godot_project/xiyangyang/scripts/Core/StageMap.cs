using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/TileMap.java（类名改为 StageMap，避免和 Godot.TileMap 撞名）。
    /// 关卡地图: 读 stage_N.bin(背景层/前景层 tile 索引 + 翻转标志)，用 stage_N.png 当瓦片集绘制。
    /// 与 Java 版差异: 绘制入口由 GameCanvas.bufferGraphics 改成参数传入的 Graphics。
    /// </summary>
    public static class StageMap
    {
        private static sbyte _tileWidth;
        private static sbyte _tileHeight;
        private static int _mapCols;
        private static int _mapRows;

        public static int TotalTilesPerRow;   // 地图总高度（像素）
        public static int ScrollX;
        public static int ScrollY;
        public static Texture2D TilesetImage;

        private static int _tilesPerRow;
        private static short[] _fgTileIndices;
        private static short[] _bgTileIndices;
        private static sbyte[] _fgTileFlags;
        private static sbyte[] _bgTileFlags;
        private static int _viewWidth;
        private static int _viewHeight;

        public static int TileWidth => _tileWidth;
        public static int TileHeight => _tileHeight;
        public static int MapCols => _mapCols;
        public static int MapRows => _mapRows;
        public static bool IsLoaded { get; private set; }

        public static void SetTilesetImage(Texture2D image)
        {
            TilesetImage = image;
        }

        public static void SetViewport(int width, int height)
        {
            _viewWidth = width;
            _viewHeight = height;
        }

        public static void Reset()
        {
            _mapCols = 0;
            _mapRows = 0;
            _tileHeight = 0;
            _tileWidth = 0;
            _fgTileIndices = null;
            _fgTileFlags = null;
            _bgTileIndices = null;
            _bgTileFlags = null;
            _tilesPerRow = 0;
            IsLoaded = false;
        }

        /// <summary>对应原版 load(resourceName, unused)。</summary>
        public static bool Load(string resourceName)
        {
            try
            {
                string full = ResolvePath(resourceName);
                using var f = FileAccess.Open(full, FileAccess.ModeFlags.Read);
                if (f == null)
                {
                    GD.PrintErr($"[TileMap] 打不开: {full}");
                    return false;
                }
                var bytes = f.GetBuffer((long)f.GetLength());
                var r = new DatReader(bytes);

                r.ReadByteSigned();                  // 版本/保留字节
                _mapRows = r.ReadShort();
                _mapCols = r.ReadShort();
                _tileHeight = r.ReadByteSigned();
                _tileWidth = r.ReadByteSigned();

                int totalTiles = _mapRows * _mapCols;
                TotalTilesPerRow = _tileHeight * _mapRows;

                _fgTileIndices = new short[totalTiles];
                _fgTileFlags = new sbyte[totalTiles];
                for (int i = 0; i < totalTiles; ++i) _fgTileIndices[i] = r.ReadShort();
                for (int i = 0; i < totalTiles; ++i) _fgTileFlags[i] = r.ReadByteSigned();

                _bgTileIndices = new short[totalTiles];
                _bgTileFlags = new sbyte[totalTiles];
                for (int i = 0; i < totalTiles; ++i) _bgTileIndices[i] = r.ReadShort();
                for (int i = 0; i < totalTiles; ++i) _bgTileFlags[i] = r.ReadByteSigned();

                if (TilesetImage == null)
                {
                    GD.PrintErr("[TileMap] tilesetImage 为空，先调用 SetTilesetImage");
                    return false;
                }
                _tilesPerRow = TilesetImage.GetWidth() / _tileWidth;

                IsLoaded = true;
                return true;
            }
            catch (System.Exception e)
            {
                GD.PrintErr($"[TileMap] 解析失败 {resourceName}: {e}");
                return false;
            }
        }

        /// <summary>对应原版 drawBackground(scrollX, scrollY)。</summary>
        public static void DrawBackground(Graphics g, int scrollX, int scrollY)
        {
            if (_tileWidth == 0 || TilesetImage == null) return;

            int tileW = _tileWidth;
            int tileH = _tileHeight;
            int startCol = scrollX / tileW;
            int endCol = startCol + _viewWidth / tileW + 1;
            int startRow = scrollY / tileH;
            int endRow = startRow + _viewHeight / tileH + 1;
            int drawY = startRow * tileH - scrollY;

            while (startRow <= endRow)
            {
                int drawX = startCol * tileW - scrollX;
                for (int col = startCol; col <= endCol && col < _mapCols && startRow < _mapRows; ++col)
                {
                    if (col < 0) continue;
                    int idx = startRow * _mapCols + col;
                    int tileIdx = _bgTileIndices[idx];
                    if (tileIdx >= 0)
                    {
                        g.SetClip(drawX, drawY, tileW, tileH);
                        g.ClipRect(drawX, drawY, tileW, tileH);
                        int tileFlag = _bgTileFlags[idx];
                        int srcY = tileIdx / _tilesPerRow * tileH;
                        int srcX = tileIdx % _tilesPerRow * tileW;

                        if ((tileFlag & 0xF0) == 0)
                        {
                            g.DrawImage(TilesetImage, drawX - srcX, drawY - srcY, Graphics.TOP | Graphics.LEFT);
                        }
                        else
                        {
                            // 原版是"把整张瓦片图按 transform 画一遍、靠 clip 裁到这一格"。
                            // 这里改成等价的"只画这一格 + 同样变换"，避免整图旋转后被裁剪错位
                            // （之前绿色叶子被拉平、旗杆叠成一串就是这个问题）。
                            int transform = 0;
                            switch (tileFlag & 0xF0)
                            {
                                case 16: transform = Graphics.TRANS_ROT180; break;
                                case 32: transform = Graphics.TRANS_MIRROR_ROT180; break; // = 上下翻转
                                case 64: transform = Graphics.TRANS_MIRROR; break;        // = 左右翻转
                            }
                            g.DrawRegion(TilesetImage, srcX, srcY, tileW, tileH, transform,
                                drawX, drawY, Graphics.TOP | Graphics.LEFT);
                        }
                    }
                    drawX += tileW;
                }
                drawY += tileH;
                ++startRow;
            }
        }

        private static string ResolvePath(string resourceName)
        {
            if (string.IsNullOrEmpty(resourceName)) return null;
            if (resourceName.StartsWith("res://")) return resourceName;

            string name = resourceName;
            if (name.StartsWith(GameConfig.JavaResourcePath)) name = name.Substring(GameConfig.JavaResourcePath.Length);
            else if (name.StartsWith("/")) name = name.Substring(1);
            return GameConfig.ResourcePath + name;
        }
    }
}
