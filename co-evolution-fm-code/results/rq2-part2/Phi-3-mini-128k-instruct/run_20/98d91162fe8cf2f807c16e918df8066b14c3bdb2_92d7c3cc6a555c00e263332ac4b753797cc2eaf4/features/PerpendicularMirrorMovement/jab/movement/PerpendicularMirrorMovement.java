package jab.movement;

import jab.module.Module;
import jab.module.Movement;

/**
 * 
 * @author Hacene KASDI
 * 
 * 
 * This type of movement will circle the enemy,
 * by turning perpendicular to it and moving at 
 * roughly the same velocity. 
 *
 */
public class PerpendicularMirrorMovement extends Movement {

	public PerpendicularMirrorMovement(Module bot) {
		super(bot);
	}

	
/**
 * Our bot goes to the enemy's location symmetric with respect 
 * to a center point. In melee, moves slightly away from the enemy
 */
	public void move() {
		if (bot.enemy != null) {
		    bot.setMaxVelocity(Math.abs(bot.enemy.velocity));
		    bot.setTurnRightRadians(Math.cos(bot.enemy.bearingRadians));
		    bot.setAhead(4 * bot.enemy.velocity);
		}
	}

}