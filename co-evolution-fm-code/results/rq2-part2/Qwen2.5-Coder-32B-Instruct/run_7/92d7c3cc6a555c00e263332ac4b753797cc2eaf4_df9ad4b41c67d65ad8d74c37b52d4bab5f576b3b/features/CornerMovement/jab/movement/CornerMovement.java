package jab.movement; 

import java.awt.geom.Point2D;

import jab.module.Module;
import jab.module.Movement;

/*
   Le robot se deplace dans un coin par ce chamian :
   			2
 			4     5
 			7
 			1  3  6  8
 			
   Wiki pages about this feature :
   http://robowiki.net/wiki/Corner_Movement
 */
public  class  CornerMovement  extends Movement {

	static final int PATTERN_LENGTH = 8;
	static final String cordsX = ("" + (char)30 + (char)30 + (char)90 + (char)30 + (char)150 + (char)150 + (char)30 + (char)210);
	static final String cordsY = ("" + (char)30 + (char)210 + (char)30 + (char)150 + (char)150 + (char)30 + (char)90 + (char)30);
	static double direction = 41*Math.PI/2;

	static double iX;
	static double iY;
	static int index = 0;

	public CornerMovement(Module bot) {
		super(bot);
	}

	public void move() {				
		if (bot.enemy!=null) {
			setDirection();
			bot.setAhead(direction);
			bot.setTurnRightRadians(robocode.util.Utils.normalRelativeAngle(Math.atan2(iX-bot.getX(), iY-bot.getY()) + Math.PI/2-direction - bot.getHeadingRadians()));
		}
	}

	// change directio c-a-d va au prochain point i(cordsXi, cordsYi)
	private void setDirection() {
		iY = cordsY.charAt(index);
		if (bot.getY() > 500)
			iY = bot.getBattleFieldHeight()-iY;
		iX = cordsX.charAt(index);
		if (bot.getX() > 500)
			iX = bot.getBattleFieldWidth()-iX;
		if (Point2D.distance(iX, iY, bot.getX(), bot.getY()) < 10)
		{
			direction = -direction;
			index = (index+1)%PATTERN_LENGTH;
		}
	}
}
