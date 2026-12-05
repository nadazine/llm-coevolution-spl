package jab.gun;

import jab.module.Module;

public class DistancePowerGun extends Gun {
    private double basePower = 1.0;

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double distance = bot.radar.getClosestEnemy().distance;
        double power = basePower * (distance + 1) / (distance + 100);
        // Additional logic to set power
    }
}