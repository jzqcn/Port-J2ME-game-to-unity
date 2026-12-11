using System;

namespace Xiyangyang.Core
{
    /// <summary>
    /// 1:1 移植 java_layer/src/com/xy/GameEntity.java。
    /// 所有坐标都是 int 定点（pos/target 用 <<10），sin/atan 查表也逐字照搬，
    /// 因为 BOSS 的移动轨迹完全依赖这套查表整数运算，换成浮点就会跑偏。
    /// </summary>
    public class GameEntity
    {
        private static readonly int[] SinTable = { 0, 4, 8, 13, 17, 22, 26, 31, 35, 40, 44, 49, 53, 58, 62, 66, 71, 75, 80, 84, 89, 93, 98, 102, 107, 111, 115, 120, 124, 129, 133, 138, 142, 146, 151, 155, 160, 164, 169, 173, 177, 182, 186, 191, 195, 199, 204, 208, 212, 217, 221, 225, 230, 234, 239, 243, 247, 252, 256, 260, 265, 269, 273, 277, 282, 286, 290, 295, 299, 303, 307, 312, 316, 320, 324, 329, 333, 337, 341, 346, 350, 354, 358, 362, 366, 371, 375, 379, 383, 387, 391, 395, 400, 404, 408, 412, 416, 420, 424, 428, 432, 436, 440, 444, 448, 452, 456, 460, 464, 468, 472, 476, 480, 484, 488, 492, 496, 500, 504, 508, 511, 515, 519, 523, 527, 531, 535, 538, 542, 546, 550, 553, 557, 561, 565, 568, 572, 576, 579, 583, 587, 590, 594, 598, 601, 605, 609, 612, 616, 619, 623, 626, 630, 633, 637, 640, 644, 647, 651, 654, 658, 661, 665, 668, 671, 675, 678, 681, 685, 688, 691, 695, 698, 701, 704, 708, 711, 714, 717, 720, 724, 727, 730, 733, 736, 739, 742, 745, 748, 751, 754, 757, 760, 763, 766, 769, 772, 775, 778, 781, 784, 787, 790, 792, 795, 798, 801, 804, 806, 809, 812, 815, 817, 820, 823, 825, 828, 831, 833, 836, 838, 841, 843, 846, 848, 851, 853, 856, 858, 861, 863, 866, 868, 870, 873, 875, 877, 880, 882, 884, 886, 889, 891, 893, 895, 897, 899, 902, 904, 906, 908, 910, 912, 914, 916, 918, 920, 922, 924, 926, 928, 929, 931, 933, 935, 937, 939, 940, 942, 944, 946, 947, 949, 951, 952, 954, 955, 957, 959, 960, 962, 963, 965, 966, 968, 969, 971, 972, 973, 975, 976, 977, 979, 980, 981, 983, 984, 985, 986, 987, 989, 990, 991, 992, 993, 994, 995, 996, 997, 998, 999, 1000, 1001, 1002, 1003, 1004, 1005, 1006, 1006, 1007, 1008, 1009, 1009, 1010, 1011, 1012, 1012, 1013, 1014, 1014, 1015, 1015, 1016, 1016, 1017, 1017, 1018, 1018, 1019, 1019, 1020, 1020, 1020, 1021, 1021, 1021, 1022, 1022, 1022, 1022, 1023, 1023, 1023, 1023, 1023, 1023, 1023, 1023, 1023, 1023, 1024 };

        private static readonly int[] AtanTable = { 0, 4, 8, 13, 17, 22, 26, 31, 35, 40, 44, 49, 53, 58, 62, 67, 71, 76, 80, 85, 89, 94, 98, 103, 107, 112, 116, 121, 125, 130, 134, 139, 143, 148, 153, 157, 162, 166, 171, 175, 180, 185, 189, 194, 199, 203, 208, 212, 217, 222, 227, 231, 236, 241, 245, 250, 255, 260, 264, 269, 274, 279, 283, 288, 293, 298, 303, 308, 313, 317, 322, 327, 332, 337, 342, 347, 352, 357, 362, 367, 372, 377, 382, 387, 393, 398, 403, 408, 413, 418, 424, 429, 434, 439, 445, 450, 455, 461, 466, 472, 477, 482, 488, 493, 499, 504, 510, 516, 521, 527, 533, 538, 544, 550, 555, 561, 567, 573, 579, 585, 591, 597, 603, 609, 615, 621, 627, 633, 639, 646, 652, 658, 664, 671, 677, 684, 690, 697, 703, 710, 717, 723, 730, 737, 743, 750, 757, 764, 771, 778, 785, 792, 800, 807, 814, 821, 829, 836, 844, 851, 859, 866, 874, 882, 890, 898, 905, 913, 922, 930, 938, 946, 954, 963, 971, 980, 988, 997, 1006, 1015, 1023, 1032, 1042, 1051, 1060, 1069, 1079, 1088, 1098, 1107, 1117, 1127, 1137, 1147, 1157, 1167, 1177, 1188, 1198, 1209, 1220, 1231, 1242, 1253, 1264, 1275, 1287, 1298, 1310, 1322, 1334, 1346, 1358, 1371, 1383, 1396, 1409, 1422, 1435, 1448, 1462, 1476, 1489, 1503, 1518, 1532, 1547, 1561, 1576, 1591, 1607, 1622, 1638, 1654, 1671, 1687, 1704, 1721, 1738, 1755, 1773, 1791, 1809, 1828, 1847, 1866, 1885, 1905, 1925, 1946, 1967, 1988, 2009, 2031, 2053, 2076, 2099, 2122, 2146, 2171, 2195, 2221, 2246, 2273, 2299, 2327, 2355, 2383, 2412, 2441, 2472, 2502, 2534, 2566, 2599, 2633, 2667, 2702, 2738, 2775, 2813, 2852, 2891, 2932, 2973, 3016, 3060, 3105, 3151, 3198, 3247, 3297, 3349, 3402, 3456, 3513, 3571, 3630, 3692, 3755, 3821, 3889, 3959, 4032, 4107, 4184, 4265, 4348, 4435, 4525, 4618, 4716, 4817, 4923, 5033, 5147, 5268, 5393, 5525, 5662, 5807, 5959, 6119, 6287, 6465, 6653, 6851, 7062, 7286, 7524, 7778, 8049, 8339, 8651, 8987, 9350, 9742, 10169, 10634, 11144, 11704, 12323, 13011, 13779, 14643, 15623, 16742, 18033, 19539, 21318, 23453, 26062, 29323, 33515, 39104, 46929, 58664, 78223, 117338, 234681 };

        public int posX;
        public int posY;
        private int _targetX;
        private int _targetY;
        private int _speed;
        private int _velX;
        private int _velY;

        public short screenX;
        public short screenY;
        public short drawX;
        public short drawY;

        public sbyte currentAction;
        private sbyte _nextAction = 100;
        public short actionTick;

        public GameEntity()
        {
            currentAction = 100;
            SetPosition(-200, -200);
            SetSpeed(1024);
            actionTick = 0;
        }

        private static int Sin(int angle)
        {
            while (angle < 0) angle += 1440;
            while (angle >= 1440) angle -= 1440;
            if (angle <= 360) return SinTable[angle];
            if (angle <= 720) return SinTable[720 - angle];
            if (angle <= 1080) return -SinTable[angle - 720];
            return -SinTable[1440 - angle];
        }

        public virtual void OnUpdate() { }

        public void SetAction(sbyte action) => _nextAction = action;

        public virtual void Reset(sbyte action) { }

        public virtual void OnHit(sbyte action) { }

        public virtual void Draw(Graphics graphics) { }

        public void Update()
        {
            if (currentAction != _nextAction)
            {
                actionTick = 0;
                currentAction = _nextAction;
                Reset(currentAction);
            }
            OnHit(currentAction);
            actionTick = (short)(actionTick + 1);
            screenX = (short)Level.WorldToScreenX(posX >> 10);
            screenY = (short)Level.WorldToScreenYScale(posY >> 10);
            drawX = screenX;
            drawY = (short)Level.WorldToScreenY(screenY);
        }

        public virtual int CheckCollision() => -1;

        public void SetPosition(int x, int y)
        {
            _targetX = posX = x << 10;
            _targetY = posY = y << 10;
        }

        public void SetTarget(int x, int y)
        {
            _targetX = x << 10;
            _targetY = y << 10;
            CalcVelocity();
        }

        public void SetSpeed(int speed)
        {
            _speed = speed;
            CalcVelocity();
        }

        private void CalcVelocity()
        {
            if (posX == _targetX && posY == _targetY)
            {
                _velX = 0;
                _velY = 0;
                return;
            }

            int dx = _targetX - posX;
            int dy = _targetY - posY;
            int angle;

            if (dx == 0)
            {
                angle = dy == 0 ? 0 : (dy > 0 ? 360 : 1080);
            }
            else
            {
                int absDx = dx < 0 ? -dx : dx;
                int absDy = dy < 0 ? -dy : dy;
                int slope = (absDy << 10) / absDx;
                int atanIndex;

                if (slope >= AtanTable[359]) atanIndex = 359;
                else if (slope <= AtanTable[0]) atanIndex = 0;
                else
                {
                    int low = 0;
                    int high = 359;
                    atanIndex = 0;
                    while (low < high)
                    {
                        int mid = (low + high) >> 1;
                        if (mid == low || mid == high)
                        {
                            atanIndex = mid;
                            break;
                        }
                        if (AtanTable[mid] == slope)
                        {
                            atanIndex = mid;
                            break;
                        }
                        if (AtanTable[mid] > slope) high = mid;
                        else low = mid;
                    }
                }

                if (dx < 0) angle = dy < 0 ? atanIndex + 720 : 720 - atanIndex;
                else if (dy < 0) angle = 1440 - atanIndex;
                else angle = atanIndex;
            }

            _velX = _speed * Sin(360 - angle) >> 10;
            _velY = _speed * Sin(angle) >> 10;
            if (_velX == 0) posX = _targetX;
            if (_velY == 0) posY = _targetY;
        }

        public bool HasReachedTarget()
        {
            if (posX == _targetX && posY == _targetY) return true;

            posX += _velX;
            posY += _velY;

            if (_velX < 0)
            {
                if (posX < _targetX) posX = _targetX;
            }
            else if (posX > _targetX) posX = _targetX;

            if (_velY < 0)
            {
                if (posY < _targetY) posY = _targetY;
            }
            else if (posY > _targetY) posY = _targetY;

            return false;
        }

        public static bool IsPlayerAttacking()
        {
            return Player.currentState == 5 || Player.currentState == 6 || Player.currentState == 8;
        }

        public static void HurtPlayer()
        {
            Player.JumpRight();
        }

        public void CheckPlayerStomp()
        {
            if (Player.currentState != 10) return;
            KnockbackPlayer();
        }

        /// <summary>设置玩家击退状态(11)。</summary>
        public static void KnockbackPlayer()
        {
            if (Player.currentState == 5 || Player.currentState == 6 || Player.currentState == 10 ||
                Player.currentState == 8)
            {
                Player.stateTimer = 0;
                Player.nextState = 11;
                Player.currentState = 11;
            }
        }

        public static bool IsProjectileOffScreen(Projectile proj)
        {
            int scaledY = Level.WorldToScreenYScale(proj.worldY);
            int screenY = Level.WorldToScreenY(scaledY);
            return screenY > GameConfig.ScreenHeight;
        }
    }
}
