public class LastScannedSelectEnemy extends SelectEnemy { private BotInfo lastScannedBot;
			public LastScannedSelectEnemy(Module bot) { super(bot); }
			public void select() {
				BotInfo candidate = bot.enemy;
				if (candidate != null && (lastScannedBot == null || candidate.scannedTime > lastScannedBot.scannedTime)) {
					lastScannedBot = candidate;
				}
				bot.enemy = (lastScannedBot != null) ? lastScannedBot : Modules.newEmptyBot(bot, bot.botsInfo.get(EnemyBot.class));
			}
          }