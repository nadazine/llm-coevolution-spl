package jab.gun;

import jab.module.Gun;
import jab.module.Module;

/**
 * Choose power of bullets according to enemy energy :
 * Fire low power bullets when enemy energy is low and Fire high power bullets when enemy energy is high.
 * This reduces the chances of an enemy making a comeback due to you wasting all of your energy trying
 * to hit them when they had low energy.
 * 
 * Wiki pages about fire : 
 * http://robowiki.net/wiki/Energy_Management
 * http://robowiki.net/wiki/Selecting_Fire_Power
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 */

public class PowerAccordingToEnemyEnergyGun extends Gun {

	public PowerAccordingToEnemyEnergyGun(Module bot) {
		super(bot);
	}

	public void fire() {
		if (bot.enemy != null) {
			
			/* choose bullet power */
			if (bot.enemy.energy > 50) {
				bot.bulletPower = 3.0;
			}
			else if (bot.enemy.energy <= 50 && bot.enemy.energy > 20) {
				bot.bulletPower = 2.0;
			}
			else if (bot.enemy.energy <= 20 && bot.enemy.energy > 10) {
				bot.bulletPower = 1.5;
			}
			else {
				bot.bulletPower = 1;
			}
		} 
		else {
			bot.bulletPower = 0;
		}
	}
	
}
