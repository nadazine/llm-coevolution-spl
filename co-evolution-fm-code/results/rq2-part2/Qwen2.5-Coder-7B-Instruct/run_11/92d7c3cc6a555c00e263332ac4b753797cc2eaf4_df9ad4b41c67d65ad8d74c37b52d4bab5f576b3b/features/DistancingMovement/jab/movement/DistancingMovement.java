package jab.movement;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import jab.module.Module;
import jab.module.Movement;
import robocode.Bullet;

/*
	This is a very interesting way of doing distancing; 
	Does a form of distance , and it doesn't save any data 
	for futur battles. Simply tries a certain amount ahead of 
	it's current distance, then that same amount back, then
	moves to whichever distance was best, and decreases the 
	certain amount by a little bit and repeats.
	From FloodMicro.
 */
public class DistancingMovement extends Movement {

	static int currentDirection;
	static double currentEnergy;
	static int distanceindex;
	static int nextTime;
	static double[] benefit = new double[30], penalty = new double[30];
	//initialize pattern string so that it always will find a match of at least length 1
	//(and will aim close to head on if that's all it finds).  It will not be likely to find these parts
	//of the pattern when it shouldn't, because they'll be pushed to the end of the string, and it will search for the first occurence.
	static StringBuffer pattern = new StringBuffer("" + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)0 + (char)-8 + (char)-7 + (char)-6 + (char)-5 + (char)-4 + (char)-3 + (char)-2 + (char)-1 + (char)1 + (char)2 + (char)3 + (char)4 + (char)5 + (char)6 + (char)7 + (char)8);

	public DistancingMovement(Module bot) {
		super(bot);
	}

	public void move() {
		if (bot.enemy!=null) {
			int distance;
			distanceindex = (distance = (int)bot.enemy.distance)/50;
			nextTime--;
			double denergy;
			if ((denergy = currentEnergy-(currentEnergy = bot.enemy.energy)) > 0 && denergy <= 3){
				benefit[distanceindex] += denergy;
				if (0 >= nextTime){
					bot.setMaxVelocity(2+Math.random()*20);
					currentDirection = (Math.random() < .5)?-30:30;
					nextTime = (int)(distance/(40-denergy*6));
				}
			}
			int rel = 90;
			//denergy was the change in energy, now it's the absolute bearing to target.
			if (distance < findDistanceBracket()-120)
				rel = 90+currentDirection;
			if (out((denergy=bot.getHeadingRadians()+bot.enemy.bearingRadians)+Math.PI, 50) || distance > findDistanceBracket() || closeToCorner() || bot.getEnergy()/currentEnergy > 7)
				rel = 90-currentDirection;
			if (nextTime < distance/-11 && currentEnergy == 0)
				rel = 90-currentDirection*3;
			bot.setTurnRight(bot.enemy.bearingRadians-rel);
			//collect information for the pattern:
			pattern.insert(0, (char)(Math.round(Math.sin(bot.enemy.headingRadians - denergy)*bot.enemy.velocity)));
			//Putting a nano gun with a micro movement worked for Avipes!
			int index;
			//rel, the amazing reusable int!  Now it's searchlength...
			rel = 30;
			while ((index = pattern.indexOf(pattern.substring(0, rel--), 1)) < 0);

			double power;
			//and now rel is the index to project back to.
			rel =  Math.max(index - (int)(distance/(20-3*(power = Math.min(Math.min(bot.getEnergy(), currentEnergy)/4, 3)))), 0);

			do {
				denergy += Math.asin(((byte)pattern.charAt(index--))/distance);
			}
			while (index >= rel);
			
			//this is where all my movement went:
			if (out(bot.getHeadingRadians(), currentDirection))
				currentDirection = -currentDirection;
			bot.setAhead(currentDirection);
		}

	}
	
	
	public int findDistanceBracket() {
		int bestindex;
		int i = bestindex = 4;
		do{
			if (findBenefit(i) > findBenefit(bestindex))
				bestindex = i;
			i++;
		}
		while (i <= 14);
		return bestindex*50+85;
	}
	
	
	public boolean out(double angle, double c) {
		return !(new Rectangle2D.Double(18, 18, bot.getBattleFieldWidth()-36D,  bot.getBattleFieldHeight()-36D)).contains(Math.sin(angle)*c+bot.getX(), Math.cos(angle)*c+bot.getY());
	}
	
	
	private boolean closeToCorner() {
		int i=0;
		do {
			if (Point2D.distance(bot.getX(), bot.getY(), (i&1)*bot.getBattleFieldWidth(), (i>>1)*bot.getBattleFieldHeight()) < 200)
				return true;
			i++;
		}
		while (i < 4);
		return false;
	}
	
	public double findBenefit(int index) {
		return (benefit[index]-penalty[index])/(benefit[index]+penalty[index]);
	}


}
