package jab.gun;

import jab.module.Gun;
import jab.module.Module;

/**
 * Choose power of bullets in proportion to the distance of the enemy :
 * Fire low power bullets at long distances and Fire high power bullets at short distances.
 * 
 * Wiki pages about fire : 
 * http://robowiki.net/wiki/Energy_Management
 * http://robowiki.net/wiki/Selecting_Fire_Power
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 */
public class DistancePowerGun extends Gun {

	public DistancePowerGun(Module bot) {
		super(bot);
	}

	public void fire() {
		if (bot.enemy != null) {
			
			/* choose bullet power */
			if (bot.enemy.distance <= 200) {
				bot.bulletPower = 3.0;
			}
			else if (bot.enemy.distance > 200 && bot.enemy.distance <= 400) {
				bot.bulletPower = 2.0;
			}
			else if (bot.enemy.distance > 400 && bot.enemy.distance <= 500) {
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
