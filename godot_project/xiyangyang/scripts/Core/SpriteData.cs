using System;
using System.Collections.Generic;
using System.Text;
using Godot;

namespace Xiyangyang.Core
{
    /// <summary>一个 tile 定义（对应 Java 里 Object[3]: [0]=type byte[1], [1]=info byte[], [2]=coords short[]）。</summary>
    public sealed class TileDef
    {
        public sbyte Type;
        public byte[] Info;
        public short[] Coords;
    }

    /// <summary>一帧（对应 Java 里 Object[2]: [0]=byte[2]{tileIndex, delay}, [1]=short[2]{offsetX, offsetY}）。</summary>
    public struct FrameDef
    {
        public sbyte TileIndex;
        public sbyte Delay;
        public short OffsetX;
        public short OffsetY;
    }

    /// <summary>一个动作（对应 Java 的 spriteData[action]）。</summary>
    public sealed class SpriteAction
    {
        public TileDef[][] TileSets;      // [tileSetIndex(=动画帧里的 tileIndex)][tileIndex]
        public FrameDef[][] Sequences;    // 动画表: [direction][frame]
        public short[][][] GroupFrames;   // Java 的 spriteData[a][0][group][1]: [group][frameIdx][4]
        public short[][][][] Collisions;  // Java 的 spriteData[a][0][group][2]: [group][coll][rect][2]
    }

    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/SpriteData.java。
    /// 二进制格式、读取顺序、drawFrame 的翻转/偏移计算全部照搬，
    /// 只把 Image 换成 Texture2D、Graphics 换成我们的替身。
    /// </summary>
    public sealed class SpriteData
    {
        private SpriteAction[] _spriteData;
        private short[][][] _imageInfo;   // [imageIndex][rectIndex][4] = sx, sy, w, h
        private string[] _imageNames;
        private string[][] _textData;
        private Texture2D[] _images;

        // Java 构造函数里的翻转查找表（tile 翻转位 -> J2ME TRANS_*）
        private readonly byte[] _flipLut = { 0, 6, 2, 4, 1, 7, 3, 5 };

        public bool IsLoaded { get; private set; }
        public int ImageCount => _images?.Length ?? 0;
        public int ActionCount => _spriteData?.Length ?? 0;

        /// <summary>取某个动作某方向的帧序列（供 SpriteAnimator 用）。</summary>
        public FrameDef[] GetFrames(int action, int direction)
        {
            if (_spriteData == null || action < 0 || action >= _spriteData.Length) return null;
            var act = _spriteData[action];
            if (act?.Sequences == null || direction < 0 || direction >= act.Sequences.Length) return null;
            return act.Sequences[direction];
        }

        /// <summary>某个动作有多少个方向（= Java 里 sequences.length）。</summary>
        public int GetDirectionCount(int action)
        {
            if (_spriteData == null || action < 0 || action >= _spriteData.Length) return 0;
            return _spriteData[action]?.Sequences?.Length ?? 0;
        }

        // 原版 drawFrame 里 case 3 用到的三档字体；现在统一用默认字体
        private Font _fontSmall;
        private Font _fontMedium;
        private Font _fontLarge;

        public void SetFonts(Font small, Font medium, Font large)
        {
            _fontSmall = small;
            _fontMedium = medium;
            _fontLarge = large;
        }

        public void SetImage(int i, Texture2D image)
        {
            if (_images == null || i < 0 || i >= _images.Length) return;
            _images[i] = image;
        }

        public Texture2D GetImage(int i) => LoadImage(i);

        // ---------------------------------------------------------------- 读取 .dat

        /// <summary>对应原版 load(resourceName, actionIds, imageIds)。</summary>
        public bool Load(string resourceName, int[] actionIds, int[] imageIds)
        {
            IsLoaded = false;
            string full = ResolvePath(resourceName);
            if (full == null) return false;

            using var f = FileAccess.Open(full, FileAccess.ModeFlags.Read);
            if (f == null)
            {
                GD.PrintErr($"[SpriteData] 打不开: {full}");
                return false;
            }
            var bytes = f.GetBuffer((long)f.GetLength());
            var r = new DatReader(bytes);

            try
            {
                int dataCount = r.ReadByteSigned() & 0xFF;
                _spriteData = new SpriteAction[dataCount];
                int num = 0;
                int actionIndex = 0;
                while (num < dataCount)
                {
                    int sectionLength = r.ReadInt();
                    if (actionIds == null || (actionIndex < actionIds.Length && actionIds[actionIndex] == num))
                    {
                        _spriteData[num] = LoadSpriteData(r);
                        ++actionIndex;
                    }
                    else
                    {
                        r.Skip(sectionLength);
                    }
                    ++num;
                }

                int imageCount = r.ReadByteSigned() & 0xFF;
                _imageInfo = new short[imageCount][][];
                _images = new Texture2D[imageCount];
                _imageNames = new string[imageCount];
                for (int i = 0; i < imageCount; ++i)
                {
                    int rectCount = r.ReadByteSigned() & 0xFF;
                    var rects = new short[rectCount][];
                    for (int j = 0; j < rectCount; ++j)
                    {
                        rects[j] = new short[4];
                        for (int k = 0; k < 4; ++k) rects[j][k] = r.ReadShort();
                    }
                    _imageNames[i] = r.ReadUtf();
                    _imageInfo[i] = rects;
                }

                int textGroups = r.ReadByteSigned() & 0xFF;
                _textData = new string[textGroups][];
                for (int i = 0; i < textGroups; ++i)
                {
                    int n = r.ReadByteSigned() & 0xFF;
                    _textData[i] = new string[n];
                    for (int j = 0; j < n; ++j) _textData[i][j] = r.ReadUtf();
                }

                if (imageIds == null)
                {
                    for (int i = 0; i < imageCount; ++i) LoadImage(i);
                }
                else
                {
                    foreach (int id in imageIds) LoadImage(id);
                }
            }
            catch (Exception e)
            {
                GD.PrintErr($"[SpriteData] 解析失败 {full}: {e}");
                return false;
            }

            IsLoaded = true;
            return true;
        }

        private SpriteAction LoadSpriteData(DatReader r)
        {
            var action = new SpriteAction();
            int directionSets = r.ReadByteSigned() & 0xFF;
            var tileSets = new TileDef[directionSets][];
            var groupFrames = new short[directionSets][][];
            var collisionSets = new short[directionSets][][][];
            for (int d = 0; d < directionSets; ++d)
            {
                int tileCount = r.ReadByteSigned() & 0xFF;
                var tiles = new TileDef[tileCount];
                for (int t = 0; t < tileCount; ++t)
                {
                    var def = new TileDef();
                    sbyte type = r.ReadByteSigned();
                    def.Type = type;
                    switch (type)
                    {
                        case 0:
                            def.Info = new[] { r.ReadByteSignedByte(), r.ReadByteSignedByte(), r.ReadByteSignedByte() };
                            def.Coords = new[] { r.ReadShort(), r.ReadShort() };
                            break;
                        case 1:
                        case 2:
                        {
                            // Java 顺序: 2 个 short -> 3 个 byte -> 2 个 short
                            var coords = new short[4];
                            coords[0] = r.ReadShort();
                            coords[1] = r.ReadShort();
                            def.Info = new[] { r.ReadByteSignedByte(), r.ReadByteSignedByte(), r.ReadByteSignedByte() };
                            coords[2] = r.ReadShort();
                            coords[3] = r.ReadShort();
                            def.Coords = coords;
                            break;
                        }
                        case 3:
                            def.Coords = new[] { r.ReadShort(), r.ReadShort() };
                            def.Info = new[]
                            {
                                r.ReadByteSignedByte(), r.ReadByteSignedByte(), r.ReadByteSignedByte(),
                                r.ReadByteSignedByte(), r.ReadByteSignedByte(), r.ReadByteSignedByte(),
                                r.ReadByteSignedByte(),
                            };
                            def.Coords[0] = r.ReadShort();
                            def.Coords[1] = r.ReadShort();
                            break;
                        case 4:
                            def.Coords = new[] { r.ReadShort(), r.ReadShort(), r.ReadShort(), r.ReadShort() };
                            break;
                        case 5:
                            def.Coords = new[] { r.ReadShort(), r.ReadShort() };
                            break;
                        case 6:
                            def.Info = new[] { r.ReadByteSignedByte(), r.ReadByteSignedByte() };
                            def.Coords = new[] { r.ReadShort(), r.ReadShort() };
                            break;
                    }
                    tiles[t] = def;
                }
                tileSets[d] = tiles;

                // 每个 tile 组后面还跟一份"组内帧表"(原版 getCollisionRect 就是从这里取矩形)和碰撞组
                int seqCount = r.ReadByteSigned() & 0xFF;
                var framesOfGroup = new short[seqCount][];
                for (int s = 0; s < seqCount; ++s)
                {
                    int frames = r.ReadByteSigned() & 0xFF;
                    // Java 里这层是 Object[frameCount] 的 short[4]，直接按同样的维度存
                    var groupFrameData = new short[frames * 4];
                    for (int fr = 0; fr < frames; ++fr)
                    {
                        groupFrameData[fr * 4 + 0] = r.ReadShort();
                        groupFrameData[fr * 4 + 1] = r.ReadShort();
                        groupFrameData[fr * 4 + 2] = r.ReadShort();
                        groupFrameData[fr * 4 + 3] = r.ReadShort();
                    }
                    framesOfGroup[s] = groupFrameData;
                }
                groupFrames[d] = framesOfGroup;

                int collCount = r.ReadByteSigned() & 0xFF;
                var colls = new short[collCount][][];
                for (int c = 0; c < collCount; ++c)
                {
                    int n = r.ReadByteSigned() & 0xFF;
                    colls[c] = new short[n][];
                    for (int i = 0; i < n; ++i)
                    {
                        colls[c][i] = new[] { r.ReadShort(), r.ReadShort() };
                    }
                }
                collisionSets[d] = colls;
            }

            // 所有 tile 组读完后，才是真正的"动画表"：每个方向一条帧序列
            int animCount = r.ReadByteSigned() & 0xFF;
            var sequences = new FrameDef[animCount][];
            for (int a = 0; a < animCount; ++a)
            {
                int frameCount = r.ReadByteSigned() & 0xFF;
                sequences[a] = new FrameDef[frameCount];
                for (int f = 0; f < frameCount; ++f)
                {
                    sequences[a][f] = new FrameDef
                    {
                        TileIndex = r.ReadByteSigned(),
                        Delay = r.ReadByteSigned(),
                        OffsetX = r.ReadShort(),
                        OffsetY = r.ReadShort(),
                    };
                }
            }

            action.TileSets = tileSets;
            action.Collisions = collisionSets;
            action.Sequences = sequences;
            // 关键：组内帧表必须挂回 action，否则 getCollisionRect 永远取不到矩形
            // （之前漏了这一步，导致 BOSS 的碰撞判定恒为 -1、踩不死）
            action.GroupFrames = groupFrames;
            return action;
        }

        // ---------------------------------------------------------------- 图片

        public Texture2D LoadImage(int id)
        {
            if (_images == null || id < 0 || id >= _images.Length) return null;
            if (_images[id] != null) return _images[id];
            var tex = ResolveImageTexture(_imageNames != null ? _imageNames[id] : null);
            _images[id] = tex;
            return tex;
        }

        /// <summary>
        /// .dat 里存的是 "/open_0.png" 这种路径，而工程里的文件叫 "open0.png"，
        /// 所以按"原名 → 去掉数字前下划线 → 小写"依次尝试。
        /// </summary>
        private static Texture2D ResolveImageTexture(string datPath)
        {
            if (string.IsNullOrEmpty(datPath)) return null;
            string name = datPath.Replace('\\', '/');
            int slash = name.LastIndexOf('/');
            if (slash >= 0) name = name.Substring(slash + 1);

            var candidates = new List<string> { name };
            var sb = new StringBuilder();
            for (int i = 0; i < name.Length; ++i)
            {
                if (name[i] == '_' && i + 1 < name.Length && char.IsDigit(name[i + 1])) continue;
                sb.Append(name[i]);
            }
            candidates.Add(sb.ToString());

            // 形如 "/zone_0.png" 的资源实际文件名是 "zone.png"：去掉结尾的 "_数字"
            int dot = name.LastIndexOf('.');
            string baseName = dot > 0 ? name.Substring(0, dot) : name;
            string ext = dot > 0 ? name.Substring(dot) : "";
            var noTail = new StringBuilder();
            int cut = baseName.Length;
            while (cut > 0 && char.IsDigit(baseName[cut - 1])) --cut;
            if (cut > 0 && cut < baseName.Length && baseName[cut - 1] == '_')
            {
                noTail.Append(baseName.Substring(0, cut - 1)).Append(ext);
                candidates.Add(noTail.ToString());
            }

            candidates.Add(name.ToLowerInvariant());
            candidates.Add(sb.ToString().ToLowerInvariant());
            if (noTail.Length > 0) candidates.Add(noTail.ToString().ToLowerInvariant());

            foreach (var c in candidates)
            {
                string full = GameConfig.ResourcePath + c;
                if (ResourceLoader.Exists(full)) return GD.Load<Texture2D>(full);
            }
            GD.PrintErr($"[SpriteData] 找不到贴图: {datPath}");
            return null;
        }

        // ---------------------------------------------------------------- 绘制

        /// <summary>对应原版 draw(graphics, x, y, images, action, direction, frame, flip)。</summary>
        public void Draw(Graphics g, int x, int y, Texture2D[] imageArray, int action, int direction, int frame, int flip)
        {
            if (_spriteData == null || action < 0 || action >= _spriteData.Length) return;
            var act = _spriteData[action];
            if (act?.Sequences == null || direction < 0 || direction >= act.Sequences.Length) return;
            var frames = act.Sequences[direction];
            if (frames == null || frame < 0 || frame >= frames.Length) return;

            int tileSetIndex = frames[frame].TileIndex & 0xFF;
            int offX = frames[frame].OffsetX;
            int offY = frames[frame].OffsetY;
            DrawFrame(g, x, y, imageArray, action, tileSetIndex, flip, offX, offY);
        }

        private void DrawFrame(Graphics g, int x, int y, Texture2D[] imageArray, int action, int tileSetIndex,
            int flip, int offsetX, int offsetY)
        {
            DrawFrame(g, x, y, imageArray, action, tileSetIndex, flip, offsetX, offsetY, 0);
        }

        // type 6 的 tile 会引用同一份 .dat 里另一个 action / tile 组，必须递归绘制。
        // depth 防止 .dat 里出现互相引用时无限递归（与 java_layer 的修复保持一致）。
        private void DrawFrame(Graphics g, int x, int y, Texture2D[] imageArray, int action, int tileSetIndex,
            int flip, int offsetX, int offsetY, int depth)
        {
            if (depth > 4 || _spriteData == null || action < 0 || action >= _spriteData.Length) return;
            var act = _spriteData[action];
            if (act?.TileSets == null || tileSetIndex < 0 || tileSetIndex >= act.TileSets.Length) return;
            var tiles = act.TileSets[tileSetIndex];
            if (tiles == null) return;

            for (int i = 0; i < tiles.Length; ++i)
            {
                var tile = tiles[i];
                switch (tile.Type)
                {
                    case 0:
                    {
                        int flipResult = flip;
                        int imgIdx = tile.Info[0] & 0xFF;
                        var img = imageArray != null && imageArray.Length > imgIdx && imageArray[imgIdx] != null
                            ? imageArray[imgIdx]
                            : LoadImage(imgIdx);
                        if (img == null) break;
                        int subIdx = tile.Info[1] & 0xFF;
                        var rects = _imageInfo[imgIdx];
                        if (rects == null || subIdx >= rects.Length) break;
                        var imgInfo = rects[subIdx];
                        int tileFlip = tile.Info[2];
                        int drawX = offsetX + tile.Coords[0];
                        int drawY = offsetY + tile.Coords[1];

                        if ((tileFlip & 1) > 0)
                        {
                            if ((flip & 2) > 0 && (flip & 4) > 0)
                            {
                                drawX = -drawX - imgInfo[3] + 1;
                                drawY = -drawY - imgInfo[2] + 1;
                            }
                            else if ((flip & 2) > 0)
                            {
                                drawX = -drawX - imgInfo[3] + 1;
                                flipResult = (flip & ~2) | 4;
                            }
                            else if ((flip & 4) > 0)
                            {
                                drawY = -drawY - imgInfo[2] + 1;
                                flipResult = (flip & ~4) | 2;
                            }
                        }
                        else
                        {
                            if ((flip & 2) > 0) drawX = -drawX - imgInfo[2] + 1;
                            if ((flip & 4) > 0) drawY = -drawY - imgInfo[3] + 1;
                            if ((flip & 1) > 0)
                            {
                                int tmp = drawY;
                                drawY = -drawX - imgInfo[2] + 1;
                                drawX = tmp;
                            }
                        }

                        int transform = _flipLut[tileFlip ^ flipResult];
                        g.DrawRegion(img, imgInfo[0], imgInfo[1], imgInfo[2], imgInfo[3], transform,
                            x + drawX, y + drawY, Graphics.TOP | Graphics.LEFT);
                        break;
                    }
                    case 1:
                    {
                        var colorData = tile.Info;
                        var rectData = tile.Coords;
                        int rectX = offsetX + rectData[2];
                        int rectY = offsetY + rectData[3];
                        if ((flip & 2) > 0) rectX = -rectX - rectData[0] + 1;
                        if ((flip & 4) > 0) rectY = -rectY - rectData[1] + 1;
                        g.SetColor(Color.Color8((byte)colorData[0], (byte)colorData[1], (byte)colorData[2]));
                        g.FillRect(x + rectX, y + rectY, rectData[0], rectData[1]);
                        break;
                    }
                    case 2:
                    {
                        // 空心矩形：M1 阶段先只画边（原版 graphics.drawRect）
                        var colorData = tile.Info;
                        var rectData = tile.Coords;
                        int rectX = offsetX + rectData[2];
                        int rectY = offsetY + rectData[3];
                        if ((flip & 2) > 0) rectX = -rectX - rectData[0] + 1;
                        if ((flip & 4) > 0) rectY = -rectY - rectData[1] + 1;
                        g.SetColor(Color.Color8((byte)colorData[0], (byte)colorData[1], (byte)colorData[2]));
                        g.DrawLine(x + rectX, y + rectY, x + rectX + rectData[0], y + rectY);
                        g.DrawLine(x + rectX, y + rectY + rectData[1], x + rectX + rectData[0], y + rectY + rectData[1]);
                        g.DrawLine(x + rectX, y + rectY, x + rectX, y + rectY + rectData[1]);
                        g.DrawLine(x + rectX + rectData[0], y + rectY, x + rectX + rectData[0], y + rectY + rectData[1]);
                        break;
                    }
                    case 3:
                    {
                        var textInfo = tile.Info;
                        if (_textData == null || textInfo[0] >= _textData.Length) break;
                        var group = _textData[textInfo[0]];
                        if (group == null || textInfo[1] >= group.Length) break;
                        var pos = tile.Coords;
                        g.SetColor(Color.Color8((byte)textInfo[2], (byte)textInfo[3], (byte)textInfo[4]));
                        var font = textInfo[5] == 0 ? _fontSmall : textInfo[5] == 1 ? _fontMedium : _fontLarge;
                        if (font != null) g.SetFont(font);
                        int anchor = textInfo[6] == 0 ? (Graphics.TOP | Graphics.LEFT)
                            : textInfo[6] == 1 ? (Graphics.TOP | Graphics.HCENTER) : (Graphics.TOP | Graphics.RIGHT);
                        g.DrawString(group[textInfo[1]], x + offsetX + pos[0], y + offsetY + pos[1], anchor);
                        break;
                    }
                    case 4:
                    case 5:
                        break;
                    case 6:
                    {
                        // 原版 Decompile/cfr_output5/oldYang/SpriteData.java:471 是递归调用 drawFrame，
                        // 之前被误当成"碰撞体引用"直接跳过 —— open.dat 从第 8 帧起全是这种引用 tile，
                        // 结果开场动画只剩 open0.png（灰太狼飞向天空），后面 21 帧全空白。
                        // info[0]=被引用的 action，info[1]=被引用的 tile 组，coords=坐标偏移。
                        var info = tile.Info;
                        var pos = tile.Coords;
                        if (info == null || info.Length < 2 || pos == null || pos.Length < 2) break;
                        DrawFrame(g, x, y, imageArray,
                            info[0] & 0xFF, info[1] & 0xFF, flip,
                            offsetX + pos[0], offsetY + pos[1], depth + 1);
                        break;
                    }
                }
            }
        }

        /// <summary>
        /// 对应原版 getCollisionRect：取某个 tile 组里第 frameIdx 帧自带的碰撞矩形
        /// （Java 版把每帧的 short[4] 当成 {x, y, w, h} 使用）。
        /// </summary>
        public short[] GetCollisionRect(int action, int direction, int frameIdx, int rectIdx, int offsetX, int offsetY,
            int flip, int flipX, int flipY)
        {
            if (_spriteData == null || action < 0 || action >= _spriteData.Length) return null;
            var act = _spriteData[action];
            if (act?.GroupFrames == null || direction < 0 || direction >= act.GroupFrames.Length) return null;
            var frames = act.GroupFrames[direction];
            if (frames == null || frameIdx < 0 || frameIdx >= frames.Length) return null;

            var f = frames[frameIdx];
            if (f == null || f.Length < 4) return null;

            int w = f[2];
            int h = f[3];
            int rectX = flipX + f[0];
            int rectY = flipY + f[1];
            if ((flip & 2) > 0) rectX = -rectX - w + 1;
            if ((flip & 4) > 0) rectY = -rectY - h + 1;
            return new[]
            {
                (short)(rectX + offsetX), (short)(rectY + offsetY), (short)w, (short)h,
            };
        }

        public void AdvancePage()
        {
            // 原版是空实现（.dat 分页资源在 J2ME 上按页加载，PC/移动端内存够用，无需处理）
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

    /// <summary>
    /// Java DataInputStream 的等价读取器（大端 + modified UTF-8）。
    /// </summary>
    public sealed class DatReader
    {
        private readonly byte[] _buf;
        private int _pos;

        public DatReader(byte[] buf)
        {
            _buf = buf;
            _pos = 0;
        }

        public int Position => _pos;

        public void Skip(int n) => _pos += n;

        public byte ReadByteSignedByte() => (byte)ReadByteSigned();

        public sbyte ReadByteSigned()
        {
            return (sbyte)_buf[_pos++];
        }

        public short ReadShort()
        {
            int v = (_buf[_pos] << 8) | _buf[_pos + 1];
            _pos += 2;
            return (short)v;
        }

        public int ReadInt()
        {
            int v = (_buf[_pos] << 24) | (_buf[_pos + 1] << 16) | (_buf[_pos + 2] << 8) | _buf[_pos + 3];
            _pos += 4;
            return v;
        }

        /// <summary>Java 的 writeUTF/readUTF：2 字节长度 + modified UTF-8。</summary>
        public string ReadUtf()
        {
            int len = (ushort)ReadShort();
            int end = _pos + len;
            var sb = new StringBuilder(len);
            while (_pos < end)
            {
                int c = _buf[_pos++] & 0xFF;
                if (c < 0x80) sb.Append((char)c);
                else if ((c & 0xE0) == 0xC0)
                {
                    int c2 = _buf[_pos++] & 0xFF;
                    sb.Append((char)(((c & 0x1F) << 6) | (c2 & 0x3F)));
                }
                else if ((c & 0xF0) == 0xE0)
                {
                    int c2 = _buf[_pos++] & 0xFF;
                    int c3 = _buf[_pos++] & 0xFF;
                    sb.Append((char)(((c & 0x0F) << 12) | ((c2 & 0x3F) << 6) | (c3 & 0x3F)));
                }
                else
                {
                    // 不应出现（Java 的 UTF 不用 4 字节序列）
                    _pos++;
                }
            }
            return sb.ToString();
        }
    }
}
