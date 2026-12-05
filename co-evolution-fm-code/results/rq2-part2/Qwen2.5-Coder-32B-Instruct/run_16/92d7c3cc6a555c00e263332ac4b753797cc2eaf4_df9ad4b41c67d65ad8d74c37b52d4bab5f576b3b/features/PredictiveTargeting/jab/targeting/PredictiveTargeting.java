
package jab.targeting;   


import jab.module.Module;
import java.awt.geom.Point2D;
import jab.module.Targeting;

/**
 * 
 * @author Hacene KASDI
 * 
 * this targeting behaviour allows turning the Gun to the predicted point 
 * Inspired from an AdvancedRobot as <code>PredictiveShooter</code> 
 *  
 *  we try to get the absolute bearing between our tank and the predicted location using 
 *  the absoluteBearing function above. We then find the difference between the 
 *  absolute bearing and the current gun heading and turn the gun, normalizing 
 *  the turn to take the shortest path there.
 *  
 *  @see <a href="http://mark.random-article.com/robocode/improved_targeting.html">PredictiveTargeting</code>
 *
 */
public  class  PredictiveTargeting  extends Targeting {
	
	public PredictiveTargeting(Module bot) {
		super(bot);
	}

	/**

 Distance = Rate x Time
 *  
	Using D = 	RxT we can figure out how long it will take a bullet to get there.
    
    Distance	: 		can be found by calling enemy.getDistance()
    Rate		: 		A bullet travels at a rate of 20 - firepower * 8 
    					( the number 8 its the max firepower).
    Time		: 		we can compute the time by solving for it: D = RxT --> T = D/R 
 *  
	 */
	public void target() {
		if (bot.enemy != null) {
			
			// calculate firepower based on distance
			double firePower = Math.min(400 / bot.enemy.distance, 5);
			// calculate speed of bullet
			double bulletSpeed = 20 - firePower * 8;
			// distance = rate * time, solved for time
			long time = (long)(bot.enemy.distance / bulletSpeed);
			// calculate gun turn to predicted x,y location
			double futureX = getFutureX(time);
			double futureY = getFutureY(time);
			double absDeg  = absoluteBearing(bot.getX(), bot.getY(), futureX, futureY);
	
			// turn the gun to the predicted x,y location
			bot.setTurnGunRight(normalizeBearing(absDeg - bot.getGunHeading()));

			System.out.println("FUTURE X Y :"+futureX+"   "+futureY+"  time "+time);
			
	}
	}

	private double normalizeBearing(double angle) {
		while (angle >  180) angle -= 360;
		while (angle < -180) angle += 360;
		return angle;
	}
	
	private double getFutureX(long time) {
		return bot.enemy.x + Math.sin(Math.toRadians(bot.enemy.bearingRadians)) * bot.enemy.velocity * time;
	}
	
	private double getFutureY(long time) {
		return bot.enemy.y + Math.cos(Math.toRadians(bot.enemy.bearingRadians)) * bot.enemy.velocity * time;
	}
	
	// computes the absolute bearing between two points
	private double absoluteBearing(double x1, double y1, double x2, double y2) {
			
		double xo = x2-x1;
			double yo = y2-y1;
			double hyp = Point2D.Double.distance(x1, y1, x2, y2);
			double arcSin = Math.toDegrees(Math.asin(xo / hyp));
			double bearing = 0;

			if (xo > 0 && yo > 0) { // both pos: lower-Left
				bearing = arcSin;
			} else if (xo < 0 && yo > 0) { // x neg, y pos: lower-right
				bearing = 360 + arcSin; // arcsin is negative here, actually 360 - ang
			} else if (xo > 0 && yo < 0) { // x pos, y neg: upper-left
				bearing = 180 - arcSin;
			} else if (xo < 0 && yo < 0) { // both neg: upper-right
				bearing = 180 - arcSin; // arcsin is negative here, actually 180 + ang
			}

			return bearing;
		}



}
