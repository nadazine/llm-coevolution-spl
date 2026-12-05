package jab.movement;


import jab.module.Module; 
import jab.module.Movement;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
 

/**
 * The class <code>WallsSmoothing</code> implements a Movement Behavior for a bot 
 *
 * <p><strong>Description</strong></p>
 * 
 * The bot goes straight towards a wall, hits it, then goes around the battlefield along the walls.
 * Walls Smoothing Methods aim to avoid collisions with walls without needing to reverse direction is added. 
 * In other words, instead of reversing direction every time the bot would hit the wall, it will instead turn as
 * it approaches the wall, then move right along the wall.
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 * @author	<a href="mailto:sara.benalla.1992@gmail.com">Sara BENALLA</a>
 * 
 * <p>Inspired from <a href="http://robowiki.net/wiki/Walls_(robot)">WallsSmoothing</p>
 * <p>Inspired from <a href="http://robowiki.net/wiki/Wall_Smoothing">WallsSmoothing</p>
 */

public class WallsMovementWithWallSmoothing extends Movement {

	
	private static double WALL_STICK = 140;
	private java.awt.geom.Rectangle2D.Double _fieldRect ; 
	private double angle; 
	private double battleFieldHeight; 
	private double battleFieldWidth; 
	private double wallSmoothedDestinationPoint; 
	private Point2D.Double fastSmoothedDestinationPoint; 
	public WallsMovementWithWallSmoothing(Module bot) {
		super(bot);
	}

	public void move() {
		
		if (bot.enemy!=null)
		{
			battleFieldHeight = (int) bot.getBattleFieldHeight(); 
			battleFieldWidth = (int) bot.getBattleFieldWidth(); 
			_fieldRect = new java.awt.geom.Rectangle2D.Double(18, 18, battleFieldWidth-36, battleFieldHeight-36);
			
			wallSmoothedDestinationPoint = fastWallSmoothing(bot.getX(), bot.getY(), 120, 1, 1); 
						
			 //Point2D.Double location = new Point2D.Double(bot.getX(), bot.getY()); 
			 //Point2D.Double destination = new Point2D.Double(150, 150); 
			 //fastSmoothedDestinationPoint = FastExactWallSmoothing(location, destination, 1, WALL_STICK); 
			
			if (bot.getHeading() % 90 != 0) 
				bot.setTurnLeft(bot.getHeading() % 90);		
			
			bot.setAhead(wallSmoothedDestinationPoint);
			//goTo(fastSmoothedDestinationPoint.x, fastSmoothedDestinationPoint.y); 
			if (bot.getVelocity()==0)
				bot.setTurnRight(90);
		}
		
	}
	
	
	/**
	 * 
	 * @param x current X of the bot
	 * @param y current y of the bot 
	 * @param startAngle absolute angle that tank starts off moving - this is the angle
	 *   they will be moving at if there is no wall smoothing taking place.
	 * @param orientation = 1 if orbiting enemy clockwise, -1 if orbiting counter-clockwise
	 * @param smoothTowardEnemy = 1 if smooth towards enemy, -1 if smooth away
	 * @return the new wall smoothed destination point
	 */
 
	public double fastWallSmoothing(double x, double y, double startAngle,
		    int orientation, int smoothTowardEnemy) {
		 
		    angle = startAngle;
		 
		    angle += (4*Math.PI);
		 
		    double testX = bot.getX() + (Math.sin(angle) * WALL_STICK);
		    double testY = bot.getY() + (Math.cos(angle) * WALL_STICK);
		    double wallDistanceX = Math.min(bot.getX() - 18, battleFieldWidth - bot.getX() - 18);
		    double wallDistanceY = Math.min(bot.getY() - 18, battleFieldHeight - bot.getY() - 18);
		    double testDistanceX = Math.min(testX - 18, battleFieldWidth - testX - 18);
		    double testDistanceY = Math.min(testY - 18, battleFieldHeight - testY - 18);
		 
		    double adjacent = 0;
		    int g = 0; 
		 
		    while (!_fieldRect.contains(testX, testY) && g++ < 25) {
		        if (testDistanceY < 0 && testDistanceY < testDistanceX) {
		            // wall smooth North or South wall
		            angle = ((int)((angle + (Math.PI/2)) / Math.PI)) * Math.PI;
		            adjacent = Math.abs(wallDistanceY);
		        } else if (testDistanceX < 0 && testDistanceX <= testDistanceY) {
		            // wall smooth East or West wall
		            angle = (((int)(angle / Math.PI)) * Math.PI) + (Math.PI/2);
		            adjacent = Math.abs(wallDistanceX);
		        }
		 
		        // (1 / POSITIVE_INFINITY) in order to stay to stay closer to the wall ;)
		        angle += smoothTowardEnemy*orientation*
		            (Math.abs(Math.acos(adjacent/WALL_STICK)) + (0.005));
		 
		        testX = bot.getX() + (Math.sin(angle)*WALL_STICK);
		        testY = bot.getY() + (Math.cos(angle)*WALL_STICK);
		        testDistanceX = Math.min(testX - 18, battleFieldWidth - testX - 18);
		        testDistanceY = Math.min(testY - 18, battleFieldHeight - testY - 18);
		 
		    }
		 
		    return angle; 
		}
	
	
	
	/**
	 * This simple algorithm is based on the Pythagorean theorem. It usually requires 
	 * less than two iterations, and it returns a exact wall-smoothed destination point.
	 * 
	 * @param location the robot's current location point
	 * @param destination the destination the bot want to go to
	 * @param circleDirection 1 or -1, for clock-wise or counter-clockwise wall smoothing
	 * @param wallStick the length of the wall stick
	 * @return the new wall smoothed destination point
	 * 
	 */
	
	public Point2D.Double FastExactWallSmoothing(Point2D.Double location, 
			Point2D.Double destination, int circleDirection, double wallStick) {
	    Rectangle2D.Double battleField = new Rectangle2D.Double(18, 18, battleFieldWidth - 36, battleFieldHeight - 36);
	    Point2D.Double p = new Point2D.Double(destination.x, destination.y);
	    for (int i = 0; !battleField.contains(p) && i < 4; i++) {
	        if (p.x < 18) {
	            p.x = 18;
	            double a = location.x - 18;
	            p.y = location.y + circleDirection * Math.sqrt(wallStick * wallStick - a * a);
	        } else if (p.y > battleFieldHeight - 18) {
	            p.y = battleFieldHeight - 18;
	            double a = battleFieldHeight - 18 - location.y;
	            p.x = location.x + circleDirection * Math.sqrt(wallStick * wallStick - a * a);
	        } else if (p.x > battleFieldWidth - 18) {
	            p.x = battleFieldWidth - 18;
	            double a = battleFieldWidth - 18 - location.x;
	            p.y = location.y - circleDirection * Math.sqrt(wallStick * wallStick - a * a);
	        } else if (p.y < 18) {
	            p.y = 18;
	            double a = location.y - 18;
	            p.x = location.x - circleDirection * Math.sqrt(wallStick * wallStick - a * a);
	        }
	    }
	    return p;
	}
	
	private void goTo(double x, double y) {
		double dist = 20;
		double angle = Math.toDegrees(absbearing(bot.getX(), bot.getY(), x, y));
		double r = turnTo(angle);
		bot.setAhead(dist * r);
	}

	private int turnTo(double angle) {
		double ang;
		int dir;
		ang = normaliseBearing(bot.getHeading() - angle);
		if (ang > 90) {
			ang -= 180;
			dir = -1;
		} else if (ang < -90) {
			ang += 180;
			dir = -1;
		} else {
			dir = 1;
		}
		bot.setTurnLeft(ang);
		return dir;
	}

	private double normaliseBearing(double ang) {
		if (ang > Math.PI)
			ang -= 2 * Math.PI;
		if (ang < -Math.PI)
			ang += 2 * Math.PI;
		return ang;
	}

	private double getRange(double x1, double y1, double x2, double y2) {
		double xo = x2 - x1;
		double yo = y2 - y1;
		double h = Math.sqrt(xo * xo + yo * yo);
		return h;
	}

	// gets the absolute bearing between to x,y coordinates
	private double absbearing(double x1, double y1, double x2, double y2) {
		double xo = x2 - x1;
		double yo = y2 - y1;
		double h = getRange(x1, y1, x2, y2);
		if (xo > 0 && yo > 0) {
			return Math.asin(xo / h);
		}
		if (xo > 0 && yo < 0) {
			return Math.PI - Math.asin(xo / h);
		}
		if (xo < 0 && yo < 0) {
			return Math.PI + Math.asin(-xo / h);
		}
		if (xo < 0 && yo > 0) {
			return 2.0 * Math.PI - Math.asin(-xo / h);
		}
		return 0;
	}

}
