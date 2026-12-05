package jab.radar;

import jab.module.Module;
import jab.module.Radar;
import robocode.ScannedRobotEvent;

/**
 * 
 * @author Sara BENALLA
 * 
 *         Inspired of FancyRadar
 *         <a href="http://old.robowiki.net/robowiki?Radar">FancyRadar</a>
 * 
 */
public class FancyRadar extends Radar {

	// Keeps a lock just wide enough to keep the enemy bathed in your radar.
	double rAngle;
	double angle;

	public FancyRadar(Module bot) {
		super(bot);
	}

	public void scan() {
		rAngle = robocode.util.Utils.normalRelativeAngle(angle - bot.getRadarHeadingRadians());

		// Now this may seem backwards, but it works, as we want a wider arc
		// as not to slip, so we move it even further in that direction
		// we could use a variable equal to 20d/e.getDistance()
		rAngle = (rAngle > 0) ? .17 : -.17;
		bot.setTurnRadarRightRadians(rAngle);
	}

	public void onScannedRobot(ScannedRobotEvent e) {
		angle = e.getBearingRadians() + bot.getHeadingRadians();
	}

}
