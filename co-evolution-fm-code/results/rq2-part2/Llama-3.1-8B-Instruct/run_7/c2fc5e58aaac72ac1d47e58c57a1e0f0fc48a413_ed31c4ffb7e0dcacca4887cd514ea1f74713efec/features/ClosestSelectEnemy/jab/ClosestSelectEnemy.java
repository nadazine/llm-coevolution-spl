package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class ClosestSelectEnemy extends SelectEnemy {

	@Override
	public ClosestSelectEnemy(Module bot) {
		super(bot, SelectEnemy.Strategy.BASED_ON_CLOSEST); // Changed the strategy for this feature
	}

	@Override
	public void select() {
		Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
		double minDistance = Double.MAX_VALUE;
		BotInfo selected = null;
		while (iterator.hasNext()) {
			BotInfo e = iterator.next();
		tif ((! e.teammate) && minDistance > e.distance) {
				selected = e;
				minDistance = e.distance;
			}
		}
		bot.enemy = selected;
	}

}