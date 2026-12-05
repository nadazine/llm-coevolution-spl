package jab.targeting; 

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;
import robocode.util.Utils; 
import java.awt.geom.Rectangle2D;
import java.util.Iterator;


/*
	A method of targeting that aims at an area of the battlefield
	instead of at any particular bot. This method only works in 
	battles that involve more than two bots, such as melee or teams.
	
	- Divide the battlefield into sections.
	- Consider the bots in each section, moving into each section, and/or moving out of each section.
	- Determine the section with the most bots in it.
	- Fire in that direction.
	
	From AreaTargeting : http://robowiki.net/wiki/Area_Targeting
 */
public class AreaTargeting extends Targeting {

	private static int ANGLE_SEGMENTS;
	private static double[] buffer;
	private static double[] metaX;
	private static double[] metaY;
	private static BotInfo[] metaSRE; 

	private static int lastMaxIndex;
	private static double moveAmount = 100;


	public AreaTargeting(Module bot) {
		super(bot);
	}

	public void target() {
		if (bot.botsInfo.values().size() > 0) {
			Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
			ANGLE_SEGMENTS = bot.botsInfo.values().size();
			buffer = new double[ANGLE_SEGMENTS];
			metaX = new double[ANGLE_SEGMENTS];
			metaY = new double[ANGLE_SEGMENTS];
			metaSRE = new BotInfo[ANGLE_SEGMENTS]; 
			
			double absBearing = Utils.normalAbsoluteAngle(bot.enemy.bearingRadians + bot.getHeadingRadians());
			int angleIndex = (int) (absBearing / (Math.PI * 2.0) * ANGLE_SEGMENTS);
			buffer[angleIndex] += 1.0 / bot.enemy.distance; // weight
						
			BotInfo e = iterator.next();
			metaSRE[angleIndex] = e;
						
			metaX[angleIndex] = bot.getX() + bot.enemy.distance * Math.sin(absBearing);
			metaY[angleIndex] = bot.getY() + bot.enemy.distance * Math.cos(absBearing);
			

			int maxIndex = lastMaxIndex;
			if (bot.enemy.energy == 0) { // tries to kill disabled bot
				maxIndex = angleIndex;
			} else {		
				for (int i = 0; i < ANGLE_SEGMENTS; i++) {
					if (buffer[i] > buffer[maxIndex]) {
						maxIndex = i;
					}
				}
			}

			double angle = Math.atan2(metaX[maxIndex] - bot.getX(), metaY[maxIndex] - bot.getY());
			bot.setTurnGunRightRadians(Utils.normalRelativeAngle(angle - bot.getGunHeadingRadians()));

			if (Math.random() < 0.05 * 300.0 / bot.enemy.distance)
				moveAmount = -moveAmount;
			if (!(new Rectangle2D.Double(18, 18, 1000-36, 1000-36)).
					contains(Math.sin(absBearing = bot.getHeadingRadians())*moveAmount + 
							bot.getX(),Math.cos(absBearing)*moveAmount + bot.getY()))
				moveAmount = -moveAmount;

			lastMaxIndex = maxIndex;
		}

	}
	

}

