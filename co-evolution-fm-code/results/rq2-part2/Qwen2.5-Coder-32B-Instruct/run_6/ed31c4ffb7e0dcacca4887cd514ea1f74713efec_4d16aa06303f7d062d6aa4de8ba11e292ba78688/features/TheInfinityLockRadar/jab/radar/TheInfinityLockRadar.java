package jab.radar;

import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class TheInfinityLockRadar extends Module {

    public TheInfinityLockRadar(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implement TheInfinityLockRadar logic here
        // Example: radar.setTurnRightRadians(Double.POSITIVE_INFINITY);
    }
}