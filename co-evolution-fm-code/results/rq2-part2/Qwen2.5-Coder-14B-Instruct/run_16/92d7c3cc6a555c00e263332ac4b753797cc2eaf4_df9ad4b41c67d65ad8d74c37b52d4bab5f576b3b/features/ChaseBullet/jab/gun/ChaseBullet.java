package jab.gun;

import jab.module.Gun;
import jab.module.Module;

/**
 * ChaseBullets is a system by which multiple bullets are fired so 
 * that they will reach the distance of the enemy robot simultaneously, 
 * thereby hopefully increasing the chance to hit, adding to the damage 
 * done, or confusing the enemy's movement.
 * 
 */
public class ChaseBullet extends Gun {

	double turns;
	double time;

	public ChaseBullet(Module bot) {
		super(bot);
	}

	public void fire(){
		if (bot.enemy != null) {
			double absoluteBearing = bot.enemy.bearingRadians + bot.getHeadingRadians();
			double distance = bot.enemy.distance;
			bot.setTurnRightRadians(robocode.util.Utils.normalRelativeAngle(absoluteBearing - bot.getGunHeadingRadians()));
			turns -= bot.getTime() - time;
			time = bot.getTime();
			if (turns <= 0) {
				time = bot.getTime();
				turns = distance / 11;
				bot.setFire(3);
			} 
			else {
				bot.bulletPower = (distance / turns - 20) / -3;
			}
		}
	}

}
