package com.xy;

public final class GameConfig {
    public static boolean isSoundEnabled;
    public static String resourcePath;
    public static String[] soundFiles;
    public static int[] soundIds;
    public static String skillDescription;
    public static int screenWidth;
    public static int screenHeight;
    public static String moreGamesUrl;
    public static String[] mainMenuItems;
    public static String[] settingsItems;
    public static String[] pauseMenuItems;
    public static String tipJumpMove;
    public static String tipDoubleJump;
    public static String helpText;
    public static short[][] spriteFrames;
    public static short[][] projectileSizes;
    public static byte[] animFrameIndices;
    public static byte[] bossFrameIndices;
    public static byte[] effectFrameIndices;
    public static short[] levelStartFrames;
    public static short[][][] playerAnimFrames;
    public static byte[] levelUnlockFlags;
    public static int[] levelScores;
    public static byte[] difficultyFlags;
    public static byte[] tutorialFlags;
    public static byte[] itemFlags;
    public static int currentLevel;
    public static byte[] bossDefeatFlags;
    public static byte[] collectibleFlags;
    public static byte[] endingFlags;
    public static String smsNumber;

    static {
        isSoundEnabled = false;
        resourcePath = "/game_resource/";
        soundFiles = new String[]{"0.mid", "1.mid", "2.mid", "3.mid", "4.mid", "5.mid", "6.mid", "7.mid", "boss0.mid", "boss1.mid", "end.mid", "missioncomplete.mid", "missionstart.mid", "op.mid", "story.mid", "g/sound.mid", "laugh0.wav", "laugh1.wav", "laugh2.wav", "laugh3.wav", "light.mid", "die.mid"};
        soundIds = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21};
        skillDescription = "角色特技\n\n取得光明道具之后一段时间内，玩家角色将处于无敌状态，并发挥特技。\n\n喜羊羊\n在二次跳跃中再次触摸确认键，可以进行三次跳跃。\n\n美羊羊\n跳跃的高度变为通常的两倍。\n\n懒羊羊\n自动吸收附近的道具。\n\n潇洒哥\n画圈圈诅咒附近的敌人。";
        screenWidth = 360;
        screenHeight = 640;
        moreGamesUrl = "http://d.cn";
        mainMenuItems = new String[]{"进入游戏", "更多游戏", "排行榜", "设 置", "帮 助", "关 于", "退 出"};
        settingsItems = new String[]{"音乐", "振动", "重置游戏"};
        pauseMenuItems = new String[]{"回到游戏", "重新挑战", "音乐", "振动", "帮 助", "主菜单"};
        tipJumpMove = "按住左、右虚拟键，或左上、右上虚拟键可以在跳跃中左右移动。";
        tipDoubleJump = "跳跃接近最高点时，按住左上、右上虚拟键，或者选择键，可以往左右中三个方向进行二次跳跃，达到更高的高度。\n帮助界面中还有更丰富的技巧说明哦！";
        helpText = "本游戏以《喜羊羊与灰太狼之古古怪界大作战》为故事原型。\n\n-操作说明-\n\n按住左右虚拟键在跳跃中左右移动。跳跃接近最高点时，按住左上、右上虚拟键，或者选择键，可以往左右中三个方向进行二次跳跃，达到更高的高度。\n\n-攻击-\n\n跳跃中蜷成一团时，可以撞飞敌人。\n\n-受伤-\n\n没有蜷成一团时碰到敌人就会受伤,并损失勋章。\n\n-勋章-\n\n一口气吃的勋章越多，得分奖励越高。获得的勋章数超过50枚即奖励一次生命，每一关都拿到50枚以上的勋章，才能挑战最终关卡。\n\n-四种踏板-\n\n一般踏板/踩过后会消失的踏板/底部带刺的踏板/弹性更大的弹簧踏板\n\n-两种花环-\n\n穿过后极速上升的花环/通过后有得分奖励的花环";
        spriteFrames = new short[][]{{0, 0, 32, 53}, {184, 0, 32, 53}, {0, 54, 32, 21}, {184, 54, 32, 21}, {33, 0, 150, 53}, {33, 54, 150, 21}, {217, 0, 32, 75}, {250, 0, 32, 75}};
        projectileSizes = new short[][]{{68, 43}, {68, 26}, {68, 26}, {68, 26}, {99, 30}, {104, 28}, {45, 60}, {31, 30}, {43, 115}, {41, 41}, {61, 57}, {61, 52}, {42, 39}, {87, 56}, {39, 78}, {47, 55}, {44, 71}, {88, 60}, {41, 36}};
        animFrameIndices = new byte[]{0, 26, 51};
        bossFrameIndices = new byte[]{0, 78};
        effectFrameIndices = new byte[]{0, 17, 37, 67};
        levelStartFrames = new short[]{0, 59, 90, 111, 143, 202};
        playerAnimFrames = new short[][][]{new short[][]{{0, 0, 42, 54}, {42, 0, 43, 53}, {87, 0, 40, 49}, {0, 54, 48, 43}, {50, 53, 51, 56}, {102, 49, 42, 41}, {0, 97, 46, 49}, {58, 109, 44, 41}, {102, 90, 42, 43}, {246, 0, 42, 54}, {203, 0, 43, 53}, {161, 0, 40, 49}, {240, 54, 48, 43}, {187, 53, 51, 56}, {144, 49, 42, 41}, {242, 97, 46, 51}, {186, 109, 44, 41}, {144, 90, 42, 44}}, new short[][]{{0, 0, 41, 53}, {42, 0, 42, 54}, {84, 0, 41, 51}, {0, 55, 46, 43}, {47, 55, 40, 53}, {89, 54, 41, 39}, {0, 99, 46, 53}, {47, 109, 43, 40}, {90, 94, 41, 43}, {221, 0, 43, 53}, {178, 0, 42, 54}, {137, 0, 41, 51}, {216, 55, 46, 43}, {175, 55, 40, 53}, {132, 54, 41, 39}, {216, 99, 46, 53}, {172, 109, 43, 40}, {131, 94, 41, 43}}, new short[][]{{0, 0, 41, 51}, {42, 0, 40, 51}, {84, 0, 39, 51}, {0, 52, 45, 40}, {46, 52, 50, 46}, {97, 52, 41, 40}, {0, 92, 46, 55}, {46, 99, 43, 40}, {89, 93, 42, 43}, {235, 0, 41, 51}, {194, 0, 40, 51}, {153, 0, 39, 51}, {231, 52, 45, 40}, {180, 52, 50, 46}, {138, 52, 41, 40}, {230, 92, 46, 54}, {187, 99, 43, 40}, {145, 93, 42, 43}}, new short[][]{{0, 0, 52, 63}, {53, 0, 54, 65}, {108, 0, 54, 63}, {0, 63, 47, 54}, {57, 65, 52, 56}, {110, 63, 53, 54}, {0, 117, 56, 56}, {58, 123, 54, 53}, {115, 119, 53, 54}, {284, 0, 52, 63}, {229, 0, 54, 65}, {174, 0, 54, 63}, {289, 63, 52, 54}, {227, 65, 52, 56}, {173, 63, 53, 54}, {280, 117, 56, 56}, {224, 123, 54, 53}, {168, 119, 53, 54}}};
        levelUnlockFlags = new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        levelScores = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        difficultyFlags = new byte[]{0};
        tutorialFlags = new byte[]{1, 0, 0, 0};
        itemFlags = new byte[]{0, 0, 0, 0, 0};
        currentLevel = 0;
        bossDefeatFlags = new byte[]{0};
        collectibleFlags = new byte[]{0, 0};
        endingFlags = new byte[]{0};
        smsNumber = "13621620395";
    }
}