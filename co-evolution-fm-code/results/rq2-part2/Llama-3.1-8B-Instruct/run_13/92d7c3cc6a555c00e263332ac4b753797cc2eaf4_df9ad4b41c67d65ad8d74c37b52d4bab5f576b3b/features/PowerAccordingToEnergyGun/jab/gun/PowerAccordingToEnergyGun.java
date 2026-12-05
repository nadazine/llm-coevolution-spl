package jab.gun;

import jab.module.Gun;
import jab.module.Module;

/**
 * Choose power of bullets according to his own energy :
 * Fire low power bullets when energy is low and fire high power bullets when energy is high.
 * 
 * Wiki pages about fire : 
 * http://robowiki.net/wiki/Energy_Management
 * http://robowiki.net/wiki/Selecting_Fire_Power
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 */
public class PowerAccordingToEnergyGun extends Gun {

	public PowerAccordingToEnergyGun(Module bot) {
		super(bot);
	}

	public void fire() {
		if (bot.enemy != null) {
			
			/* choose bullet power */
			if (bot.getEnergy() > 50) {
				bot.bulletPower = 3.0;
			}
			else if (bot.getEnergy() <= 50 && bot.getEnergy() > 20) {
				bot.bulletPower = 2.0;
			}
			else if (bot.getEnergy() <= 20 && bot.getEnergy() > 10) {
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
