package jab.movement;

import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;

import jab.module.BotInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Module;
import jab.module.Movement;
import jab.module.SelectEnemy;
import robocode.ScannedRobotEvent;
import jab.selectEnemy.*;

import robocode.*;
import java.util.*;
import java.awt.geom.*;
import java.awt.*;

/*
	Minimum Risk Movement is an extremely effective type of Melee 
	movement that picks a series of points to consider going to next, 
	then rates each one with a "risk factor". The robot is moved to 
	the point it determines has the lowest risk factor.
	
	Wiki pages about this feature : 
	http://robowiki.net/wiki/Minimum_Risk_Movement
 */
public class MinimumRiskMovement extends Movement {

	static Point2D myLocation, last;
	static Hashtable enemies;
	static double distance;
	static double turn;
	static Point2D next = null;

	public MinimumRiskMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy != null) {
			enemies = new Hashtable();
			enemies = bot.botsInfo;
			myLocation = new Point2D.Double(bot.getX(), bot.getY());
			fun();
			bot.setTurnRightRadians(robocode.util.Utils.normalRelativeAngle(turn));
			bot.setAhead((Math.abs(bot.getTurnRemainingRadians()) > 1) ? 0 : distance);
		}
	}

	private void fun() {
		if (next == null)
			next = last = myLocation;
		boolean changed = false;
		double angle = 0;
		// sometimes I'll change my point here, sometimes I won't. It's a big mystery!
		do {
			Point2D p;
			if (new Rectangle2D.Double(30, 30, bot.getBattleFieldWidth() - 60, bot.getBattleFieldHeight() - 60)
					.contains(p = projectPoint(myLocation, angle,
							Math.min((distance = myLocation.distance(bot.enemy)) / 2, 300)))
					&& findRisk(p) < findRisk(next)) {
				changed = true;
				next = p;
			}
			angle += .1;
		} while (angle < Math.PI * 2);
		// this helps the whole movement system know what direction I'm going, and avoid
		// head-on targeting:
		if (changed)
			last = myLocation;

		if (Math.cos(turn = angle(next, myLocation) - bot.getHeadingRadians()) < 0) {
			turn += Math.PI;
			distance = -distance;
		}
	}

	private double findRisk(Point2D point) {
		double risk = 4 / last.distanceSq(point) + .1 / myLocation.distanceSq(point);
		// we need two calls to get a value iterator on a Map.
		Enumeration enum1 = enemies.elements();
		do {
			BotInfo e;
			// start with an anti-gravity-type value:
			double thisrisk = Math.max(bot.getEnergy(), (e = (BotInfo) enum1.nextElement()).energy)
					/ point.distanceSq(e);
			// woah, nested iterations! Here, I'm counting the enemies that are closer to e
			// than the proposed point is.
			// The more, the better, since this robot would be less likely to target me.

			int closer = 0;
			Enumeration enum2 = enemies.elements();
			do
				if (.9 * e.distance((BotInfo) enum2.nextElement()) > e.distance(point))
					closer++;
			while (enum2.hasMoreElements());
			if (!e.teammate && (closer <= 1 || e.timeSinceLastScan > bot.getTime() - 200 || e == bot.enemy))
				thisrisk *= 1 + Math.abs(Math.cos(angle(myLocation, point) - angle(e, myLocation)));
			risk += thisrisk;
		} while (enum1.hasMoreElements());
		return risk;
	}

	// utility functions, I figure anyone making a goto bot has something like
	// these, and they come in useful in a lot of other random places, too:
	private static Point2D projectPoint(Point2D startPoint, double theta, double dist) {
		return new Point2D.Double(startPoint.getX() + dist * Math.sin(theta),
				startPoint.getY() + dist * Math.cos(theta));
	}

	// putting point2 before point1 in this method
	public static double angle(Point2D point2, Point2D point1) {
		return Math.atan2(point2.getX() - point1.getX(), point2.getY() - point1.getY());
	}
}
