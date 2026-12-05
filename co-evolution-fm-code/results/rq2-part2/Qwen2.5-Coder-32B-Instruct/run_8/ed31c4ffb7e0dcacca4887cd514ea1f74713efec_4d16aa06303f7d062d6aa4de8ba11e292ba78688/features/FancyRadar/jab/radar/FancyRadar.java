package jab.radar;
import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class FancyRadar extends Module.Radar {

    public FancyRadar(Module bot) {
        super(bot);
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implementation of FancyRadar
        setAdjustRadarForGunTurn(true);
        radarRight(30);
    }
}