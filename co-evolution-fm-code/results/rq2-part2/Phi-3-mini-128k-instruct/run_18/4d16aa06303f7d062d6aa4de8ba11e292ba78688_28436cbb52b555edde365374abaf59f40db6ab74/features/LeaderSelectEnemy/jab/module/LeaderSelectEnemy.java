public class LeaderSelectEnemy extends SelectEnemy { private BotInfo lastLeaderBot;
			public LeaderSelectEnemy(Module bot) { super(bot); }
			public void select() {
				BotInfo candidate = bot.leader;
				if (candidate != null && (lastLeaderBot == null || candidate.c2_lvl > lastLeaderBot.c2_lvl)) {
					lastLeaderBot = candidate;
				}
				bot.enemy = (lastLeaderBot != null) ? lastLeaderBot : Modules.newEmptyBot(bot, bot.botsInfo.get(EnemyBot.class));
			}
          }