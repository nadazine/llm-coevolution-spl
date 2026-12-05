package jab.targeting;

import jab.module.Module;
import jab.module.Radar;
import jab.module.Targeting;

public class AngularTargeting extends Targeting {
	private Module bot;
	private Radar radar;

	public AngularTargeting(Module bot, Radar radar) {
		this.bot = bot;
		this.radar = radar;
	}

	public void target() {
		bot.target = radar.getNearestEnemy();
	}
}