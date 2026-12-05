package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class DistancePowerGun extends Module {

    private BotInfo enemy;
    private double power;
    private double maxPower;
    private double minPower;

    public DistancePowerGun(Module bot) {
        super(bot);
        maxPower = 3.0;
        minPower = 0.5;
        enemy = bot.enemy;
    }

    public double getPower() {
        return power;
    }

    public void setMaxPower(double power) {
        maxPower = power;
    }

    public void setMinPower(double power) {
        minPower = power;
    }

    public double calculatePower() {
        double distance = enemy.distance;
        double normalizedDistance = (distance - minPower) / (maxPower - minPower);
        if (normalizedDistance < 0) normalizedDistance = 0;
        if (normalizedDistance > 1) normalizedDistance = 1;
        power = maxPower - (maxPower - minPower) * normalizedDistance;
        return power;
    }
}