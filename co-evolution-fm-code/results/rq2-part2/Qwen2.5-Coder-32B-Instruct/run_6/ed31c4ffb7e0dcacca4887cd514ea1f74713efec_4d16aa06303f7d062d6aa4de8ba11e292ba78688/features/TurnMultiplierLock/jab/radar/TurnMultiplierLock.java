package jab.radar;

import jab.module.Module;
import robocode.RadarTurnCompleteEvent;

public class TurnMultiplierLock extends Module {

    private double turnMultiplier;

    public TurnMultiplierLock(Module bot, double turnMultiplier) {
        super(bot);
        this.turnMultiplier = turnMultiplier;
    }

    @Override
    public void onRadarTurnComplete(RadarTurnCompleteEvent event) {
        // Implement TurnMultiplierLock logic here
        // Example: radar.setTurnRightRadians(bot.enemy.getBearingRadians() * turnMultiplier);
    }
}