package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class AngularTargeting extends Targeting {
		
	/**
	 * A truly simple Targeting method which in Gouldingi is implemented like this:
	 * Multiply the bearing delta (bd) between two consecutive scans by a factor (F)
	 * Fire a bullet and registrer an event which keeps information about: - old
	 * enemy location (oel) - old robot location (orl) - time of fire (tof) - bullet
	 * speed (bs) - F - bd
	 * 
	 * In the test() method of this event check for when the distance bullet -> orl
	 * (using bs, getTime() and tof) is greater than or equal to the distance
	 * current enemy location -> orl. When it is: - Take the difference in bearing
	 * between orl -> oel and orl -> current enemy location. Let's call this bearing
	 * delta BD - Calculate the factor (f) that would have been needed to hit the
	 * enemy using bd (this is as simple as BD/bd). - Update F so that f becomes
	 * "part" of it. (I use Paul Evans' function rollingAvg() for this. Read about
	 * it on http://www.sandbox.dial.pipex.com/robocode/guessfactor.shtml)
	 * Deregister the event
	 * 
	 * * Wiki pages about this feature : http://old.robowiki.net/robowiki?AngularTargeting/Factored
	 * 
	 * @author Sara BENALLA
	 * @author Wissem CHEROUANA
	 * 
	 */
	
		private static double deltaBearing = 0.0;
		private static Rectangle2D fieldRectangle;
		private static double enemyDistance;
		private static Point2D location = new Point2D.Double();
		private static Point2D impactLocation = new Point2D.Double();
	    private static Point2D oldLocation = new Point2D.Double();
	    private static Point2D enemyLocation = new Point2D.Double();
	    private static Point2D oldEnemyLocation = new Point2D.Double();
	    private static double absoluteBearing;
	    private static double meanAngularFactorLeft = 9.0;
	    private static double meanAngularFactorStraight = 1.0;
	    private static double meanAngularFactorRight = 9.0;
	    private static double meanOffsetFactorLeft = 0.0;
	    private static double meanOffsetFactorStraight = 0.0;
	    private static double meanOffsetFactorRight = 0.0;
	    private static double[] gunFactorLeft = new double[2];
	    private static double[] gunFactorStraight = new double[2];
	    private static double[] gunFactorRight = new double[2];
	    private static int wins;
	    


	    
	    
	public AngularTargeting(Module bot) {
		super(bot);
	}

	public void target() {
		if (bot.enemy != null) {
			enemyLocation.setLocation(bot.enemy.x,bot.enemy.y);
			oldLocation.setLocation(location);
			location.setLocation(bot.getX(), bot.getY());
			oldEnemyLocation.setLocation(enemyLocation);
			absoluteBearing = bot.getHeadingRadians() + bot.enemy.bearingRadians;
			enemyDistance = bot.enemy.distance;
			toLocation(absoluteBearing, enemyDistance, location, enemyLocation);
			// besoin de la taille du terrain !!
			fieldRectangle = new Rectangle2D.Double(0, 0 , bot.getBattleFieldWidth(), bot.getBattleFieldHeight());
			deltaBearing= rollingAvg(deltaBearing, absoluteBearing(oldLocation, enemyLocation) - absoluteBearing(oldLocation, oldEnemyLocation), 5, 1);
			System.out.println(" le bearing " + deltaBearing);
			double absoluteBearing = absoluteBearing(location,enemyLocation);
			// calculer la distance entre le robot et l'enemie
			double guessedDistance = location.distance(enemyLocation);
			double meanAngularFactor = meanAngularFactorStraight;
			double meanOffsetFactor = meanOffsetFactorStraight;
			double[] gunFactor = gunFactorStraight;
			
			    
			if (deltaBearing < -0.3) {
			
				System.out.println("delta bearing left"+deltaBearing);
			    meanAngularFactor = meanAngularFactorLeft;
			    meanOffsetFactor = meanOffsetFactorLeft;
			    gunFactor = gunFactorLeft;
			}
			else if (deltaBearing > 0.3) {
				System.out.println("delta bearing right"+deltaBearing);
			    meanAngularFactor = meanAngularFactorRight;
			    meanOffsetFactor = meanOffsetFactorRight;
			    gunFactor = gunFactorRight;
			}
			double guessedBearing;
			if (gunFactor[0] < gunFactor[1]) {
				System.out.println("n'entre jamais ici");
			    guessedBearing = guessedBearingAngular(absoluteBearing, deltaBearing, meanAngularFactor);
			}
			else {
			    guessedBearing = guessedBearingOffset(absoluteBearing, meanOffsetFactor);
			}
			toLocation(guessedBearing, guessedDistance,location,impactLocation);
			translateInsideField(impactLocation,1);
			guessedBearing = absoluteBearing(location,impactLocation);
			bot.setTurnGunRightRadians(robocode.util.Utils
					.normalRelativeAngle(guessedBearing - bot.getGunHeadingRadians()));
			//bot.setTurnGunRightRadians(robocode.util.Utils
			//.normalRelativeAngle(guessedBearing - bot.getGunHeadingRadians()));
		}
	}
	
	
	private double distance (double x1,double y1,double x2,double y2)
	{
	   return Math.sqrt(Math.pow((x1-x2),2)+Math.pow((y1-y2),2));
	}  
	
    private void toLocation(double angle, double length,Point2D sourceLocation, Point2D impactLocation) {
    	impactLocation.setLocation(sourceLocation.getX() + Math.sin(Math.toRadians(angle)) * length, sourceLocation.getY() + Math.cos(Math.toRadians(angle)) * length);
    }
	   
	    private static double guessedBearingAngular(double bearing, double delta, double diffFactor) {
	    	return bearing + delta * diffFactor;
	        }

	        private static double guessedBearingOffset(double bearing, double offsetFactor) {
	    	return bearing + offsetFactor;
	        }
	   
	     // gets the absolute bearing between to x,y coordinates
	        private double absoluteBearing(Point2D source, Point2D target) {
	        	return Math.toDegrees(Math.atan2(target.getX() - source.getX(), target.getY() - source.getY()));
	            }
	    	
		
			
			   private void translateInsideField(Point2D point,double margin) {
				   point.setLocation(Math.max(margin, Math.min(fieldRectangle.getWidth() - margin, point.getX())),
							Math.max(margin, Math.min(fieldRectangle.getHeight() - margin, point.getY())));
			   }
			   
			   public static double rollingAvg(double value, double newEntry, double n, double weighting ) {
					return (value*n + newEntry*weighting)/(n + weighting);
				    }
}
