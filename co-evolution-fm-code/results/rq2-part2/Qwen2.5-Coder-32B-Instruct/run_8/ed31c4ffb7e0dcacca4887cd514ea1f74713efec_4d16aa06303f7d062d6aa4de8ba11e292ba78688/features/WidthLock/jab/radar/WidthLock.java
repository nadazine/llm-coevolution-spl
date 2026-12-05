package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class WidthLock extends Module.Radar {

    public WidthLock(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of WidthLock
        setAdjustRadarForGunTurn(true);
        radarRight(bot.getWidth());
    }
}