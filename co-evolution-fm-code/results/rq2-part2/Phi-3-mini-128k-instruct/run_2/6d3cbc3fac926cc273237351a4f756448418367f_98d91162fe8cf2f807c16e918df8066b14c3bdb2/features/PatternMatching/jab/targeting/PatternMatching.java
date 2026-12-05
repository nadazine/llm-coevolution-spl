package jab.targeting;   
import robocode.util.Utils;

import jab.module.Module;
import jab.module.Targeting;


/* 
* @author Mariene Wan
*
* This type of targeting is inspired from LighteningStorm and Foilist's code
* 
*the robot keeps a log of enemy movements that stores the enemy's velocity and heading change each tick.
*the robot searchs through the history of enemy movements and find the series of 7 ticks that most closely matches
*/


public  class  PatternMatching  extends Targeting {
	//Symbolic log of enemy movements for pattern matcher.
		//Preloaded to prevent StringIndexOutOfBoundsException.
		static String enemyHistory = ""
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 1
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 2
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char)-1
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char) 0 + (char) 0 + (char) 0
			+ (char) 0 + (char)-2 + (char)-4 + (char)-6
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-8 + (char)-8 + (char)-8 + (char)-8
			+ (char)-7 + (char)-6 + (char)-5 + (char)-4
			+ (char)-3 + (char)-2 + (char)-1 + (char)0
			+ (char) 2 + (char) 4 + (char) 6 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 8 + (char) 8 + (char) 8 + (char) 8
			+ (char) 7 + (char) 6 + (char) 5 + (char) 4
			+ (char) 3 + (char) 2 + (char) 1 + (char) 0;
	public PatternMatching(Module bot) {
		super(bot);
	}
	
	
	public void target() {
		if (bot.enemy != null) {
			double absoluteBearing = bot.enemy.bearingRadians;
			int matchPosition;
			int integer = 30;
			
			//Stay mostly perpendicular to the enemy.
			//bot.setTurnRightRadians(Math.cos(absoluteBearing = bot.enemy.bearingRadians));
			//bot.setTurnRightRadians(Double.POSITIVE_INFINITY * Utils.normalRelativeAngle(absoluteBearing = bot.enemy.bearingRadians));
				
			//Pattern Matching from Yatagan.
			//Record the current enemy lateral velocity.
			enemyHistory = String.valueOf( (char)(bot.enemy.velocity * (Math.sin(bot.enemy.headingRadians - (absoluteBearing += bot.getHeadingRadians()))))).concat(enemyHistory);
			
			//Find the longest match allowable in the enemy history.
			while((matchPosition = enemyHistory.indexOf(enemyHistory.substring(0, --integer), 64)) < 0);
			
			//Assume that the enemy will repeat their movements in the ticks following the recording of the original pattern.
			//Generate a firing angle based on that assumption.
			do{
				//Go through the log of enemy movements right after the original pattern was recorded.
				//Add the Angular Velocities directly to the absoluteBearing variable.
	        	absoluteBearing += ((short) enemyHistory.charAt(--matchPosition)) / bot.enemy.distance;
	        }		
			while ((integer -= 14) > 0); //Keep projecting the enemy's movement forward until our bullet would reach their predicted location.
			
			//Aim the gun at the enemy's predicted location.
			bot.setTurnGunRightRadians(Utils.normalRelativeAngle(absoluteBearing - bot.getGunHeadingRadians()));
	
		}
	}
		

}