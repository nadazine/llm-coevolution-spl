package jab.targeting;   
import robocode.util.Utils;

import jab.module.Module;
import jab.module.Targeting;


/**
 * The class <code>PatternMatchingGun</code> implements a Targeting Behavior for a bot 
 * This is a small pattern matcher intended for small bots.
 * 
 * <p>Created on : 30/01/2018 </p>
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 * @author	<a href="mailto:sara.benalla.1992.com">Sara BENALLA</a>
 * 
 * <p>Inspired from <a href="http://robowiki.net/wiki/User:Exauge/snippets#Pattern_Matching_Gun">PatternMatchingGun</a></p>
 */

public  class  PatternMatchingGun  extends Targeting {
	
	static final double bulletVelocity = 13.4;
	static final int patDep = 30;
	static String eLog = "00000000000000000000000000888888";
	
	public PatternMatchingGun(Module bot) {
		super(bot);
	}
	
	
	public void target() {
		if (bot.enemy != null) {
			
			int i;
			double absB;
			int mLen = patDep;
			int indX;
			bot.setTurnRightRadians((Math.cos(absB = bot.enemy.bearingRadians)));
			eLog = String.valueOf( (char)Math.round(bot.enemy.velocity * Math.sin(bot.enemy.headingRadians - 
					( absB+=bot.getHeadingRadians() )))).concat(eLog);
			while((indX = eLog.indexOf(eLog.substring(0, mLen--), (i = (int)((bot.enemy.distance)/bulletVelocity)))) < 0);
			do{
				absB += Math.asin(((byte)eLog.charAt(indX--))/bot.enemy.distance);
			}
			while(--i > 0);
			bot.setTurnGunRightRadians(Utils.normalRelativeAngle(absB-bot.getGunHeadingRadians()));
			
		}
			
	}
		

}