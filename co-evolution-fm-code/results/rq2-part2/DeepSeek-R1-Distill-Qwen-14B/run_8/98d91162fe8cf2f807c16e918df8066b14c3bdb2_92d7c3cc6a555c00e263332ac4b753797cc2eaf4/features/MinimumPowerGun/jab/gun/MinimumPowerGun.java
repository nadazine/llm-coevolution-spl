package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;

public class MinimumPowerGun extends Module {

    private BotInfo enemy;
    private double power;
    private double fixedPower;

    public MinimumPowerGun(Module bot) {
        super(bot);
        fixedPower = 1.0;
        enemy = bot.enemy;
    }

    public void setFixedPower(double power) {
        fixedPower = power;
    }

    public double getPower() {
        if (enemy != null && enemy.isAlive()) {
            return fixedPower;
        }
        return 0.0;
    }
}