package jab.selectEnemy;

import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

	public LastScannedSelectEnemy(Module bot) {
		super(bot);
	}

	@Override
	public void select() {
		if (bot.lastScannedEnemy != null) {
			bot.enemy = bot.lastScannedEnemy;
		}
	}
}