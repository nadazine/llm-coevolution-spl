package jab.radar;

import jab.module.Module;
import jab.module.Radar;
import robocode.Event;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

/**
 * A perfect radar lock than scan a wide portion of the battlefield. 
 * It turns to follow the enemy but if the enemy escapes then the radar 
 * turn continuously to find the enemy again.
 * 
 * Credits
 * RadarBot by PEZ
 **/
public class WidthLock extends Radar {
	
	public WidthLock(Module bot) {
		super(bot);
	}

	private int timeSinceLastScan = 10;
	private double enemyAbsoluteBearing;
	
	public void scan(){
		timeSinceLastScan++;
		double radarOffset = Double.NEGATIVE_INFINITY;
		if (timeSinceLastScan < 3) {
			radarOffset = Utils
					.normalRelativeAngle(bot.getRadarHeadingRadians()
							- enemyAbsoluteBearing);
			radarOffset += Math.signum(radarOffset) * 0.2;
		}
		bot.setTurnRadarLeftRadians(radarOffset);
	}
	
	public void listen(Event e){
		if (e instanceof ScannedRobotEvent){
			if (!bot.isTeammate(((ScannedRobotEvent)e).getName())){
				enemyAbsoluteBearing = bot.getHeadingRadians() + ((ScannedRobotEvent)e).getBearingRadians();
				timeSinceLastScan = 0;
			}
		}
	}
	
}
