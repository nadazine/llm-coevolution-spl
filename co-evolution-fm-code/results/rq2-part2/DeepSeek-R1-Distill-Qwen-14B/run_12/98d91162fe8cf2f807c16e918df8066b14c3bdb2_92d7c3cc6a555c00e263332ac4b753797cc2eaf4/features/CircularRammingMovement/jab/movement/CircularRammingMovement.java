package jab.movement;

import java.awt.geom.Point2D;

import robocode.util.*;
import jab.module.Module;
import jab.module.Movement;

/**
 * A method of ramming movement which assumes that the target will 
 * continue moving with the same turn rate and at the same speed.
 * 
 * Wiki pages about this feature : 
 * http://robowiki.net/wiki/Ramming_Movement
 * http://robowiki.net/wiki/Circular_Targeting
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 * Inspired from : CircularTargeting "RobocodeSPL/features/CircularTargeting"
 */
public class CircularRammingMovement extends Movement {

	public CircularRammingMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if(bot.enemy != null){
			double myX = bot.getX();
			double myY = bot.getY();
			double enemyX = bot.enemy.x;
			double enemyY = bot.enemy.y;
			double enemyHeading = bot.enemy.headingRadians;
			double oldEnemyHeading = bot.enemy.previousHeadingRadians;
			double enemyHeadingChange = enemyHeading - oldEnemyHeading;
			enemyHeadingChange = enemyHeadingChange / bot.enemy.timeSinceLastScan;
			double enemyVelocity = bot.enemy.velocity;
	
			double deltaTime = 0; // number of tics
			double battleFieldHeight = bot.getBattleFieldHeight(),battleFieldWidth = bot.getBattleFieldWidth();
			double predictedX = enemyX, predictedY = enemyY;
			/* compute the movement of enemy during the bot moves to the enemy. 
			   It's a simulation, not a real movement at this time. 
			   7 = bot's velocity */
			while((++deltaTime) * 6 < Point2D.Double.distance(myX, myY, predictedX, predictedY)){		
				predictedX += Math.sin(enemyHeading) * enemyVelocity;
				predictedY += Math.cos(enemyHeading) * enemyVelocity;
				enemyHeading += enemyHeadingChange;
				if(	predictedX < 18.0 
					|| predictedY < 18.0
					|| predictedX > battleFieldWidth - 18.0
					|| predictedY > battleFieldHeight - 18.0){
	
					predictedX = Math.min(Math.max(18.0, predictedX), 
					    battleFieldWidth - 18.0);	
					predictedY = Math.min(Math.max(18.0, predictedY), 
					    battleFieldHeight - 18.0);
					break;
				}
			}
			
			/* Move bot towards the predicted position of enemy */
			goTo(predictedX, predictedY);
		}
	}
	
	/**
	 * Move towards an x and y coordinate
	 * 
	 * @param x
	 * @param y
	 */
	private void goTo(double x, double y) {
		double dist = 20;
		double angle = Math.toDegrees(absbearing(bot.getX(), bot.getY(), x, y));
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

		if (Math.abs(ang) >= Math.PI / 4)
			bot.setMaxVelocity(6);
		else
			bot.setMaxVelocity(8);

		bot.setAhead(dist * dir);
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

	// returns the distance between two x,y coordinates
	private double getRange(double x1, double y1, double x2, double y2) {
		double xo = x2 - x1;
		double yo = y2 - y1;
		double h = Math.sqrt(xo * xo + yo * yo);
		return h;
	}

	// if a bearing is not within the -pi to pi range, alters it to provide the
	// shortest angle
	private double normaliseBearing(double ang) {
		if (ang > Math.PI)
			ang -= 2 * Math.PI;
		if (ang < -Math.PI)
			ang += 2 * Math.PI;
		return ang;
	}
}
