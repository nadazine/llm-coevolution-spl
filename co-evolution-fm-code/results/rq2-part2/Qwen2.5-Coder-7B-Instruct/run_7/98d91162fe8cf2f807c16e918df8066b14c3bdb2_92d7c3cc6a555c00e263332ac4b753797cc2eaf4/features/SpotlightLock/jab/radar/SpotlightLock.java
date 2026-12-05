package jab.radar;

import jab.module.Module;
import jab.module.Radar;
import robocode.ScannedRobotEvent;

/**
 * 
 * @author Sara BENALLA
 * 
 *         Inspired of SpotlightLock
 *         <a href="http://old.robowiki.net/robowiki?Radar">SpotlightLock</a>
 * 
 * Keeps a lock just wide enough to keep the enemy bathed in your radar.
 * 
 */
public class SpotlightLock extends Radar {

	// Keeps a lock just wide enough to keep the enemy bathed in your radar.
	double radarTurn = 0.0;

	public SpotlightLock(Module bot) {
		super(bot);
	}

	public void scan() {
		bot.setTurnRadarRightRadians(Double.POSITIVE_INFINITY);
	}

	public void onScannedRobot(ScannedRobotEvent e) {
		radarTurn = robocode.util.Utils
				.normalRelativeAngle(e.getBearingRadians() + bot.getHeadingRadians() - bot.getRadarHeadingRadians());
		radarTurn = radarTurn + Math.signum(radarTurn * Math.atan(bot.getWidth() / e.getDistance()));
		bot.setTurnRadarRightRadians(radarTurn);
		

	}

}
