@[toc](port j2me game to unity PPT)

[README English](README.en.md)

**我将分三步将一个 j2me.jar 游戏 移植到 unity**,
之后这个游戏将能直接运行在所有平台上,
并且开源游戏,方便后面的人二次开发,或者学习java或者unity.


## 1 Decompile J2me IDE
  1.用这个IDE打开 j2me.jar 就能获取到 java代码，并且你可以在这个IDE中,
运行调试反编译后的java代码。
  2.现在你只需要一边调试一边按F2重命名那些类和变量名字.
  ![Decompile J2me IDE](IDE.png)

## 2 J2ME runs on modern Java
    ```java
    import com.nokia.mid.ui.DirectGraphics;
    import javax.microedition.lcdui.Graphics;
    import javax.microedition.lcdui.Image;
    ```
  1.我将重写这些包，现在你可以直接用java运行反编译的游戏，
    j2me.jar将成为一个真正的java游戏。
    ![J2ME_runs_on_modern_Java](J2ME_runs_on_modern_Java.png)


## 3  J2me to java to unity
  由于 java和c#的相似性，你可以将游戏轻松的移植到unity.

  ![J2ME_runs_on_modern_Java](J2me_to_java_to_unity.png)
  ![J2ME_runs_on_modern_Java](J2me_to_java_to_unity2.png)