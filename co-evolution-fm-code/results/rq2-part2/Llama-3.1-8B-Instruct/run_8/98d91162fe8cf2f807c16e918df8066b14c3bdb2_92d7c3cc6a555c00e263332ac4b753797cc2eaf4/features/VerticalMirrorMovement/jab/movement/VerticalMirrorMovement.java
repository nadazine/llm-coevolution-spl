package jab.movement;

import jab.module.Module;
import jab.module.Movement;
import robocode.util.*;

/**
 * 
 * @author Hacene KASDI
 * 
 * VerticalMirror, Vertical line-reflection 
 * seems like putting mirror  from the top to the bottom of the 
 * battlefield and then our bot will mirror the enemy movement
 */
public class VerticalMirrorMovement extends Movement {

	public VerticalMirrorMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy != null) {
			 // slightly closer to the enemy to avoid wall collision

				double enemyX =  bot.enemy.x  * (0.8);
			    double enemyY =  bot.enemy.y  * (0.8);
							
		    bot.setMaxVelocity(Math.abs(bot.enemy.velocity));
		    //Vertical line-reflection 
		    goTo( bot.getBattleFieldWidth() - enemyX, enemyY);
		}
	}
	
	private void goTo(double x, double y) {
	    /* Transform our coordinates into a vector */
	    x -= bot.getX();
	    y -= bot.getY();
	 
	    /* Calculate the angle to the target position */
	    double angleToTarget = Math.atan2(x, y);
	 
	    /* Calculate the turn required get there */
	    double targetAngle = Utils.normalRelativeAngle(angleToTarget - bot.getHeadingRadians());
	 
	    /* 
	     * The Java Hypot method is a quick way of getting the length
	     * of a vector. Which in this case is also the distance between
	     * our robot and the target location.
	     */
	    double distance = Math.hypot(x, y);
	 
	    /* This is a simple method of performing set front as back */
	    double turnAngle = Math.atan(Math.tan(targetAngle));
	    bot.setTurnRightRadians(turnAngle);
	    if(targetAngle == turnAngle) {
	        bot.setAhead(distance);
	    } else {
	        bot.setBack(distance);
	    }
	}

}
