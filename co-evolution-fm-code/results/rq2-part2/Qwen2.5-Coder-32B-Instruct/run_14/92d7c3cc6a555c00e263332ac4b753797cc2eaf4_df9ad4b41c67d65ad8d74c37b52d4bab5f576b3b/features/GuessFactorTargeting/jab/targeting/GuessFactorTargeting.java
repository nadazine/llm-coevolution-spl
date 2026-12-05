package jab.targeting;

import java.awt.geom.Point2D;
import java.util.*;

import robocode.util.Utils;
import jab.module.Module;
import jab.module.Targeting;

/**
 * 
 * @author Sara BENALLA
 * @author Wissem CHEROUANA
 * @author Morvan LASSAUZAY
 * 
 * GuessFactor Targeting is a simple idea and is also one of the most effective and practical targeting algorithms used in Robocode.
 * For this, take a guess between -1 (corresponding to the max bearing offset if the enemy move backwards with max speed for as long as it would take my bullet) 
 * and 1 (same thing but enemy move forward). So, 0 means sitting still. 
 * Then, each time you fire a bullet, fire a Wave to gather a bearing offset that would have hit the enemy.
 * 	- A wave consists of: firing bot's position, bearing to enemy at fire time, the wave's velocity (based on velocity of current bullet power), and the wave's distance traveled.
 *	- Each tick, advance all active waves by their velocity. A wave "hits" when the distance traveled exceeds the distance from the wave source to the enemy's current location.
 * 	- The bearing offset gathered is the bearing from the wave source to the new enemy location minus the original bearing to the enemy.
 *  Keep statistics of all bearing offsets gathered and use the best offset as your firing angle.
 *  
 * GuessFactor can be combined with segmentation methods. This explains some choices to represent the data.
 * For details about this possibility look at the segmentation features below GuessFactor on the FeatureIDE model.
 * 
 *         Inspired of GuessFactorTargeting
 *         <a href="http://robowiki.net/wiki/GuessFactor_Targeting_Tutorial">GuessFactorTargeting</a>
 *         
 * Wiki pages about this feature : 
 * http://old.robowiki.net/robowiki?StatisticalTargeting
 * http://robowiki.net/wiki/GuessFactor_Targeting_Tutorial
 * http://robowiki.net/wiki/GuessFactor_Targeting
 * http://robowiki.net/wiki/Waves
 * 			
 */

public class GuessFactorTargeting extends Targeting {
	
	// 31 is the number of unique GuessFactors we're using
    // Note: this must be odd number so we can get
    // GuessFactor 0 at middle.
	static final int GuessFactorLength = 31;
	
	// To contain all GF's stats for all combination of segments' values
	// Keys are symbol which represent the combination of segments' values
	static Map<String, Integer[]> statsAccordingToSegment = new HashMap<String, Integer[]>();
	
	// To contain the values for each segment during this tick/turn (one call of target())
	List<String> segmentsValues = new ArrayList<String>();
	
	List<WaveBullet> waves = new ArrayList<WaveBullet>();
	
	int direction = 1;

	public GuessFactorTargeting(Module bot) {
		super(bot);	
	}
	
	/**
	 * @return the current stats for the segments' values in this tick 
	 */
	private Integer[] getCurrentStats() {
		String symbol = " "; // represent the segments' values of this tick
		
		for (int i = 0; i < segmentsValues.size(); i++) {
			symbol += segmentsValues.get(i) + "/";
		}
		
		// No GF's stats for this way of segments' values
		if (!statsAccordingToSegment.containsKey(symbol)) {
			// Create GF's stats
			Integer[] stats = new Integer[GuessFactorLength];
			Arrays.fill(stats, new Integer(0));
			statsAccordingToSegment.put(symbol, stats);
		}
		
		return statsAccordingToSegment.get(symbol);
	}

	public void target() {
		if(bot.enemy!= null) {
			
				/////////////////////////////     For test       ////////////////////////////
				/*// To show all combination of segments' values already recorded and if they have GF's stats
				System.out.println(statsAccordingToSegment.toString()); 
				// To show GF's stats for the combination of segments' values of this tick
				String symbol = " ";
				for (int i = 0; i < segmentsValues.size(); i++) {
					symbol += segmentsValues.get(i) + "/";
				}
				Integer[] stats = statsAccordingToSegment.get(symbol);
				if (stats != null) {
					System.out.println("GF stats for { " + symbol + " } : ");
					for (int i = 0; i < stats.length; i++) {
						System.out.print(i + " : " + stats[i] + " , ");
					}
					System.out.println("");
				}*/

			double absBearing = bot.getHeadingRadians() + bot.enemy.bearingRadians;
			double ex = bot.getX() + Math.sin(absBearing) * bot.enemy.distance;
			double ey = bot.getY() + Math.cos(absBearing) * bot.enemy.distance;
			// Let's process the waves now:
			for (int i=0; i < waves.size(); i++)
			{
				WaveBullet currentWave = (WaveBullet)waves.get(i);
				if (currentWave.checkHit(ex, ey, bot.getTime()))
				{
					waves.remove(currentWave);
					i--;
				}
			}
			
			// don't try to figure out the direction they're moving 
			// they're not moving, just use the direction we had before
			if (bot.enemy.velocity != 0)
			{
				if (Math.sin(bot.enemy.headingRadians - absBearing)* bot.enemy.velocity< 0)
					direction = -1;
				else
					direction = 1; 
			}
			
			Integer[] currentStats = getCurrentStats(); 
			
			WaveBullet newWave = new WaveBullet(bot.getX(), bot.getY(), absBearing, bot.bulletPower,
	                        						direction, bot.getTime(), currentStats);
			
			int bestindex = (GuessFactorLength - 1) / 2;	// initialise it to be in the middle, guessfactor 0.
			for (int i=0; i<GuessFactorLength; i++)
				if (currentStats[bestindex] < currentStats[i])
					bestindex = i;
	 
			// this should do the opposite of the math in the WaveBullet:
			double guessfactor = (double)(bestindex - (GuessFactorLength - 1) / 2) / ((GuessFactorLength - 1) / 2);
			double angleOffset = direction * guessfactor * newWave.maxEscapeAngle();
	        double gunAdjust = Utils.normalRelativeAngle(
	                absBearing - bot.getGunHeadingRadians() + angleOffset);
	        bot.setTurnGunRightRadians(gunAdjust);  
	        
	        // Pull a new wave when the bot pull a new bullet
	        if (bot.getGunHeat() < 0.1){
	        	waves.add(newWave);
	        }
	        
	        segmentsValues.clear();
		}	
	}

	 
	public class WaveBullet
	{
		private double startX, startY, startBearing, power;
		private long   fireTime;
		private int    direction;
		private Integer[]  returnSegment;
	 
		public WaveBullet(double x, double y, double bearing, double power,
				int direction, long time, Integer[] segment)
		{
			startX         = x;
			startY         = y;
			startBearing   = bearing;
			this.power     = power;
			this.direction = direction;
			fireTime       = time;
			returnSegment  = segment;
		}
		
		public double getBulletSpeed()
		{
			return 20 - power * 3;
		}
	 
		public double maxEscapeAngle()
		{
			return Math.asin(8 / getBulletSpeed());
		}
		
		public boolean checkHit(double enemyX, double enemyY, long currentTime)
		{
			// if the distance from the wave origin to our enemy has passed
			// the distance the bullet would have traveled...
			if (Point2D.distance(startX, startY, enemyX, enemyY) <= 
					(currentTime - fireTime) * getBulletSpeed())
			{
				double desiredDirection = Math.atan2(enemyX - startX, enemyY - startY);
				double angleOffset = Utils.normalRelativeAngle(desiredDirection - startBearing);
				double guessFactor =
					Math.max(-1, Math.min(1, angleOffset / maxEscapeAngle())) * direction;
				int index = (int) Math.round((returnSegment.length - 1) /2 * (guessFactor + 1));
				returnSegment[index]++;
				return true;
			}
			return false;
		}
	}
	
	
	
		

}