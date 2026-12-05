package jab.movement;  

import jab.module.Module; 
import jab.module.Movement;  

/**
 * 
 * @author Hacene KASDI
 *
 * A movement used on Nano Bots ( BlackWidow ) @see <a href="http://robowiki.net/wiki/BlackWidow">BlackWidow</a>
 */
public   class   StopAndGoMovement   extends Movement {
	
	double enemyEnergy;

	
	
	//Movement: Stop and Go, if it fails, simple random movement
	public StopAndGoMovement(Module bot) {
		super(bot);
	}

	
	public void move() {
		if (bot.enemy != null) {
				double direction=0.001;
				System.out.println("before : "+enemyEnergy);
				if(enemyEnergy > (enemyEnergy = bot.enemy.energy)) {
	            direction = Math.random()*80000-60000;
				}
				//direction = (40000.0*(Math.random() - Math.random()));
            	direction = (Math.random()*100000-50000);
            	//setMaxVelocity(16.0*Math.random());
				bot.setAhead(direction + 4);
				bot.setTurnRightRadians(Math.cos(bot.enemy.bearingRadians));
		}
	}


}
