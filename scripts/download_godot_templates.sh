#!/usr/bin/env bash
# 多线程下载 Godot 4.7 stable mono 导出模板（国内直连很慢，走本地代理 + 分段并发提速）
# 用法：bash download_godot_templates.sh
# 原理：单线程 ~1.9MB/s，8 段并发可到 10MB/s+； tpz 就是 zip，下完在 Godot 里
#       「项目 → 安装导出模板 → 从文件安装」选中它即可秒装，无需编辑器逐文件下载。

set -e

PROXY="http://127.0.0.1:7890"          # 本机 Clash 代理端口（如换端口改这里）
URL="https://github.com/godotengine/godot-builds/releases/download/4.7-stable/Godot_v4.7-stable_mono_export_templates.tpz"
OUT="/c/Users/81343/Downloads/Godot_v4.7-stable_mono_export_templates.tpz"
TOTAL=1200753503                       # 从 GitHub API 拿到的准确字节数，用于校验
N=8                                    # 并发段数

echo "代理: $PROXY"
echo "目标: $OUT"
echo "大小: $TOTAL bytes ($((TOTAL/1024/1024)) MB), 分 $N 段并发下载"

TMP=$(mktemp -d)
CHUNK=$(( (TOTAL + N - 1) / N ))

START_TS=$(date +%s)
for i in $(seq 0 $((N-1))); do
  S=$(( i * CHUNK ))
  E=$(( S + CHUNK - 1 ))
  echo "  段 $i: 下载 $S-$E ..." >&2
  curl -sL --retry 5 --retry-delay 2 --connect-timeout 15 \
       --proxy "$PROXY" -r "${S}-${E}" -o "$TMP/part_$i" "$URL" &
done
wait

echo "合并分段..."
: > "$OUT"
for i in $(seq 0 $((N-1))); do
  cat "$TMP/part_$i" >> "$OUT"
done
rm -rf "$TMP"

ACTUAL=$(stat -c%s "$OUT")
ELAPSED=$(( $(date +%s) - START_TS ))
if [ "$ACTUAL" -ne "$TOTAL" ]; then
  echo "错误：大小不符！期望 $TOTAL，实际 $ACTUAL。可能某段下载失败，请重跑。" >&2
  exit 1
fi

echo "完成：$OUT"
echo "实际大小 $ACTUAL bytes，耗时 ${ELAPSED}s，平均 $((ACTUAL/ELAPSED/1024/1024)) MB/s"
echo ""
echo "下一步：Godot 编辑器 → 项目 → 安装导出模板 → 从文件安装 → 选中上面这个 .tpz"
