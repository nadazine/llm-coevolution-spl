package jab.radar;  
 
import jab.module.Module;
import jab.module.Radar;  
 
/**
 * 
 * @author Hacene KASDI
 * 
 * Inspired of Infinity Lock <a href="http://old.robowiki.net/robowiki?Radar/RadarBot">Infinity Lock</a>
 * Very small code size 
 * High slip rate (between 2 to 5 times a round) 
 */
public   class  TheInfinityLockRadar   extends Radar {
	
	
 
	public TheInfinityLockRadar(Module bot) {
		super(bot);
	}
 
	public void scan(){
		
		double radarOffset = Double.POSITIVE_INFINITY;
		bot.setTurnRadarRightRadians(radarOffset);
	}

}
