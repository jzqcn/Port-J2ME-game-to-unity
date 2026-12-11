using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 与 java_layer/src/com/xy/GameConfig.java 对应的数据表。
    /// 数组内容逐字取自 Java 版（顺序/数值不能改，动画帧全靠它们定位）。
    /// </summary>
    public static class GameConfig
    {
        public const int ScreenWidth = 360;
        public const int ScreenHeight = 640;

        public const string ResourcePath = "res://assets/game_resource/";
        public const string JavaResourcePath = "/games/yang/game_resource/";

        // 弹射物尺寸 [type][0]=width [1]=height
        public static readonly short[][] ProjectileSizes =
        {
            new short[] { 68, 43 }, new short[] { 68, 26 }, new short[] { 68, 26 }, new short[] { 68, 26 },
            new short[] { 99, 30 }, new short[] { 104, 28 }, new short[] { 45, 60 }, new short[] { 31, 30 },
            new short[] { 43, 115 }, new short[] { 41, 41 }, new short[] { 61, 57 }, new short[] { 61, 52 },
            new short[] { 42, 39 }, new short[] { 87, 56 }, new short[] { 39, 78 }, new short[] { 47, 55 },
            new short[] { 44, 71 }, new short[] { 88, 60 }, new short[] { 41, 36 },
        };

        public static readonly short[] LevelStartFrames = { 0, 59, 90, 111, 143, 202 };

        /// <summary>音效/音乐文件（和 Java GameConfig.soundFiles 完全一致，下标即 soundId）。</summary>
        public static readonly string[] SoundFiles =
        {
            "0.mid", "1.mid", "2.mid", "3.mid", "4.mid", "5.mid", "6.mid", "7.mid",
            "boss0.mid", "boss1.mid", "end.mid", "missioncomplete.mid", "missionstart.mid",
            "op.mid", "story.mid", "g/sound.mid",
            "laugh0.wav", "laugh1.wav", "laugh2.wav", "laugh3.wav",
            "light.mid", "die.mid",
        };
        // 木质对话框九宫格（p14.png 282x75 里的 8 个切片）
        public static readonly short[][] SpriteFrames =
        {
            new short[] { 0, 0, 32, 53 }, new short[] { 184, 0, 32, 53 },
            new short[] { 0, 54, 32, 21 }, new short[] { 184, 54, 32, 21 },
            new short[] { 33, 0, 150, 53 }, new short[] { 33, 54, 150, 21 },
            new short[] { 217, 0, 32, 75 }, new short[] { 250, 0, 32, 75 },
        };        public static readonly byte[] AnimFrameIndices = { 0, 26, 51 };
        public static readonly byte[] BossFrameIndices = { 0, 78 };
        public static readonly byte[] EffectFrameIndices = { 0, 17, 37, 67 };

        public static byte[] ItemFlags = new byte[5];
        public static readonly int[] LevelScores = new int[16];

        // 关卡解锁标志：0=未解锁 1=通关 2=通关且勋章≥50 -1=不存在（用 sbyte 才能表示 -1）
        public static readonly sbyte[] LevelUnlockFlags = new sbyte[16];
        // 已通关标志（0=没通 1=通过）。LevelUnlockFlags 只表示"能不能进"，
        // 要大关选择据此判断"第一小关过了就进第二小关"。
        public static readonly byte[] ClearedFlags = new byte[16];
        public static readonly byte[] DifficultyFlags = new byte[1];
        // 角色教程解锁标志：=1 表示该角色可选。按用户要求不再设解锁门槛，
        // 一进入游戏（含首次安装、老存档、重置后）4 个角色全部可选。
        public static readonly byte[] TutorialFlags = new byte[] { 1, 1, 1, 1 };

        /// <summary>角色动画帧 [角色][状态(朝向*9 + 帧)][sx, sy, w, h]（4 个角色 × 18 帧）。</summary>
        public static readonly short[][][] PlayerAnimFrames =
        {
            new short[][]
            {
                new short[] { 0, 0, 42, 54 }, new short[] { 42, 0, 43, 53 }, new short[] { 87, 0, 40, 49 },
                new short[] { 0, 54, 48, 43 }, new short[] { 50, 53, 51, 56 }, new short[] { 102, 49, 42, 41 },
                new short[] { 0, 97, 46, 49 }, new short[] { 58, 109, 44, 41 }, new short[] { 102, 90, 42, 43 },
                new short[] { 246, 0, 42, 54 }, new short[] { 203, 0, 43, 53 }, new short[] { 161, 0, 40, 49 },
                new short[] { 240, 54, 48, 43 }, new short[] { 187, 53, 51, 56 }, new short[] { 144, 49, 42, 41 },
                new short[] { 242, 97, 46, 51 }, new short[] { 186, 109, 44, 41 }, new short[] { 144, 90, 42, 44 },
            },
            new short[][]
            {
                new short[] { 0, 0, 41, 53 }, new short[] { 42, 0, 42, 54 }, new short[] { 84, 0, 41, 51 },
                new short[] { 0, 55, 46, 43 }, new short[] { 47, 55, 40, 53 }, new short[] { 89, 54, 41, 39 },
                new short[] { 0, 99, 46, 53 }, new short[] { 47, 109, 43, 40 }, new short[] { 90, 94, 41, 43 },
                new short[] { 221, 0, 43, 53 }, new short[] { 178, 0, 42, 54 }, new short[] { 137, 0, 41, 51 },
                new short[] { 216, 55, 46, 43 }, new short[] { 175, 55, 40, 53 }, new short[] { 132, 54, 41, 39 },
                new short[] { 216, 99, 46, 53 }, new short[] { 172, 109, 43, 40 }, new short[] { 131, 94, 41, 43 },
            },
            new short[][]
            {
                new short[] { 0, 0, 41, 51 }, new short[] { 42, 0, 40, 51 }, new short[] { 84, 0, 39, 51 },
                new short[] { 0, 52, 45, 40 }, new short[] { 46, 52, 50, 46 }, new short[] { 97, 52, 41, 40 },
                new short[] { 0, 92, 46, 55 }, new short[] { 46, 99, 43, 40 }, new short[] { 89, 93, 42, 43 },
                new short[] { 235, 0, 41, 51 }, new short[] { 194, 0, 40, 51 }, new short[] { 153, 0, 39, 51 },
                new short[] { 231, 52, 45, 40 }, new short[] { 180, 52, 50, 46 }, new short[] { 138, 52, 41, 40 },
                new short[] { 230, 92, 46, 54 }, new short[] { 187, 99, 43, 40 }, new short[] { 145, 93, 42, 43 },
            },
            new short[][]
            {
                new short[] { 0, 0, 52, 63 }, new short[] { 53, 0, 54, 65 }, new short[] { 108, 0, 54, 63 },
                new short[] { 0, 63, 47, 54 }, new short[] { 57, 65, 52, 56 }, new short[] { 110, 63, 53, 54 },
                new short[] { 0, 117, 56, 56 }, new short[] { 58, 123, 54, 53 }, new short[] { 115, 119, 53, 54 },
                new short[] { 284, 0, 52, 63 }, new short[] { 229, 0, 54, 65 }, new short[] { 174, 0, 54, 63 },
                new short[] { 289, 63, 52, 54 }, new short[] { 227, 65, 52, 56 }, new short[] { 173, 63, 53, 54 },
                new short[] { 280, 117, 56, 56 }, new short[] { 224, 123, 54, 53 }, new short[] { 168, 119, 53, 54 },
            },
        };

        public static Texture2D LoadPng(string name)
        {
            var path = ResourcePath + name + ".png";
            if (!ResourceLoader.Exists(path))
            {
                GD.PushWarning($"[GameConfig] 缺少贴图: {path}");
                return null;
            }
            return GD.Load<Texture2D>(path);
        }
    }
}
