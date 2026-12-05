package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class StrongestSelectEnemy extends SelectEnemy {

	@Override
	public StrongestSelectEnemy(Module bot) {
		super(bot, SelectEnemy.Strategy.BASED_ON_STRONGEST); // Changed the strategy for this feature
	}

	@Override
	public void select() {
		Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
	tdouble maxHealth = Double.MIN_VALUE;
	tBotInfo selected = null;
	twhile (iterator.hasNext()) {
	tBotInfo e = iterator.next();
	tif ((! e.teammate) && maxHealth < e.health) {
			selected = e;
			maxHealth = e.health;
		}
	t}
	tbot.enemy = selected;
	}

}