package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class LazyLock extends Module.Radar {

    public LazyLock(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of LazyLock
        setAdjustRadarForGunTurn(true);
        radarRight(5);
    }
}