package jab.gun;

import jab.module.Gun;
import jab.module.Module;
import robocode.Bullet;
import robocode.Rules;

/**
 * Fire a bullet with the maximum power when enemy is near.
 * 
 * A bullet is never fire with a power superior to enemy's energy
 * or your own energy is PowerPreserveEnergyGun is enabled.
 * 
 * Wiki pages about fire : 
 * http://robowiki.net/wiki/Energy_Management
 * http://robowiki.net/wiki/Selecting_Fire_Power
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 */
public class FireWhenEnemyCloseGun extends Gun {

	public static final int CONSIDER_CLOSE = 200;

	public FireWhenEnemyCloseGun(Module bot) {
		super(bot);
	}

	public void fire() {
		if (bot.enemy != null && bot.enemy.distance <= CONSIDER_CLOSE) {
			
			/* choose bullet power */
			if (bot.powerPreserveEnergy)
				bot.bulletPower = Math.min(Rules.MAX_BULLET_POWER, 
									   Math.min(bot.enemy.energy, bot.getEnergy() - 0.01));
			else
				bot.bulletPower = Math.min(Rules.MAX_BULLET_POWER, bot.enemy.energy);
		} else {
			bot.bulletPower = 0;
		}
	}

}
