package jab.radar;

import jab.module.Module;
import jab.module.Radar;
import robocode.ScannedRobotEvent;

/**
 * 
 * @author Sara BENALLA
 * 
 *         Inspired of FactorLock
 *         <a href="http://old.robowiki.net/robowiki?Radar">FactorLock</a>
 * 			
 *  Point radar at the enemy's last seen position like LazyLock, 
 *  but use a factor to have a wider field of vision.
 *  
 */
public class FactorLock extends Radar {
	double absBearing;
	//> 2.0 will expand the lock area until the widest lock is achieved.
	//The larger FACTOR, the closer the behaviour approaches Infinity Lock.
	public static final double FACTOR = 2.1;
	public FactorLock(Module bot) {
		super(bot);
	}

	public void scan() {
		if (bot.getRadarTurnRemaining()== 0)
            bot.setTurnRadarRight(Double.POSITIVE_INFINITY);
	}

	public void onScannedRobot(ScannedRobotEvent e) {
		absBearing= e.getBearingRadians() + bot.getHeadingRadians();
	    bot.setTurnRadarRightRadians( FACTOR*
	         robocode.util.Utils.normalRelativeAngle(absBearing - bot.getRadarHeadingRadians()) );
	}

}
