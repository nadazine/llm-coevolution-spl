package jab.radar;  
 
import jab.module.Module;
import jab.module.Radar;
import robocode.ScannedRobotEvent;  
 
/**
 * 
 * @author Hacene KASDI
 * 
 * Inspired of LazyLock <a href="http://old.robowiki.net/robowiki?Radar">LazyLock</a>
 * 
 */
public   class   LazyLock   extends Radar {
	
	

	boolean needManualScan = false;
	
	public LazyLock(Module bot) {
		super(bot);
	}
 
	public void scan(){
		
		if(bot.getRadarTurnRemaining()== 0 && !needManualScan) {
		double radarOffset = Double.POSITIVE_INFINITY;
		bot.setTurnRadarRightRadians(radarOffset);
			}
		
		
		}
	
	 public void onScannedRobot(ScannedRobotEvent e) {
		 double  radarTurn = robocode.util.Utils.normalRelativeAngle(
			     e.getBearingRadians() + bot.getHeadingRadians() - bot.getRadarHeadingRadians() );
					bot.setTurnRadarRightRadians(radarTurn);
					needManualScan = (radarTurn == 0 );
	    }
	 

}
