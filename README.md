# Port J2ME game to Unity / Godot

[English](README.en.md) · [移植笔记](docs/游戏运行流程.txt) · [命令速查](docs/运行命令Help.txt)

把一个 **J2ME 时代的手机游戏**（《喜羊羊与灰太狼》360×640 版）从 `.jar` 字节码，一路搬到**现代 Java** 再搬到 **Godot 4（C#）**，最终跑在 Windows / Android 上。

整个仓库不是一堆结论，而是这条管线的**全套可复现工具、中间产物和施工记录**：反编译配置、J2ME API 兼容层、逐类翻译后的 C# 工程、混淆符号重命名脚本，以及每一步踩过的坑。

![反编译 IDE](docs/images/IDE.png)

## 三个步骤

| # | 阶段 | 输入 → 输出 | 关键工具 |
|---|---|---|---|
| 1 | **反编译** | `xiyang.jar` → 可读的 `.java` | CFR 0.152 / JD-GUI |
| 2 | **跑在现代 Java 上** | 反编译源码 → 能直接运行的 Java 游戏 | MicroEmulator 2.0.4 + Maven |
| 3 | **搬到游戏引擎** | Java 代码 → Godot 4 C# 工程 | Godot 4.7 .NET |

### 1. 反编译：从字节码回到源码

J2ME 游戏发布时经过混淆，类名是 `a`/`b`/`c`，方法名是 `b()`/`h()`，字段名和类名还会互相冲突。用 CFR 对**整个 jar** 反编译（而不是单个 class），它能推断跨类类型关系，还原度高得多：

```bash
cd Decompile
java -jar cfr-0.152.jar xiyang.jar --outputdir ./cfr_output5 \
  --renameillegalidents true \
  --extraclasspath "../java_layer/lib/midpapi20.jar;../java_layer/lib/cldcapi11.jar"
```

产物在 `Decompile/cfr_output5/`。接着就是体力活：一边跑一边把 `a` 改成 `Player`、把 `b()` 改成 `draw()`。仓库里保留了 JD-GUI，方便对着图形界面交叉核对。

![J2ME 运行在现代 Java 上](docs/images/J2ME_runs_on_modern_Java.png)

### 2. 让 J2ME 跑在现代 Java 上

反编译出来只是**能读**的代码，还跑不起来——它依赖 `javax.microedition.*`、`com.nokia.mid.ui.*` 这些只有手机上才有的 API。

`java_layer/` 的做法是接上 **MicroEmulator 2.0.4**：它用 Java SE 的 Swing/AWT 模拟 MIDP/CLDC，包括屏幕、按键、字体、音量和 RecordStore。工程通过 Maven 把这些 jar 作为 system scope 依赖引入，用 shade 插件打成单个 fat jar：

```bash
cd java_layer
mvn clean package
java -jar target/java-layer-1.0-SNAPSHOT.jar   # 入口 games.GameLauncher
```

到这一步，`xiyang.jar` 已经是一个**能调试、能打断点、能改代码**的普通 Java 游戏了。这也是整个移植最关键的一步：有了可运行的参照物，后面翻译成 C# 才有对照标准。

### 3. 搬到游戏引擎

Java 和 C# 都是托管语言，语法结构、集合、字符串、异常几乎一一对应，`Graphics` 画图调用也能照抄语义。所以第 3 步本质是**逐类翻译 + 换掉平台层**：

- `GameCanvas.run()` 的主循环 → `Game.cs` 里固定 60ms 的逻辑帧（原版就是 `Thread.sleep(60)`，所有速度都是"每帧"算的，这个参数不能动）
- `javax.microedition.lcdui.Graphics` → 一层薄封装 `Core/Graphics.cs`，转发到 Godot 的 `DrawList`
- `.dat` 精灵表 + `SpriteData`/`SpriteAnimator` → 同名 C# 类，格式解析逻辑直接搬
- MIDI 音乐 → 引擎不支持 MIDI，用 `tools/convert_midi.ps1` + FluidSynth 离线渲染成 `.ogg`

![Java 到引擎](docs/images/J2me_to_java_to_unity.png)
![Java 到引擎](docs/images/J2me_to_java_to_unity2.png)

> 仓库名里的 "Unity" 是这条管线最初的设想；实际落地用的是 **Godot 4**（开源、C# 支持完善、导出 Android 方便）。方法论对 Unity 一样成立。

## 目录结构

```
PortJ2MEgametounity/
├── Decompile/                 反编译工具链：CFR / JD-GUI、原始 jar、反编译产物（cfr_output5）
├── java_layer/                Java 中间层（Maven）：MicroEmulator 承载 J2ME API
│   ├── src/com/xy/            反编译游戏源码（32 个类，已重命名）
│   ├── src/org/microemu/      模拟器框架
│   ├── lib/                   J2ME API 与 MicroEmulator 的 jar
│   └── pom.xml                Java 11 + shade 打 fat jar
├── godot_project/xiyangyang/  Godot 4.7（.NET）移植工程
│   ├── scripts/Game.cs        主循环与场景状态机
│   ├── scripts/Core/          32 个 C# 类：Player / Boss0-7 / Level / Menu / SpriteData …
│   ├── assets/game_resource/  原版图片、精灵表(.dat)、地图(.bin)、音乐(.ogg)
│   └── project.godot          360×640、mobile 渲染器
├── api文件/                   MicroEmulator 2.0.4 发行包与 J2ME API 参考源码
├── tools/                     MIDI→OGG 渲染（FluidSynth + TimGM 音源）
├── scripts/                   重命名混淆符号、修复 \uXXXX 转义、Godot 导出模板下载
├── microemulator/             模拟器独立启动脚本
└── docs/                      运行流程、命令速查、结构草稿、README 配图
```

## 快速开始

**只想玩**：装 [Godot 4.7 .NET](https://godotengine.org/download)，打开 `godot_project/xiyangyang/project.godot`，按 F5。

**想跑 Java 版**（对照用）：

```bash
cd java_layer && mvn clean package
java -jar target/java-layer-1.0-SNAPSHOT.jar
```

**想自己从 jar 走一遍全流程**：

1. `Decompile/` 里用 CFR 反编译 `xiyang.jar`
2. 源码拷进 `java_layer/src/`，用 `scripts/sync_imports.py` 批量重命名混淆符号、`scripts/convert_unicode.py` 修字符串里的 `\uXXXX`
3. `mvn compile` 直到编译通过，运行对比原版行为
4. 参照 Java 类逐个翻译到 `godot_project/.../scripts/`，用 `ProjectSettings` 里的 360×640 视口保证像素对齐

## 移植进度

- ✅ **第 1、2 步**：反编译完成，Java 版可编译、可运行、可调试，是当前唯一"原版行为基准"
- 🚧 **第 3 步**（Godot，里程碑 M5b）：厂商 Logo → 开场动画 → 主菜单 → 角色/大关选择 → 剧情过场（打字机效果）→ 关卡 → 结算 → 回选关，全链路已打通；存档写 `user://save.json`；`Intro.Enabled = false` / `StoryCutscene.Enabled = false` 可跳过开场
- ⏳ 未完成：音频播放（`SoundManager` 目前只有状态没有输出）、触屏虚拟按键的手感打磨、若干 Boss 攻击细节，代码里还留着 14 处 `TODO`

## 技术要点

- **反编译要整个 jar 一起做**，单 class 会丢失类型推断，字段类型经常错成 `Object`
- **J2ME 混淆无法自动还原**，但业务逻辑可以靠"跑起来看"反推；一旦 Java 版能跑，翻译成 C# 就只是语法搬家
- **逻辑帧必须锁 60ms**：原版所有速度、计时、动画节奏都按帧数写死，换成 `delta` 会全乱
- **MIDI 不能直接播**，必须离线渲染成 ogg；音源用 6MB 的 TimGM6mb 就够，不必上完整版
- 精灵表和地图是**自定义二进制格式**（`.dat` / `.bin`），解析代码比资源本身更重要

## 文档

- [docs/游戏运行流程.txt](docs/游戏运行流程.txt) — 游戏状态机全图（0 标题 → 9 主菜单 → 14 关卡 → 18 Boss …）与主循环拆解
- [docs/运行命令Help.txt](docs/运行命令Help.txt) — Maven 编译/运行命令与日志重定向
- [java_layer/CLAUDE.md](java_layer/CLAUDE.md) — Java 中间层的架构说明（模拟器类加载器、ASM 字节码改写、GCF 连接框架）
- [Decompile/help.txt](Decompile/help.txt) — CFR 参数速查与本项目推荐命令

## 第三方组件与版权

- **MicroEmulator 2.0.4** — LGPL/Apache 双许可，J2ME 模拟器框架
- **CFR**（MIT）、**JD-GUI**（GPLv3）— 反编译工具，仅作工具链附带，未修改
- **Godot Engine** — MIT
- **TimGM6mb.sf2** — General MIDI 音源，用于 MIDI 离线渲染
- ⚠️ **游戏资源（图片、音乐、关卡数据）版权属于原开发商**。本仓库仅用于技术学习与移植研究，请勿商用或再分发游戏本体。

本仓库自身尚未添加开源协议文件，若要正式开源建议先补一个 `LICENSE`。
