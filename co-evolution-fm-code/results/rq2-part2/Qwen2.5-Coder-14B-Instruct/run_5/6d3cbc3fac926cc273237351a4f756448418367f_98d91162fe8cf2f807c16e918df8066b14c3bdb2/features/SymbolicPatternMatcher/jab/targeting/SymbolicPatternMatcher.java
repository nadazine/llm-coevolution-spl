package jab.targeting;   


import jab.module.Module;
import jab.module.Targeting;

/**
 * 
 * @author Hacene KASDI
 *
 * This type of targeting is inspired from some AdvancedRobot as
 *  @see <a href="http://old.robowiki.net/robowiki?NanoLauLectrik"> NanoLauLectrik</a>
 *  and @see <a href="http://old.robowiki.net/robowiki?MicroAspid"> MicroAspid</a>
 *  
 * Once we have translated the enemy history into an series of symbols, 
 * we don't need to build a matching function to match the patterns 
 * (the function is always equality). It gives a lots of flexibility, 
 * beacuse the pattern matcher is always the same, and we just need to 
 * change the input variables and the mapping function to make it behave 
 * in many different ways. 
 */
public  class  SymbolicPatternMatcher  extends Targeting {
	
	
	/** This is the information that we keep for the pattern matcher */

	static int 			index;

	static double 		enemyVelocity[] = new double[100000];

	static StringBuffer patternMatcher = new StringBuffer();


/**
 *  Note that for matching the patterns, it translates the data into a set of symbols 
 *  (that's why it is a symbolic pattern matcher) and then uses the java built-in 
 *  functions to find the right pattern. 
 */
	

	
	public SymbolicPatternMatcher(Module bot) {
		super(bot);
	}

	public void target() {
		if (bot.enemy != null) {
			double targetBearing;

			/** vector contains the accumulated perpendicular velocity of the enemy */
			enemyVelocity[++index] = enemyVelocity[index - 1] + bot.enemy.velocity * Math.sin(bot.enemy.previousHeadingRadians - 
					(targetBearing = bot.enemy.bearingRadians + bot.getHeadingRadians()));

			/** pattern contains the velocity of the enemy */
			patternMatcher.append(Character.forDigit((int)bot.enemy.velocity + 8, 20));
			
			/** get the predicted symbol */
			int pointer = patternMatcher.toString().indexOf(patternMatcher.substring(Math.max(patternMatcher.length() - 10, 0))) + 9;
			
			/** turn the gun to the predicted enemy position */
			bot.setTurnGunRightRadians(Math.sin(((enemyVelocity[Math.min(pointer + (int)bot.enemy.distance / 11, index)] 
					- enemyVelocity[pointer]) / bot.enemy.distance + targetBearing) - bot.getGunHeadingRadians()));
			
	}
		
		
	}


}
