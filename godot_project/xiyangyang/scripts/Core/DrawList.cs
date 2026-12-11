using System.Collections.Generic;
using Godot;

namespace Xiyangyang.Core
{
    public enum DrawKind
    {
        Rect = 0,
        Texture = 1,
        Text = 2,
        Polygon = 3,
        Line = 4,
    }

    /// <summary>一条绘制指令（等价于原版往 bufferGraphics 上画一笔）。</summary>
    public sealed class DrawCmd
    {
        public DrawKind Kind;
        public Rect2 Dst;          // 目标矩形（屏幕坐标）
        public Rect2 Src;          // 源矩形（贴图坐标，仅 Texture 用）
        public Texture2D Tex;
        public Color Color;
        public string Text;
        public int FontSize = 16;
        public int Rot;            // 0/90/180/270，J2ME TRANS_* 换算来的旋转角
        public bool MirrorX;       // 水平镜像
        public Vector2[] Points;   // 多边形顶点
        public Vector2 From;       // 线段起点
        public Vector2 To;         // 线段终点
        public float Width = 1.0f;
    }

    /// <summary>
    /// 绘制指令缓冲。逻辑层只往这里写，Game.cs 的 _Draw() 一次性提交给 Godot。
    /// 这正是原版 GameCanvas.bufferGraphics 的角色：先画到离屏缓冲，再整体刷到屏幕。
    /// </summary>
    public sealed class DrawList
    {
        public readonly List<DrawCmd> Cmds = new List<DrawCmd>(4096);

        public void Clear() => Cmds.Clear();

        public void Rect(Rect2 dst, Color color)
        {
            Cmds.Add(new DrawCmd { Kind = DrawKind.Rect, Dst = dst, Color = color });
        }

        public void Texture(Texture2D tex, Rect2 dst, Rect2 src, Color color, int rot = 0, bool mirrorX = false)
        {
            Cmds.Add(new DrawCmd
            {
                Kind = DrawKind.Texture,
                Tex = tex,
                Dst = dst,
                Src = src,
                Color = color,
                Rot = rot,
                MirrorX = mirrorX,
            });
        }

        public void Text(string text, Vector2 pos, int fontSize, Color color)
        {
            Cmds.Add(new DrawCmd
            {
                Kind = DrawKind.Text,
                Text = text,
                Dst = new Rect2(pos, Vector2.Zero),
                FontSize = fontSize,
                Color = color,
            });
        }

        public void Polygon(Vector2[] points, Color color)
        {
            Cmds.Add(new DrawCmd { Kind = DrawKind.Polygon, Points = points, Color = color });
        }

        public void Line(Vector2 from, Vector2 to, Color color, float width = 1.0f)
        {
            Cmds.Add(new DrawCmd
            {
                Kind = DrawKind.Line,
                From = from,
                To = to,
                Color = color,
                Width = width,
            });
        }

        /// <summary>把全部指令提交给 Godot（只能在 CanvasItem 的 _Draw 里调用）。</summary>
        public void Flush(CanvasItem ci, Font font)
        {
            for (int i = 0; i < Cmds.Count; ++i)
            {
                var c = Cmds[i];
                switch (c.Kind)
                {
                    case DrawKind.Rect:
                        if (c.Dst.Size.X > 0 && c.Dst.Size.Y > 0)
                        {
                            ci.DrawRect(c.Dst, c.Color);
                        }
                        break;

                    case DrawKind.Texture:
                        if (c.Tex == null) break;
                        if (c.Rot == 0 && !c.MirrorX)
                        {
                            // 快速路径：不翻转不旋转，直接按整数坐标画，保证像素对齐
                            ci.DrawTextureRectRegion(c.Tex, c.Dst, c.Src, c.Color);
                        }
                        else
                        {
                            var center = c.Dst.Position + c.Dst.Size * 0.5f;
                            ci.DrawSetTransform(center, Mathf.DegToRad(c.Rot),
                                new Vector2(c.MirrorX ? -1.0f : 1.0f, 1.0f));
                            var local = new Rect2(-c.Src.Size * 0.5f, c.Src.Size);
                            ci.DrawTextureRectRegion(c.Tex, local, c.Src, c.Color);
                            ci.DrawSetTransform(Vector2.Zero, 0, Vector2.One);
                        }
                        break;

                    case DrawKind.Text:
                        if (font == null || string.IsNullOrEmpty(c.Text)) break;
                        ci.DrawString(font, c.Dst.Position, c.Text, HorizontalAlignment.Left, -1,
                            c.FontSize, c.Color);
                        break;

                    case DrawKind.Polygon:
                        if (c.Points != null && c.Points.Length >= 3)
                        {
                            ci.DrawColoredPolygon(c.Points, c.Color);
                        }
                        break;

                    case DrawKind.Line:
                        ci.DrawLine(c.From, c.To, c.Color, c.Width);
                        break;
                }
            }
        }
    }
}
