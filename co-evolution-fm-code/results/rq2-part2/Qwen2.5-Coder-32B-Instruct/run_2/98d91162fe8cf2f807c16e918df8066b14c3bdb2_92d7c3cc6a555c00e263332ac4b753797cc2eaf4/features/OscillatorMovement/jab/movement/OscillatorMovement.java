package jab.movement;

import jab.module.Module;
import jab.module.Movement;
import robocode.util.*;

/**
 * 
 * @author Sara BENALLA
 *
 *      Oscillators usually play perpendicular to enemy bot, and avoid being hit by
 *      changing direction frequently.
 *      Some disadvantages of oscillating movement are that you can get easily hit
 *      by an advanced targeting system, and that you have little control on your 
 *      absolute position in the battlefield (you define the position relative to the enemy).
 *      a way to create an oscillator is to use sin/cos functions 
 *      @see <a href=http://old.robowiki.net/robowiki?NanoLauLectrik">NanoLauLectrik</a>
 *      two different frequencies are combined to create a more complex oscillatory movement
 *      here we choose 12 and 7 for more performence
 *      @see <a http://old.robowiki.net/robowiki?Oscillators/Period">Period</a>
 *      
 * 
 */

public class OscillatorMovement extends Movement {

	public OscillatorMovement(Module bot) {
		super(bot);
	}


	public void move() {
		if (bot.enemy != null) {	
			bot.setAhead(200*(Math.sin(bot.getTime()/12)*Math.cos(bot.getTime()/7)));
		}
	}



}