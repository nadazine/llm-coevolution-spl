package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class SpotlightLock extends Module.Radar {

    public SpotlightLock(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of SpotlightLock
        setAdjustRadarForGunTurn(true);
        radarRight(10);
    }
}