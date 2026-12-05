package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import robocode.Rules;


/**
	Fire bullet with a minimum power.
	This feature is for BulletShielding.
 */
public class MinimumPowerGun extends Gun {

	public MinimumPowerGun(Module bot) {
		super(bot);
	}

	public void fire() {
		if (bot.enemy != null) {
			bot.bulletPower = Rules.MIN_BULLET_POWER;
		}
	}
}
