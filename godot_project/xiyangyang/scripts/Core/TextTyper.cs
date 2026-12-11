namespace Xiyangyang.Core
{
    /// <summary>
    /// 打字机：1:1 移植 java_layer/src/com/xy/TextTyper.java，用于剧情过场逐字显示。
    ///
    /// 唯一差异：Java 把推进字符的逻辑写在 draw() 里（每帧重绘时推进）；
    /// Godot 的 _Draw() 与 60ms 逻辑帧不同步，所以拆成 Tick()（逻辑帧调用）+ Draw()（只绘制）。
    /// typeSpeed 默认 2，避免 tickCounter % 0 除零。
    /// </summary>
    public sealed class TextTyper
    {
        private readonly int _posX;
        private readonly int _posY;
        private readonly int _maxWidth;       // 第 4 个参数是「行宽」而不是字号，别再当成 font size
        private readonly string[] _pages;

        private int _tickCounter;
        private int _charIndex;
        private int _lineHeight = 22;
        private int _typeSpeed = 2;
        private string _currentText = "";

        public int PageIndex;

        public TextTyper(string[] pages, int x, int y, int maxWidth)
        {
            _pages = pages;
            _posX = x;
            _posY = y;
            _maxWidth = maxWidth;
        }

        public void SetLineHeight(int height) => _lineHeight = height > 0 ? height : 22;
        public void SetTypeSpeed(int speed) => _typeSpeed = speed > 0 ? speed : 2;

        /// <summary>每个逻辑帧调用一次：逐字推进。</summary>
        public void Tick()
        {
            ++_tickCounter;
            if (_tickCounter % _typeSpeed != 0) return;
            ++_charIndex;
            int len = _pages[PageIndex].Length;
            if (_charIndex > len) _charIndex = len;
            _currentText = _pages[PageIndex].Substring(0, _charIndex);
        }

        public void Draw(Graphics g)
        {
            g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
            string[] lines = GameRenderer.ReflowText(_currentText, _maxWidth);
            for (int i = 0; i < lines.Length; ++i)
            {
                // 原版色值：字 7364673、描边白；锚点 20 = TOP|LEFT
                GameRenderer.DrawTextWithShadow(g, lines[i], _posX, _posY + i * _lineHeight,
                    7364673, 0xFFFFFF, Graphics.TOP | Graphics.LEFT);
            }
        }

        /// <summary>确认键：先补完本页，再翻页；已是最后一页时返回 true 表示过场结束。</summary>
        public bool AdvancePage()
        {
            int len = _pages[PageIndex].Length;
            if (_charIndex < len)
            {
                _charIndex = len;
                _currentText = _pages[PageIndex];
            }
            else if (PageIndex < _pages.Length - 1)
            {
                _charIndex = 0;
                _currentText = "";
                ++PageIndex;
            }
            else
            {
                return true;
            }
            return false;
        }

        public bool IsPageComplete => _charIndex >= _pages[PageIndex].Length;
    }
}
