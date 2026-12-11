# 把 assets/game_resource 下的 .mid 离线渲染成 .ogg（Godot 不支持 midi 播放）
#
# 依赖：
#   1) fluidsynth.exe  —— 软音源渲染器
#      下载: https://github.com/FluidSynth/fluidsynth/releases  里选 fluidsynth-*-win10-x64-*.zip
#      解压后把 fluidsynth.exe / libfluidsynth-*.dll 放到 tools\fluidsynth\ 下（或加入 PATH）
#   2) 一个 General MIDI 音源 (*.sf2 / *.sf3)
#      推荐小体积的 TimGM6mb.sf2 (约 6MB) 或 GeneralUser GS / FluidR3_GM
#      放到 tools\ 目录下（脚本会自动找 tools 里第一个 .sf2/.sf3）
#   3) ffmpeg.exe（把 wav 压成 ogg）—— 已确认本机在 E:\movie\ffmpeg\bin\ffmpeg.exe
#
# 用法（在仓库根目录）:
#   powershell -ExecutionPolicy Bypass -File tools\convert_midi.ps1
#   powershell -ExecutionPolicy Bypass -File tools\convert_midi.ps1 -SoundFont D:\sf\TimGM6mb.sf2

param(
    [string]$SoundFont = "",
    [string]$GodotAssets = "godot_project\xiyangyang\assets\game_resource",
    [switch]$KeepWav
)

$ErrorActionPreference = "Stop"
$root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
$toolsDir = Join-Path $root "tools"
$assets = Join-Path $root $GodotAssets

function Find-Exe([string]$name, [string[]]$extra) {
    $cmd = Get-Command $name -ErrorAction SilentlyContinue
    if ($cmd) { return $cmd.Source }
    foreach ($p in $extra) { if ($p -and (Test-Path $p)) { return $p } }
    return $null
}

$fluidsynth = Find-Exe "fluidsynth" @(
    (Join-Path $toolsDir "fluidsynth\fluidsynth.exe"),
    (Join-Path $toolsDir "fluidsynth.exe"),
    (Join-Path $toolsDir "fluidsynth\bin\fluidsynth.exe"),
    "E:\movie\ffmpeg\fluidsynth\bin\fluidsynth.exe",
    "C:\Program Files\FluidSynth\bin\fluidsynth.exe"
)
$ffmpeg = Find-Exe "ffmpeg" @(
    (Join-Path $toolsDir "ffmpeg.exe"),
    "E:\movie\ffmpeg\bin\ffmpeg.exe"
)

if (-not $SoundFont) {
    $sf = Get-ChildItem -Path $toolsDir -Filter "*.sf*" -File -ErrorAction SilentlyContinue |
          Sort-Object Length | Select-Object -First 1
    if ($sf) { $SoundFont = $sf.FullName }
}

if (-not $fluidsynth) {
    Write-Host "[错误] 找不到 fluidsynth.exe" -ForegroundColor Red
    Write-Host "  请下载 https://github.com/FluidSynth/fluidsynth/releases 的 win10-x64 包，"
    Write-Host "  解压到 tools\fluidsynth\ 后重试。"
    exit 1
}
if (-not $ffmpeg) {
    Write-Host "[错误] 找不到 ffmpeg.exe（用于把 wav 压成 ogg）" -ForegroundColor Red
    exit 1
}
if (-not $SoundFont -or -not (Test-Path $SoundFont)) {
    Write-Host "[错误] 找不到 SoundFont（*.sf2 / *.sf3）" -ForegroundColor Red
    Write-Host "  把 TimGM6mb.sf2 / GeneralUser GS 等放到 tools\ 目录，或用 -SoundFont 指定。"
    exit 1
}

Write-Host "fluidsynth : $fluidsynth"
Write-Host "ffmpeg     : $ffmpeg"
Write-Host "soundfont  : $SoundFont"
Write-Host "assets     : $assets"
Write-Host ""

$mids = Get-ChildItem -Path $assets -Recurse -Filter "*.mid" -File
Write-Host ("找到 {0} 个 .mid 文件" -f $mids.Count)

$ok = 0
foreach ($m in $mids) {
    $wav = [IO.Path]::ChangeExtension($m.FullName, ".wav")
    $ogg = [IO.Path]::ChangeExtension($m.FullName, ".ogg")

    # 1) midi -> wav（fluidsynth 离线渲染）
    & $fluidsynth -ni -F $wav -r 44100 -g 0.7 $SoundFont $m.FullName 2>&1 | Out-Null
    if (-not (Test-Path $wav)) {
        Write-Host ("  [失败] {0} (fluidsynth 没有输出)" -f $m.Name) -ForegroundColor Yellow
        continue
    }

    # 2) wav -> ogg（质量 5 足够，体积小）
    & $ffmpeg -y -loglevel error -i $wav -c:a libvorbis -q:a 5 $ogg 2>&1 | Out-Null
    if (Test-Path $ogg) {
        $size = [math]::Round((Get-Item $ogg).Length / 1KB, 1)
        Write-Host ("  [OK] {0} -> {1} ({2} KB)" -f $m.Name, [IO.Path]::GetFileName($ogg), $size)
        $ok++
    } else {
        Write-Host ("  [失败] {0} (ffmpeg 编码失败)" -f $m.Name) -ForegroundColor Yellow
    }

    if (-not $KeepWav -and (Test-Path $wav)) { Remove-Item $wav -Force }
}

Write-Host ""
Write-Host ("完成: {0}/{1}" -f $ok, $mids.Count)
Write-Host "提示: 回到 Godot 编辑器会提示导入新的 .ogg，导入后即可播放。"
