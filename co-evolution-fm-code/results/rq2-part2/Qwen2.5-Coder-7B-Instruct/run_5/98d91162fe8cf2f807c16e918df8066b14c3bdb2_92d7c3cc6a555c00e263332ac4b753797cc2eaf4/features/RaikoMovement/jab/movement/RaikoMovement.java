package jab.movement;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import jab.module.Module;  
import jab.module.Movement;

/*
 	Turn around the enemy and flee the guns.
 */


public class RaikoMovement extends Movement {

	static final double BEST_DISTANCE = 525;
	static double circleDir = 1, enemyFirePower, enemyEnergy;

	public RaikoMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy!=null) {
			Point2D.Double robotLocation = new Point2D.Double(bot.getX(), bot.getY());
			double theta;
			double enemyAbsoluteBearing = bot.getHeadingRadians() + bot.enemy.bearingRadians;
			double enemyDistance = bot.enemy.distance;
			//Point2D.Double enemyLocation = projectMotion(robotLocation, enemyAbsoluteBearing, enemyDistance);

			if ((enemyEnergy -= bot.enemy.energy) >= 0.1 && enemyEnergy <= 3.0) {
				enemyFirePower = enemyEnergy;
			}

			enemyEnergy = bot.enemy.energy;

			Rectangle2D.Double BF = new Rectangle2D.Double(18, 18, 764, 564);

			Point2D.Double newDestination;

			double distDelta = 0.02 + Math.PI/2 + (enemyDistance > BEST_DISTANCE  ? -.1 : .5);

			while (!BF.contains(newDestination = projectMotion(robotLocation, enemyAbsoluteBearing + circleDir*(distDelta-=0.02), 170)));

			theta = 0.5952*(20D - 3D*enemyFirePower)/enemyDistance;
			if ((Math.random() > Math.pow(theta, theta)) || distDelta < Math.PI/5 || (distDelta < Math.PI/3.5 && enemyDistance < 400)) {
				circleDir = -circleDir;
			}

			theta = absoluteBearing(robotLocation, newDestination) - bot.getHeadingRadians();
			bot.setAhead(Math.cos(theta)*100);
			bot.setTurnRightRadians(Math.tan(theta));
		}
	}

	private static Point2D.Double projectMotion(Point2D.Double loc, double heading, double distance){
		return new Point2D.Double(loc.x + distance*Math.sin(heading), loc.y + distance*Math.cos(heading));			
	}

	private static double absoluteBearing(Point2D.Double source, Point2D.Double target) {
		return Math.atan2(target.x - source.x, target.y - source.y);
	}

}
