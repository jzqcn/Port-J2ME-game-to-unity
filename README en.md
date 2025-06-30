@[toc](Porting a J2ME Game to Unity)


**I will port a J2ME.jar game to Unity in three steps,**
After that, the game will run natively on all platforms.
The game will be open-sourced to facilitate future development and learning for Java/Unity developers.

## 1. Decompile J2ME IDE
  1. Open the J2ME.jar file with this IDE to extract the Java source code. 
  2. You can run and debug the decompiled code directly within the IDE.
    While debugging, use F2 to rename classes and variables for better readability.
  ![Decompile J2me IDE](IDE.png)

## 2. Run J2ME on Modern Java
   
    import com.nokia.mid.ui.DirectGraphics;
    import javax.microedition.lcdui.Graphics;
    import javax.microedition.lcdui.Image;
   
  1. I will rewrite these J2ME-specific packages so the decompiled game can   run on standard Java.The J2ME.jar will be transformed into a fully functional Java game.
  ![J2ME_runs_on_modern_Java](J2ME_runs_on_modern_Java.png)

## 3 J2me to java to unity
   1. Leveraging the similarities between Java and C#, we can smoothly port the game to Unity.
  ![J2ME_runs_on_modern_Java](J2me_to_java_to_unity.png)
  ![J2ME_runs_on_modern_Java](J2me_to_java_to_unity2.png)

Key Notes:
The final Unity project will support cross-platform deployment (mobile, PC, consoles).
Open-sourcing the project aims to provide learning resources for both Java and Unity developers.