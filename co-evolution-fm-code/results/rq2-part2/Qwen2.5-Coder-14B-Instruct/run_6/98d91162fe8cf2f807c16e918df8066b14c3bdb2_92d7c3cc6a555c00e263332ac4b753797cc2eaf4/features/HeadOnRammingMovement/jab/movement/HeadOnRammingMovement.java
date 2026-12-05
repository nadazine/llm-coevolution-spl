package jab.movement;

import java.awt.geom.Point2D;

import jab.module.Module;
import jab.module.Movement;


/**
 * Your bot moves towards you last saw the enemy.
 * 
 * Wiki pages about this feature : 
 * http://robowiki.net/wiki/Ramming_Movement
 * http://robowiki.net/wiki/Head-On_Targeting
 * 
 * @author	<a href="mailto:morvanlassauzay@gmail.com">Morvan Lassauzay</a>
 */
public class HeadOnRammingMovement extends Movement {

	public HeadOnRammingMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy != null) 		
			goTo(bot.enemy.x, bot.enemy.y);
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
