package jab.movement;


import jab.module.Module;
import jab.module.Movement;

/**
 * The class <code>WallsMovement</code> implements a Movement Behavior for a bot 
 *
 * <p><strong>Description</strong></p>
 * 
 * The Walls Movement goes straight towards a wall, hits it, then goes around the battlefield along the walls.
 * 
 * <p>Created on : 23 November 2017</p>
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 * @author	<a href="mailto:hacene.upmc@gmail.com">Hacene KASDI</a>
 * 
 * <p>Inspired from a sample robot by Mathew Nelson, and maintained by Flemming N. Larsen</p>
 */

public class BasicWallsMovement extends Movement {

	public BasicWallsMovement(Module bot) {
		super(bot);
	}

	public void move() {				
		if (bot.getHeading() % 90 != 0) bot.setTurnLeft(bot.getHeading() % 90);		
		bot.setAhead(Double.POSITIVE_INFINITY);
		if (bot.getVelocity()==0)
			bot.setTurnRight(90);
	}

}