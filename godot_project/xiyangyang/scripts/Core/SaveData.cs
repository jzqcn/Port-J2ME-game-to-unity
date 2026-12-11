using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 存档：对应 Java 的 SaveManager(RecordStore)。
    /// 移动端存档放在 user:// 下，格式是 JSON，字段名和 Java 里 RecordStore 的 record id 一一对应。
    /// </summary>
    public static class SaveData
    {
        private const string Path = "user://save.json";

        public static void Load()
        {
            if (!FileAccess.FileExists(Path))
            {
                InitNewGame();
                return;
            }

            using var f = FileAccess.Open(Path, FileAccess.ModeFlags.Read);
            if (f == null)
            {
                InitNewGame();
                return;
            }

            string text = f.GetAsText();
            var parsed = Json.ParseString(text);
            if (parsed.VariantType != Variant.Type.Dictionary)
            {
                InitNewGame();
                return;
            }

            var dict = parsed.AsGodotDictionary();
            ReadSByteArray(dict, "unlock", GameConfig.LevelUnlockFlags);
            ReadByteArray(dict, "cleared", GameConfig.ClearedFlags);
            ReadIntArray(dict, "scores", GameConfig.LevelScores);
            ReadByteArray(dict, "difficulty", GameConfig.DifficultyFlags);
            ReadByteArray(dict, "itemFlags", GameConfig.ItemFlags);
            ReadByteArray(dict, "tutorial", GameConfig.TutorialFlags);

            if (dict.ContainsKey("sound")) SoundManager.VolumeLevel = (int)dict["sound"].AsInt64();
            if (dict.ContainsKey("vibrate")) SoundManager.VibrateEnabled = (bool)dict["vibrate"];

            // 老存档迁移：以前没有 "cleared" 字段，靠"下一关已解锁"反推本关已通关，
            // 这样"第一小关过了就能进第二小关"对旧存档也生效。
            bool anyCleared = false;
            for (int i = 0; i < GameConfig.ClearedFlags.Length; ++i)
            {
                if (GameConfig.ClearedFlags[i] != 0) { anyCleared = true; break; }
            }
            if (!anyCleared)
            {
                bool changed = false;
                for (int i = 0; i + 1 < GameConfig.LevelUnlockFlags.Length; ++i)
                {
                    if (GameConfig.LevelUnlockFlags[i] >= 1 && GameConfig.LevelUnlockFlags[i + 1] > 0)
                    {
                        GameConfig.ClearedFlags[i] = 1;
                        changed = true;
                    }
                }
                if (changed) Save();
            }

            // 角色解锁：按用户要求取消解锁门槛，不采信存档里的旧 tutorial 值，
            // 一律强制 4 个角色全部可选（覆盖老存档 {1,0,0,0} 的情况）。
            bool tutorialChanged = false;
            for (int i = 0; i < GameConfig.TutorialFlags.Length; ++i)
            {
                if (GameConfig.TutorialFlags[i] != 1)
                {
                    GameConfig.TutorialFlags[i] = 1;
                    tutorialChanged = true;
                }
            }
            if (tutorialChanged) Save();
        }

        public static void Save()
        {
            var dict = new Godot.Collections.Dictionary
            {
                { "unlock", ToIntArray(GameConfig.LevelUnlockFlags) },
                { "cleared", ToIntArray(GameConfig.ClearedFlags) },
                { "scores", ToIntArray(GameConfig.LevelScores) },
                { "difficulty", ToIntArray(GameConfig.DifficultyFlags) },
                { "itemFlags", ToIntArray(GameConfig.ItemFlags) },
                { "tutorial", ToIntArray(GameConfig.TutorialFlags) },
                { "sound", SoundManager.VolumeLevel },
                { "vibrate", SoundManager.VibrateEnabled },
            };

            using var f = FileAccess.Open(Path, FileAccess.ModeFlags.Write);
            if (f == null)
            {
                GD.PushError("[SaveData] 无法写入 " + Path);
                return;
            }
            f.StoreString(Json.Stringify(dict));
        }

        private static void InitNewGame()
        {
            for (int i = 0; i < GameConfig.LevelUnlockFlags.Length; ++i) GameConfig.LevelUnlockFlags[i] = 0;
            GameConfig.LevelUnlockFlags[0] = 1;
            for (int i = 0; i < GameConfig.LevelScores.Length; ++i) GameConfig.LevelScores[i] = 0;
            // 取消解锁门槛：首次安装就让 4 个角色全部可选。
            for (int i = 0; i < GameConfig.TutorialFlags.Length; ++i) GameConfig.TutorialFlags[i] = 1;
            Save();
        }

        private static Godot.Collections.Array ToIntArray(byte[] src)
        {
            var arr = new Godot.Collections.Array();
            for (int i = 0; i < src.Length; ++i) arr.Add((int)src[i]);
            return arr;
        }

        private static Godot.Collections.Array ToIntArray(sbyte[] src)
        {
            var arr = new Godot.Collections.Array();
            for (int i = 0; i < src.Length; ++i) arr.Add((int)src[i]);
            return arr;
        }

        private static void ReadSByteArray(Godot.Collections.Dictionary dict, string key, sbyte[] dst)
        {
            if (!dict.ContainsKey(key)) return;
            var arr = dict[key].AsGodotArray();
            for (int i = 0; i < dst.Length && i < arr.Count; ++i) dst[i] = (sbyte)arr[i].AsInt64();
        }

        private static Godot.Collections.Array ToIntArray(int[] src)
        {
            var arr = new Godot.Collections.Array();
            for (int i = 0; i < src.Length; ++i) arr.Add(src[i]);
            return arr;
        }

        private static void ReadByteArray(Godot.Collections.Dictionary dict, string key, byte[] dst)
        {
            if (!dict.ContainsKey(key)) return;
            var arr = dict[key].AsGodotArray();
            for (int i = 0; i < dst.Length && i < arr.Count; ++i) dst[i] = (byte)arr[i].AsInt64();
        }

        private static void ReadIntArray(Godot.Collections.Dictionary dict, string key, int[] dst)
        {
            if (!dict.ContainsKey(key)) return;
            var arr = dict[key].AsGodotArray();
            for (int i = 0; i < dst.Length && i < arr.Count; ++i) dst[i] = (int)arr[i].AsInt64();
        }
    }
}
