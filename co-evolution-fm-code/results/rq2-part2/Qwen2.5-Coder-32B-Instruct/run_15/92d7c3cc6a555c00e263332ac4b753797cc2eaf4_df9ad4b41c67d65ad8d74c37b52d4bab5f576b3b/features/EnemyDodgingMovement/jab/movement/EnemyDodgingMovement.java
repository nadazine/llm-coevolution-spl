package jab.movement;

import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import java.awt.*;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

/**
 * The class <code>EnemyDodgingMovement</code> implements a Movement Behavior for a bot 
 *
 * <p><strong>Description</strong></p>
 * 
 * <p>In Enemy Dodging Movement (EDM), we generate set of points around the robot, calculate average distance 
 * to enemies for each point and go to farest point from enemies with minimum value</p>
 *  
 * <p>Created on : 12 December 2017</p>
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 *  
 * <p>Inspired from <a href="http://robowiki.net/wiki/Enemy_Dodging_Movement">Enemy Dodgine Movement Wiki Page</a></p>
 * 
 */

public class EnemyDodgingMovement extends Movement {

	private static final int ACTIVITY_AREA_MARGIN = 20;
	private static final int FIELD_OF_VISION = 50;
	private static final int DANGER_DISTANCE = FIELD_OF_VISION * 3;

	private Rectangle activityArea;

	public EnemyDodgingMovement(Module bot) {
		super(bot);
	}

	public void move() {

		if (bot.enemy != null) {
			activityArea = new Rectangle(ACTIVITY_AREA_MARGIN, ACTIVITY_AREA_MARGIN,
					(int) bot.getBattleFieldWidth() - ACTIVITY_AREA_MARGIN * 2,
					(int) bot.getBattleFieldHeight() - ACTIVITY_AREA_MARGIN * 2);

			Point2D.Double destination = getDestination();
			if (destination != null) {
				goTo(destination.x, destination.y);
			}

		}
	}

	/**
	 * Method to calculate farest point from enemies
	 * 
	 * @return farest point from enemies
	 */
	private Point2D.Double getDestination() {
		Collection<Point2D.Double> enemies = new LinkedList<Point2D.Double>();
		Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
		while (iterator.hasNext()) {
			BotInfo enemy = iterator.next();
			// if(!enemy.teammate)
			enemies.add(new Point2D.Double(enemy.x, enemy.y));

		}

		final Collection<EDMPoint> points = getPoints(FIELD_OF_VISION, enemies);

		double maxAvgDist = 0;
		EDMPoint destination = null;

		for (EDMPoint p : points) {
			double avgDist = calculateAvgDistance(p, enemies);
			if (avgDist > maxAvgDist) {
				maxAvgDist = avgDist;
				destination = p;
			}
		}

		return destination;
	}

	/**
	 * Returns the collection of points, which are located on circle with radius =
	 * <code>dist</code> and with center in [<code>robot.getX()</code>,
	 * <code>robot.getY()</code>]
	 * 
	 * @param dist
	 *            distance to probably destination points from robot
	 * @param enemies
	 *            enemies positions
	 * @return Returns the collection of points
	 */
	private Collection<EDMPoint> getPoints(double dist, Collection<Point2D.Double> enemies) {
		final Collection<EDMPoint> points = new LinkedList<EDMPoint>();
		final Point2D.Double myPos = new Point2D.Double(bot.getX(), bot.getY());
		for (double angle = 0; angle < Math.PI * 2; angle += Math.PI / 9) {
			final EDMPoint p = new EDMPoint(myPos.x + Math.sin(angle) * dist, myPos.y + Math.cos(angle) * dist);

			if (!activityArea.contains(p)) {
				continue;
			}
			p.avgDistance = calculateAvgDistance(p, enemies);
			points.add(p);
		}

		return points;
	}

	/**
	 * Calculates avarenge distance from point <code>point</code> to enemies in
	 * <code>enemies</code>
	 * 
	 * @param point
	 *            point to calculate averenge distance
	 * @param enemies
	 *            enemies positions
	 * @return averenge distance
	 */
	private double calculateAvgDistance(Point2D.Double point, Collection<Point2D.Double> enemies) {
		double distanceSum = 0;
		int closeEnemyCount = 0;
		for (Point2D.Double p : enemies) {
			final double distance = p.distance(point);
			if (p.distance(bot.getX(), bot.getY()) > DANGER_DISTANCE) {
				continue;
			}

			distanceSum += distance;
			closeEnemyCount++;
		}

		return distanceSum / (double) (closeEnemyCount > 0 ? closeEnemyCount : 1);
	}

	/**
	 * Paints a EDM's model
	 * 
	 * @param g
	 *            graphics to paint
	 * @param enemies
	 *            enemies positions
	 */
	public void paint(Graphics2D g, Collection<Point2D.Double> enemies) {
		g.setColor(Color.WHITE);
		final Collection<EDMPoint> points = getPoints(FIELD_OF_VISION, enemies);
		double maxAvgDist = 0;
		double minAvgDist = Double.MAX_VALUE;
		for (EDMPoint p : points) {
			if (p.avgDistance < minAvgDist) {
				minAvgDist = p.avgDistance;
			}
			if (p.avgDistance > maxAvgDist) {
				maxAvgDist = p.avgDistance;
			}
		}

		for (EDMPoint rp : points) {

			int radius = 4;
			int gb = (int) (255 * (rp.avgDistance - minAvgDist) / (maxAvgDist - minAvgDist));
			if (gb < 0) {
				gb = 0;
			} else if (gb > 255) {
				gb = 255;
			}
			g.setColor(new Color(255, gb, gb));
			g.fillOval((int) Math.round(rp.x - radius / 2), (int) Math.round(rp.y - radius / 2), radius, radius);
			if (rp.avgDistance == maxAvgDist) {
				radius = 6;
				g.drawOval((int) Math.round(rp.x - radius / 2), (int) Math.round(rp.y - radius / 2), radius, radius);
			}
		}

		g.setColor(Color.BLUE);
		final int fieldOfVisionRadius = DANGER_DISTANCE * 2;
		g.drawOval((int) bot.getX() - fieldOfVisionRadius / 2, (int) bot.getY() - fieldOfVisionRadius / 2,
				fieldOfVisionRadius, fieldOfVisionRadius);
	}

	public class EDMPoint extends Point2D.Double {
		public double avgDistance;

		public EDMPoint(double x, double y) {
			super(x, y);
		}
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
