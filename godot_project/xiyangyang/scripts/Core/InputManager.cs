using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/InputManager.java。
    /// 原版语义: keyStates[i] == 1 表示"这一帧刚按下", 2 = 按住, 3/4 = 长按重复,
    /// -1 = 刚松开, 0 = 无。游戏逻辑(Player/菜单)全部只读 keyStates[]，
    /// 所以这里保持完全一致，以后把 Player.cs / GameCanvas.cs 搬过来时判断条件不用改。
    /// 14 个键位的语义（和原版一致）:
    ///   0 上  1 下  2 左  3 右  4 确认/跳  5 返回/暂停  6 另一个确认
    ///   7..13 数字键等（作弊码、调试用）
    /// </summary>
    public sealed class InputManager
    {
        public const int KeyCount = 14;

        public readonly sbyte[] keyStates = new sbyte[KeyCount];
        private readonly sbyte[] _keyTransitions = new sbyte[KeyCount];

        private int _holdCounter;
        private int _lastKeyIndex = -1;

        public static InputManager Instance { get; } = new InputManager();

        /// <summary>把 Godot 的按键映射回原版的 14 个索引（对应 J2ME 的键位常量）。</summary>
        public static int MapKey(Key key)
        {
            switch (key)
            {
                case Key.Up:
                case Key.W:
                    return 0;
                case Key.Down:
                case Key.S:
                    return 1;
                case Key.Left:
                case Key.A:
                    return 2;
                case Key.Right:
                case Key.D:
                    return 3;
                case Key.Enter:
                case Key.Space:
                    return 4;
                case Key.Escape:
                case Key.K:
                    return 5;
                case Key.J:
                    return 6;
                case Key.Key0:
                    return 7;
                case Key.Key1:
                    return 8;
                case Key.Key2:
                    return 9;
                case Key.Key3:
                    return 10;
                case Key.Key4:
                    return 11;
                case Key.Key5:
                    return 12;
                default:
                    return -1;
            }
        }

        public void OnKeyPress(int idx)
        {
            if (idx < 0 || idx >= KeyCount) return;

            // 原版的长按重复: 同一个键再次按下且 holdCounter 已归零 -> 置 3(重复触发)
            if (_lastKeyIndex == idx && _holdCounter <= 0)
            {
                keyStates[idx] = 3;
                return;
            }

            _holdCounter = 0;
            _lastKeyIndex = idx;
            keyStates[idx] = 1;
            _keyTransitions[idx] = 0;
        }

        public void OnKeyRelease(int idx)
        {
            if (idx < 0 || idx >= KeyCount) return;

            if (keyStates[idx] == 1)
            {
                _keyTransitions[idx] = -1;
                return;
            }
            keyStates[idx] = -1;
            _keyTransitions[idx] = 0;
        }

        /// <summary>每帧调用一次（和原版一样在 updateGameState 之后调用）。</summary>
        public void Update()
        {
            ++_holdCounter;
            for (int i = 0; i < KeyCount; ++i)
            {
                if (_keyTransitions[i] == 0)
                {
                    switch (keyStates[i])
                    {
                        case -1: keyStates[i] = 0; break;
                        case 1: keyStates[i] = 2; break;
                        case 3: keyStates[i] = 4; break;
                    }
                    continue;
                }
                keyStates[i] = _keyTransitions[i];
                _keyTransitions[i] = 0;
            }
        }

        public void Reset()
        {
            _holdCounter = 0;
            _lastKeyIndex = -1;
            for (int i = 0; i < KeyCount; ++i)
            {
                keyStates[i] = 0;
                _keyTransitions[i] = 0;
            }
        }

        /// <summary>便捷判断: 这一帧刚按下（原版到处在用的 == 1）。</summary>
        public bool Pressed(int idx) => idx >= 0 && idx < KeyCount && keyStates[idx] == 1;
    }
}
