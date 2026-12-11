@echo off
chcp 936 >nul
setlocal
cd /d "%~dp0"

echo ============================================================
echo   喜羊羊与灰太狼  J2ME 移植版 - 一键运行
echo   直接运行编译产物，不打包 jar
echo ============================================================
echo.

rem ---------- 环境检查 ----------
if not exist "pom.xml" (
    echo [错误] 没找到 pom.xml，请把本脚本放在 java_layer 目录下
    pause
    exit /b 1
)
if not exist "lib\microemulator.jar" (
    echo [错误] 没找到 lib\microemulator.jar，依赖不完整
    pause
    exit /b 1
)
where mvn >nul 2>nul
if errorlevel 1 (
    echo [错误] 没找到 mvn，请先把 Maven 加入 PATH
    echo        当前 JAVA_HOME=%JAVA_HOME%
    pause
    exit /b 1
)

rem ---------- 编译 ----------
if /i "%~1"=="s" (
    echo [1/2] 跳过编译，使用现有 target\classes
) else (
    echo [1/2] 编译源码 -^> target\classes ...
    call mvn -o -q compile
    if errorlevel 1 (
        echo       离线编译失败，改为联网重试 ...
        call mvn -q compile
        if errorlevel 1 (
            echo [错误] 编译失败，请查看上面的报错
            pause
            exit /b 1
        )
    )
)

if not exist "target\classes\games\GameLauncher.class" (
    echo [错误] 缺少 target\classes\games\GameLauncher.class，请先成功编译一次
    pause
    exit /b 1
)

rem ---------- 运行 ----------
rem 游戏资源通过 "/game_resource/" 绝对路径读取，所以 src\games\yang 也要进 classpath
echo [2/2] 启动游戏 ...
echo       classpath: target\classes;src\games\yang;lib\*
echo       关闭游戏窗口即退出
echo.

java -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -cp "target\classes;src\games\yang;lib\*" games.GameLauncher

echo.
echo === 游戏已退出 ===
pause
