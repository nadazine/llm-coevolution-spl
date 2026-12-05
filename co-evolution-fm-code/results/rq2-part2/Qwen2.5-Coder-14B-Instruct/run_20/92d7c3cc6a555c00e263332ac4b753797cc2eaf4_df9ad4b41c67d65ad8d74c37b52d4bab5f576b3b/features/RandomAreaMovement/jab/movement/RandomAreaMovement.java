package jab.movement;

import jab.module.Module;
import jab.module.Movement;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import robocode.Rules;
import robocode.util.Utils; 


/*
	The robot moves diagonally and moves randomly.

	From RandomArea
 */
public class RandomAreaMovement extends Movement {

	private static final double MARGIN = 60;
	private static final double TARGET_DISTANCE = 300;

	private Rectangle2D.Double field;
	private double energy = 100.0;
	private Point2D.Double target;
	
	static double direction = 41*Math.PI/2;
	private double x, y, power;


	public RandomAreaMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy!=null) {
			field = new Rectangle2D.Double(MARGIN, MARGIN, bot.getBattleFieldWidth()-MARGIN, bot.getBattleFieldHeight()-MARGIN);
			target = new Point2D.Double(bot.getX(), bot.getY());
			if((power = energy - (energy = bot.enemy.energy)) >= 0 && power <= 3.0) {
				fun();
				target.setLocation(x, y);
			}
			goTo(target.getY(), target.getY());
		}

	}
	
	
	private void fun() {
		double rmax = 8.0 * (bot.enemy.distance / Rules.getBulletSpeed(power));
		double r, theta, count = 0;
		
		do {
			if(count < 10)
				r = rmax * Math.random();
			else
				r = 100.0 * Math.random();
			if(bot.enemy.distance > TARGET_DISTANCE + 50) {
				theta = bot.enemy.bearingRadians + (Math.random() < 0.5 ? 1.0 : -1.0) * Math.PI/2 * (1.0 - Math.random());
			}
			else if(bot.enemy.distance < TARGET_DISTANCE - 50) {
				theta = bot.enemy.bearingRadians + (Math.random() < 0.5 ? 1.0 : -1.0) * Math.PI/2 * (1.0 + Math.random());
			}
			else {
				theta = bot.enemy.bearingRadians + (Math.random() < 0.5 ? 1.0 : -1.0) * Math.PI/2 * (0.5 + Math.random());
			}
			
			count++;
			x = bot.getX() + r * Math.sin(bot.getHeadingRadians() + theta);
			y = bot.getY() + r * Math.cos(bot.getHeadingRadians() + theta);
		} while(!field.contains(x, y));
	}
	

	private void goTo(double destinationX, double destinationY) {
        double angle = Utils.normalRelativeAngle(Math.atan2(destinationX - bot.getX(), destinationY - bot.getY()) - Math.toRadians(bot.getHeading()) );
		double turnAngle = Math.atan(Math.tan(angle));
        bot.setTurnRightRadians(turnAngle);
	
        bot.setAhead(Math.sqrt((bot.getX() - destinationX) * (bot.getX() - destinationX) + (bot.getY() - destinationY) * (bot.getY() - destinationY)) * (angle == turnAngle ? 1 : -1));
	}


}

