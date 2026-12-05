package jab.movement;

import jab.module.Module;
import jab.module.Movement;



/**
 * The class <code>PerpendicularMovement</code> implements a Movement Behavior for a bot 
 *
 * <p><strong>Description</strong></p>
 * 
 * <p>The Perpendicular Movement keeps the bot positioned perpendicular to the enemy (90°) and at a specific distance 
 * from it with BackAsFront.
 * 
 *  
 * <p>Created on : 18 January 2018</p>
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 * 
 * 
 * <p>Inspired from <a href="http://old.robowiki.net/robowiki?PerpendicularMovement">PerpendicularMovementBot</a></p>
 * 
 */
public class PerpendicularMovement extends Movement {

	public PerpendicularMovement(Module bot) {
		super(bot);
	}

	
	 double direction = 1; // used to know if it should go forwards or backwards
     static final double favorite_distance = 200; //how far away you want the bot be!


	
	public void move() {
		
		if (bot.enemy!=null)
		{
			if(bot.getDistanceRemaining() == 0){
				direction=-direction;
				 bot.setAhead(300*Math.random()*direction);
			}
			bot.setTurnRight(bot.enemy.bearingRadians + 
					90 - 90*Math.random()* direction * (bot.enemy.distance>favorite_distance?1:-1));
			}
		}
		
		
	
	
		
	

}