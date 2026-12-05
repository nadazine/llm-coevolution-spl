package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class TheInfinityLockRadar extends Module.Radar {

    public TheInfinityLockRadar(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of TheInfinityLockRadar
        setAdjustRadarForGunTurn(true);
        radarRight(360);
    }
}