using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/SpriteAnimator.java。
    ///
    /// 重要语义（和 Java 版完全一致，很多移植 bug 都出在误解这三条）：
    ///  - state[0]=action, [1]=direction, [2]=frame, [3]=?, [4]=tickCounter,
    ///    [5]=flip, [6]=paused, [7]=finished, [8]=isLooping, [9]=hidden
    ///  - SetNoLoop(true) = 只播一次；false = 循环（注意和原版 a(boolean) 相反）
    ///  - ResetFrame() 内部会调用 SetNoLoop(false)，即"重新打开循环"，
    ///    所以要播一次时必须先 ResetFrame/SetDirection/SetAction，最后再 SetNoLoop(true)。
    /// </summary>
    public sealed class SpriteAnimator
    {
        private readonly int[] _state = new int[12];   // [0]action [1]dir [2]frame [3] [4]tick [5]flip [6]paused [7]finished [8]loop [9]hidden
        private readonly SpriteData _spriteData;
        private Texture2D[] _images;

        public SpriteAnimator(SpriteData data)
        {
            _spriteData = data;
        }

        public int GetAction() => _state[0];
        public int GetDirection() => _state[1];
        public int GetFrame() => _state[2];
        public bool IsFinished() => _state[7] != 0;

        public void SetAction(int action)
        {
            _state[0] = action;
            SetDirection(0);
        }

        public void SetDirection(int direction)
        {
            _state[1] = direction;
            ResetFrame(0);
        }

        public void ResetFrame(int frame)
        {
            _state[2] = frame;
            _state[4] = 0;
            _state[7] = 0;
            _state[6] = 0;
            _state[9] = 0;
            SetNoLoop(false);   // 注意：这里会重新打开循环，和 Java 版一致
        }

        /// <summary>true = 只播一次（播完停在最后一帧并置 finished）。</summary>
        public void SetNoLoop(bool noLoop)
        {
            _state[8] = noLoop ? 0 : 1;
        }

        public void SetPaused(bool paused)
        {
            _state[6] = paused ? 1 : 0;
        }

        public void SetVisible(bool visible)
        {
            _state[9] = visible ? 0 : 1;
        }

        public void SetFlip(int flip)
        {
            _state[5] = flip;
        }

        public void SetImages(Texture2D[] images)
        {
            _images = images;
        }

        public void Tick()
        {
            int action = _state[0];
            int direction = _state[1];
            int frame = _state[2];
            int tickCounter = _state[4];
            int isPaused = _state[6];
            int isFinished = _state[7];
            int isLooping = _state[8];

            if (_spriteData == null || action >= _spriteData.ActionCount) return;
            var frames = _spriteData.GetFrames(action, direction);
            if (frames == null || direction >= _spriteData.GetDirectionCount(action)) return;
            if (frame >= frames.Length) return;
            if (isPaused != 0 || isFinished != 0) return;

            int frameDelay = frames[frame].Delay & 0xFF;
            if (tickCounter >= frameDelay)
            {
                _state[4] = 0;
                if (frame >= frames.Length - 1)
                {
                    _state[2] = 0;
                    if (isLooping == 1) return;

                    _state[2] = frames.Length - 1;
                    _state[4] = frames[frames.Length - 1].Delay & 0xFF;
                    _state[7] = 1;
                    return;
                }
                _state[2] = frame + 1;
                return;
            }
            _state[4] = tickCounter + 1;
        }

        public void Draw(Graphics g, int x, int y)
        {
            if (_state[9] != 0 || _spriteData == null) return;
            _spriteData.Draw(g, x, y, _images, _state[0], _state[1], _state[2], _state[5]);
        }

        // 旧命名兼容（Java 移植过来的调用点会用到）
        public void OnHit(int direction) => SetDirection(direction);
        public void Reset(bool loop) => SetNoLoop(!loop);
    }
}
