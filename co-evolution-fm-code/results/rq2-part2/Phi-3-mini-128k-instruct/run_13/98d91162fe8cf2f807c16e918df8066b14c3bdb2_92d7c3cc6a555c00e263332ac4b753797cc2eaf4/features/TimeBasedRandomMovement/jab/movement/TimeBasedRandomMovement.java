package jab.movement; 

import java.awt.Graphics2D;  
import java.awt.geom.Point2D;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;

import jab.module.BotInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Module;
import jab.module.Movement;
import jab.module.SelectEnemy;
import robocode.ScannedRobotEvent; 
import jab.selectEnemy.*;



/**
 * The class <code>TimeBasesRandomMovement</code> implements a Movement Behavior for a bot 
 *
 * <p><strong>Description</strong></p>
 * 
 * <p>The Time Bases Random Movement may be at least almost as good as a good basic random movement.
 * This movement is based on a function of time, the bot energy, the opponent's energy and the opponent's current direction
 * of movement. 
 * Any parameter that changes arbitrarily over time could potentially be added in here in order to increase effectiveness</p>
 *  
 * <p>Created on : 07 January 2018</p>
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 * @author	<a href="mailto:sara.benalla.1992@gmail.com">Sara BENALLA</a>
 * 
 * 
 * <p>Inspired from <a href="http://old.robowiki.net/robowiki?ArbitraryMovement">ArbitraryMovement</a></p>
 * 
 */

public  class  TimeBasedRandomMovement  extends Movement {

	
	public TimeBasedRandomMovement(Module bot) {
		super(bot);
	}
 
 
	public void move() {
		if (bot.enemy!=null)
		{
			bot.setAhead
				(Math.cos(bot.enemy.energy*5 + bot.getEnergy()+ bot.getTime()/100)*100 + (bot.enemy.velocity-8)*10);
		}
		
		
	}	

}
