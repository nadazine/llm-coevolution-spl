package jab.movement;

import jab.module.Module;
import jab.module.Movement;
import robocode.util.Utils;

/**
 * 
 * @author Mariene Wan
 * This type of movement is inspired from a website :
 *  @see <a href=" http://mark.random-article.com/weber/java/robocode/lesson5.html"> </a>
 *The robot is positioned perpendicular (90 degrees) to the enemy
 *
 */

public class BasicPerpendicularMovement extends Movement {
	private int wallMargin = 60; 
	private int tooCloseToWall = 0;
	public BasicPerpendicularMovement(Module bot) {
		super(bot);
		
	}
	public boolean test() {
		return (
			// we're too close to the left wall
			(bot.getX() <= wallMargin ||
			 // or we're too close to the right wall
			 bot.getX() >= bot.getBattleFieldWidth() - wallMargin ||
			 // or we're too close to the bottom wall
			 bot.getY() <= wallMargin ||
			 // or we're too close to the top wall
			 bot.getY() >= bot.getBattleFieldHeight() - wallMargin)
			);
		}

	public void move() {
		if (bot.enemy != null) {
			double enemyX =  bot.enemy.x ;
		    double enemyY =  bot.enemy.y  ;
			
		    bot.setMaxVelocity(Math.abs(bot.enemy.velocity));
		    goTo( enemyX, enemyY);
		    

		}
	}

	//pour savoir quelle direction bouger
	private byte movedirection = 1;
	
	private void goTo(double x, double y) {
		//permet d'orienter le bot
		//- (10* movedirection) evite les coins
		bot.setTurnRightRadians(bot.enemy.bearingRadians + Math.PI/2.0 - (0.26 * movedirection));
		//si je touche un truc
	    if (bot.getVelocity() == 0){
	    	movedirection *= -1;
	    }
	    if (tooCloseToWall> 0) tooCloseToWall--;
	    if (test()){
			// change de direction et s'eloigne
	    	if (tooCloseToWall <= 0) {
				tooCloseToWall += wallMargin;
				bot.setMaxVelocity (0); // s'arrete
			}
		}
	    bot.setAhead(movedirection*1000);
	}

}