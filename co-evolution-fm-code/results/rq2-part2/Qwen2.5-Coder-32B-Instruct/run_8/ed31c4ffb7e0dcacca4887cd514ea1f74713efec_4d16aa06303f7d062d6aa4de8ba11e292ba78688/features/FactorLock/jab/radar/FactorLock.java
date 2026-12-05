package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class FactorLock extends Module.Radar {

    private double factor = 2.5;

    public FactorLock(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of FactorLock
        setAdjustRadarForGunTurn(true);
        radarRight(360 * factor);
    }
}