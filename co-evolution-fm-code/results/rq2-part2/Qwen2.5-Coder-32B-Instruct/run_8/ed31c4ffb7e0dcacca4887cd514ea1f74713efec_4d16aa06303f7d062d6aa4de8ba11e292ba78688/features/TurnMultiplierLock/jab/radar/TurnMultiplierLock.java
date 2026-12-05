package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class TurnMultiplierLock extends Module.Radar {

    private int multiplier = 2;

    public TurnMultiplierLock(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of TurnMultiplierLock
        setAdjustRadarForGunTurn(true);
        radarRight(360 * multiplier);
    }
}