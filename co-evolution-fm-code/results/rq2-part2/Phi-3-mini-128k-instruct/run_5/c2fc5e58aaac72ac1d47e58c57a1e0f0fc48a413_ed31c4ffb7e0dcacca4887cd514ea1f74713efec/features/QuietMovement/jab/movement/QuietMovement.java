package jab.movement;

import jab.module.Module;
import jab.module.Movement;

/**
 * Quiet Movement
 * 
 * @author jab
 */
public class QuietMovement extends Movement {

	public QuietMovement(Module bot) {
		super(bot);
	}

	public void move() {
		bot.setAhead(0.0001);
	}

}
