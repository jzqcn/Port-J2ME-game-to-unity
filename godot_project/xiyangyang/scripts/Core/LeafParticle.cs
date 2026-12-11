using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/LeafParticle.java —— 玩家受击时炸开的落叶(7a~7e.png)。
    /// 抛物线系数、随机范围、逐帧推进顺序都与原版一致。
    /// </summary>
    public sealed class LeafParticle
    {
        private readonly int _frameIndex;
        private int _x;
        private int _y;
        private readonly int _halfWidth;
        private readonly int _dropHeight;
        private readonly int _speed;
        private readonly int _quadA;
        private readonly int _quadB;
        private readonly int _quadC;
        private readonly int _direction;
        private readonly int _scale = 100;
        private readonly int[] _pos = new int[2];

        public LeafParticle(int posx, int posy)
        {
            int halfWidth = GameRenderer.RandomInt(5, 60);
            int dropHeight = GameRenderer.RandomInt(5, 60);
            int speed = GameRenderer.RandomInt(6, 12);

            _pos[0] = posx;
            _x = posx;
            _y = posy;
            _halfWidth = halfWidth;
            _dropHeight = dropHeight;
            _speed = speed;

            int midX = _x + _halfWidth / 2;
            int topY = _y - _dropHeight;
            int rightX = _x + _halfWidth;
            int startY = _y;

            _quadB = ((startY - startY) * (_x * _x - midX * midX) - (startY - topY) * (_x * _x - rightX * rightX)) * _scale
                     / ((_x - rightX) * (_x * _x - midX * midX) - (_x - midX) * (_x * _x - rightX * rightX));
            _quadA = ((startY - topY) * _scale - _quadB * (_x - midX)) / (_x * _x - midX * midX);
            _quadC = startY * _scale - _quadA * _x * _x - _quadB * _x;
            _direction = GameRenderer.RandomInt(0, 1);
            _frameIndex = GameRenderer.RandomInt(0, 3);
        }

        public void Update()
        {
            _pos[1] = (_quadA * _x * _x + _quadB * _x + _quadC) / _scale;
            _x += _speed;
            _pos[0] = _direction == 0 ? _pos[0] - _speed : _pos[0] + _speed;
        }

        public void Draw(Graphics g)
        {
            if (Level.imgBossSprite == null) return;
            int spriteWidth = Level.imgBossSprite.GetWidth();
            int spriteHeight = Level.imgBossSprite.GetHeight() / 3;
            GameRenderer.DrawImageRegion(g, Level.imgBossSprite, _pos[0], _pos[1], 0,
                (Level.frameCounter + _frameIndex) % 3 * spriteHeight, spriteWidth, spriteHeight);
        }

        public int[] GetPosition() => _pos;
    }
}
