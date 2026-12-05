package jab.radar;

import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class FactorLock extends Module {

    private double factor;

    public FactorLock(Module bot, double factor) {
        super(bot);
        this.factor = factor;
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implement FactorLock logic here
        // Example: radar.setTurnRightRadians(bot.enemy.getBearingRadians() * factor);
    }
}