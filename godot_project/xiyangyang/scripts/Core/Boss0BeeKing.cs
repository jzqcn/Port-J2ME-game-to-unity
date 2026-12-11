using Godot;

namespace Xiyangyang.Core
{
	/// <summary>
	/// 第 1 大关 BOSS：蜜蜂王（Java Boss0beeKing.java 的 1:1 移植）。
	/// 行为：从上方降下 → 左右巡逻，被踩掉血、踩到会反弹 → 血尽后上飘、恢复滚动。
	/// </summary>
	public sealed class Boss0BeeKing : Boss
	{
		private int attackTimer;
		private byte attackDir;
		private int animFrame;
		private byte state;

		private readonly Projectile[] projectiles = new Projectile[4];
		private int projectileSpawnTimer = 80;

		public Boss0BeeKing(int hp) : base(hp)
		{
			worldX = 64;
			worldY = -10;
			attackDir = 0;

			var image = GameRenderer.LoadPng("boss0");
			tileMap = new SpriteData();
			if (tileMap.Load("boss0.dat", new[] { 0 }, new int[0]))
			{
				tileMap.SetImage(0, image);
				renderer = new SpriteAnimator(tileMap);
				renderer.SetImages(new[] { image });
				renderer.SetDirection(0);
				renderer.SetNoLoop(false);   // 原版 a(true) = 循环
			}
			attackDir = 0;
		}

		public override void Update()
		{
			switch (state)
			{
				case 0:
					worldY = (short)(worldY + 2);
					if (worldY > 32) state = 1;
					break;

				case 1:
				{
					bool colliding = false;
					short[] rect = tileMap?.GetCollisionRect(0, renderer.GetFrame(), 0, 0, 0, 0, 0, 0, 0);
					if (rect != null
						&& Player.screenX > drawScreenX + rect[0]
						&& Player.screenX < drawScreenX + rect[0] + rect[2]
						&& Player.screenY > drawScreenY + rect[1]
						&& Player.screenY - Player.height < drawScreenY + rect[1] + rect[3])
					{
						colliding = true;
					}

					if (colliding)
					{
						if (Player.currentState == 5 || Player.currentState == 6)
						{
							Player.JumpRight();
							currentHp -= Player.maxHp;
							attackTimer = 0;
							renderer?.SetDirection(1);
							renderer?.SetNoLoop(false);
							state = 2;
						}
						else if (Player.currentState == 10)
						{
							Player.stateTimer = 0;
							Player.nextState = 11;
							Player.currentState = 11;
						}
					}

					MoveLeftRight();
					break;
				}

				case 2:
					++attackTimer;
					if (attackTimer > 20)
					{
						renderer?.SetDirection(0);
						renderer?.SetNoLoop(false);
						state = 1;
					}
					if (currentHp > 0)
					{
						MoveLeftRight();
						break;
					}
					animFrame = 0;
					Player.comboCount += 10000;
					state = 3;
					isFlashing = false;      // 原版 GameCanvas.isGameRunning = true
					SoundManager.PlaySound(11, 1);
					break;

				case 3:
					++animFrame;
					Player.isInvincible = true;
					for (int i = 0; i < projectiles.Length; ++i) projectiles[i] = null;
					if (animFrame > 20)
					{
						worldY = (short)(worldY - 1);
						if (worldY < -10) IsFinished = true;   // 原版 isScrolling = true
					}
					break;
			}

			// 定期放小蜜蜂（type 10，从左右两侧飞入）
			++projectileSpawnTimer;
			if (projectileSpawnTimer > 80)
			{
				for (int i = 0; i < projectiles.Length; ++i)
				{
					if (projectiles[i] != null) continue;
					int spawnY = GameRenderer.RandomInt(50, 80);
					int[] spawnXValues = { -30, -50, 128, 148 };
					int[] spawnYValues = { 108, 118, 10, 20 };
					int idx = GameRenderer.RandomInt(0, 3);
					projectiles[i] = new Projectile(spawnXValues[idx], spawnY, 10, spawnYValues[idx],
						Level.imgEffects[10]);
				}
				projectileSpawnTimer = 0;
			}

			for (int i = 0; i < projectiles.Length; ++i) projectiles[i]?.Update();

			for (int i = 0; i < projectiles.Length; ++i)
			{
				if (projectiles[i] == null) continue;
				int projScreenY = Level.WorldToScreenY(Level.WorldToScreenYScale(projectiles[i].worldY));
				if (projScreenY > GameConfig.ScreenHeight) projectiles[i] = null;
			}

			SyncScreens();
		}

		private void MoveLeftRight()
		{
			if (attackDir == 0)
			{
				worldX = (short)(worldX - 2);
				if (worldX < 25) attackDir = 1;
			}
			else
			{
				worldX = (short)(worldX + 2);
				if (worldX > 102) attackDir = 0;
			}
		}

		public override void Draw(Graphics g)
		{
			SyncScreens();
			g.SetClip(0, 0, GameConfig.ScreenWidth, GameConfig.ScreenHeight);
			renderer?.Draw(g, screenX, screenY);
			renderer?.Tick();

			for (int i = 0; i < projectiles.Length; ++i)
			{
				if (projectiles[i] == null) continue;
				projectiles[i].Draw(g);
				projectiles[i].DrawShadow(g);
			}

			// 受击时血条闪烁（原版 state==2 且 attackTimer 为奇数）
			bool flashing = state == 2 && attackTimer % 2 != 0;
			DrawHpBar(g, flashing);
		}
	}
}
