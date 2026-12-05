package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

/**
 * NoTargeting is simply when you don't want to aim.
 */
public class NoTargeting extends Targeting {
	
	public NoTargeting(Module bot) {
		super(bot);
	}

	public void target(){
		bot.setTurnGunRightRadians(0.0001);
	}
	
}
