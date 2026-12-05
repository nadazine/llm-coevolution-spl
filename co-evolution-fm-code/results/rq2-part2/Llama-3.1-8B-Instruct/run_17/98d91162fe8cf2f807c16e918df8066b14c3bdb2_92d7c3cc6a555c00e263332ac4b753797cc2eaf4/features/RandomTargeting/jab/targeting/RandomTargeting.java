package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;
import robocode.Rules;
import robocode.util.Utils;


/**
 * A method of targeting that simply chooses a random angle among 
 * the angles that could possibly hit the opponent.
 * 
 * Wiki pages about this feature : 
 * http://robowiki.net/wiki/Random_Targeting
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 */
public class RandomTargeting extends Targeting {

	public RandomTargeting(Module bot) {
		super(bot);
	}

	public void target() {
		if (bot.enemy != null) {
			double targetAngle = bot.getHeadingRadians() + bot.enemy.bearingRadians;
		
			/* If the enemy is traveling in a circle around you, the maximum distance it can cover 
			 * before a bullet reaches it is enemy velocity / bullet velocity (in radians). 
			 * For example, a power 3.0 bullet fired at an enemy going at full speed should be fired at a 
			 * bearing offset between -8/11 and +8/11 (8 is the max velocity).
			 */
			double escapeAngle = Math.asin(8 / Rules.getBulletSpeed(bot.bulletPower));
			double randomAimOffset = -escapeAngle + Math.random() * 2 * escapeAngle;
		 
			double headOnTargeting = targetAngle - bot.getGunHeadingRadians();
			bot.setTurnGunRightRadians(Utils.normalRelativeAngle(headOnTargeting + randomAimOffset));
		}
	}
}
