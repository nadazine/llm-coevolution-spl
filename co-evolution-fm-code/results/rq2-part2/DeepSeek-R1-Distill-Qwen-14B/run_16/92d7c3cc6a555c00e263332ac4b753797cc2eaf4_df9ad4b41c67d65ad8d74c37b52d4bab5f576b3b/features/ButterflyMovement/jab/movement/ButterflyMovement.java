package jab.movement;

import java.awt.geom.Point2D;

import robocode.util.*;
import jab.module.Module;
import jab.module.Movement;

/**
 * 
 * @author Sara BENALLA
 * @author Wissem CHEROUANA
 *
 *      This type of movement is all about WaveSurfing. It's the result of
 *      letting the Pugilist movement grow out of its MiniBot constraints
 *      @see <a href="http://old.robowiki.net/robowiki?Pugilist">Pugilist</a>
 *      and @see <a href="http://old.robowiki.net/robowiki?CassiusClay/Butterfly">Butterfly</a>
 * 
 */

public class ButterflyMovement extends Movement {

	public ButterflyMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy != null) {
			double myX = bot.getX();
			double myY = bot.getY();
			double enemyX = bot.enemy.x;
			double enemyY = bot.enemy.y;

			double newHeading = absbearing(myX, myY, enemyX, enemyY);
			double oldHeading = bot.getHeadingRadians();
			bot.setAhead(backAsFrontDirection(newHeading, oldHeading) * 50);
			bot.setTurnRightRadians(backAsFrontTurn(newHeading, oldHeading));
		}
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

	public static double backAsFrontTurn(double newHeading, double oldHeading) {
		return Math.tan(newHeading - oldHeading);
	}

	public static double backAsFrontDirection(double newHeading, double oldHeading) {
		return Math.signum(Math.cos(newHeading - oldHeading));
	}

	// returns the distance between two x,y coordinates
	private double getRange(double x1, double y1, double x2, double y2) {
		double xo = x2 - x1;
		double yo = y2 - y1;
		double h = Math.sqrt(xo * xo + yo * yo);
		return h;
	}
}
