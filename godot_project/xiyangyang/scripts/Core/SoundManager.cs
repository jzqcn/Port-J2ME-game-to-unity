using System.Collections.Generic;
using Godot;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 音频：把 Java 版 SoundManager(Manager.createPlayer 播 midi/wav) 换成 Godot 的 AudioStreamPlayer。
    ///
    /// 原版 22 个音效位（GameConfig.soundFiles）里 18 个是 .mid，Godot 不支持 midi，
    /// 所以先用 tools/convert_midi.ps1 离线渲染成 .ogg（放同一目录、同名），这里直接播 ogg。
    /// 找不到 ogg 时静默跳过，不会报错打断游戏。
    /// </summary>
    public static class SoundManager
    {
        /// <summary>0=关 1=小 2=中 3=大（对应原版 volumeLevel）。赋值立即生效。</summary>
        /// <remarks>
        /// 默认 0（静音）：原版每次启动先弹「是否开启音效」，用户点「是」之前不播放任何声音。
        /// 存档里的音量由 Intro 在询问结束后恢复，不要在这里直接改成非 0。
        /// </remarks>
        private static int _volumeLevel = 0;
        public static int VolumeLevel
        {
            get => _volumeLevel;
            set
            {
                int clamped = value < 0 ? 0 : value > 3 ? 3 : value;
                if (clamped == _volumeLevel) return;
                _volumeLevel = clamped;
                ApplyVolume();
            }
        }

        public static bool VibrateEnabled = true;

        private static AudioStreamPlayer _music;     // BGM（循环）
        private static AudioStreamPlayer _sfx;       // 音效（单次）
        private static int _currentSoundId = -1;
        private static int _currentSfxId = -1;       // 当前一次性音效（用于进关前奏被打断）
        private static readonly Dictionary<int, AudioStream> Cache = new Dictionary<int, AudioStream>();

        private static readonly int[] VolumePercent = { 0, 30, 60, 100 };

        public static void Init(Node host)
        {
            if (_music != null) return;

            _music = new AudioStreamPlayer { Name = "Music", Bus = "Master" };
            _sfx = new AudioStreamPlayer { Name = "Sfx", Bus = "Master" };
            host.AddChild(_music);
            host.AddChild(_sfx);
            ApplyVolume();
        }

        private static void ApplyVolume()
        {
            int idx = VolumeLevel < 0 ? 0 : VolumeLevel > 3 ? 3 : VolumeLevel;
            float db = VolumePercent[idx] <= 0 ? -80f : Mathf.LinearToDb(VolumePercent[idx] / 100f);
            if (_music != null) _music.VolumeDb = db;
            if (_sfx != null) _sfx.VolumeDb = db;
        }

        public static void SetVolumeLevel(int level)
        {
            VolumeLevel = level;
            ApplyVolume();
        }

        /// <summary>对应原版 playSound(soundId, loopCount)。loopCount=-1 表示循环。</summary>
        public static void PlaySound(int soundId, int loopCount)
        {
            if (soundId < 0 || soundId >= GameConfig.SoundFiles.Length) return;
            if (VolumeLevel == 0) return;

            // Java SoundManager.playSound()：requestedSoundId == currentSoundId 就直接 return，
            // 不同则先 stopCurrentSound() 再创建新 player。BGM 按此去重，音效始终允许叠播。
            // 加上 _music.Playing 判断是为了在播放器意外停止时能自动把同一首重新播起来。
            if (loopCount < 0 && soundId == _currentSoundId && _music != null && _music.Playing) return;

            var stream = LoadStream(soundId);

            if (loopCount < 0)
            {
                // 关键：切 BGM 必须先停掉旧曲目。Java 的 stopCurrentSound() 在 createPlayer
                // 之前执行，即使新曲目资源缺失也会保持静音；之前这里直接换 Stream 且不检查
                // LoadStream 结果，导致变身结束想切回关卡 BGM 时（0.ogg 曾缺失）light.ogg
                // 会永远继续循环播放。
                StopCurrentSound();
                if (stream == null || _music == null) return;
                _currentSoundId = soundId;
                _music.Stream = stream;
                if (stream is AudioStreamOggVorbis ogg)
                {
                    ogg.Loop = true;
                }
                _music.Play();
            }
            else
            {
                if (stream == null || _sfx == null) return;
                _currentSfxId = soundId;
                _sfx.Stream = stream;
                // loopCount>=0 对应 Java 的 setLoopCount(1)：只播一遍。
                // Cache 里的 stream 是共享的，BGM 分支会把它设成 Loop=true，
                // 这里必须显式关掉，否则同一资源被当 BGM 用过之后音效会一直循环。
                if (stream is AudioStreamOggVorbis sfxOgg) sfxOgg.Loop = false;
                _sfx.Play();
            }
        }

        /// <summary>
        /// 停掉指定的一次性音效。Java 只有一个 mediaPlayer，playStageBgm() 切歌时
        /// stopCurrentSound() 会顺带打断进关前奏 missionstart；Godot 的音效在独立通道，
        /// 所以从「前奏」切到「关卡 BGM」时要显式调用它。
        /// </summary>
        public static void StopSfx(int soundId)
        {
            if (_currentSfxId != soundId) return;
            _currentSfxId = -1;
            if (_sfx != null) _sfx.Stop();
        }

        public static void StopCurrentSound()
        {
            _currentSoundId = -1;
            if (_music != null) _music.Stop();
        }

        public static void Vibrate()
        {
            if (!VibrateEnabled) return;
            Input.VibrateHandheld(200);
        }

        private static AudioStream LoadStream(int soundId)
        {
            if (Cache.TryGetValue(soundId, out var cached)) return cached;

            string baseName = GameConfig.SoundFiles[soundId];
            if (string.IsNullOrEmpty(baseName)) return null;

            // 优先 ogg（离线转换产物），其次 wav，最后原始 mid（Godot 不支持，加载会失败）
            string stem = System.IO.Path.ChangeExtension(baseName, null);
            foreach (var ext in new[] { ".ogg", ".wav" })
            {
                string path = GameConfig.ResourcePath + stem + ext;
                if (!ResourceLoader.Exists(path)) continue;
                var stream = GD.Load<AudioStream>(path);
                if (stream != null)
                {
                    Cache[soundId] = stream;
                    return stream;
                }
            }
            return null;
        }
    }
}
