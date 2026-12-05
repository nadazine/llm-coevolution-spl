package jab.radar;

import jab.module.Module;
import jab.module.Radar;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

/**
 *
 * @author Sara BENALLA
 * 
 *         Inspired of TurnMultiplierLock
 *         <a href="http://robowiki.net/wiki/One_on_One_Radar">TurnMultiplierLock</a>
 *         
 * Point the radar at the enemy's last known location.        
 * 
 */
public class TurnMultiplierLock extends Radar {

	double radarTurn=0.0;
	public TurnMultiplierLock(Module bot) {
		super(bot);
	}

	public void scan() {
		if(bot.enemy != null) {
			radarTurn = bot.getHeadingRadians() + bot.enemy.bearingRadians - bot.getRadarHeadingRadians();
			System.out.println(radarTurn);
			bot.setTurnRadarRightRadians(robocode.util.Utils.normalRelativeAngle(radarTurn));
		}
	}

}
