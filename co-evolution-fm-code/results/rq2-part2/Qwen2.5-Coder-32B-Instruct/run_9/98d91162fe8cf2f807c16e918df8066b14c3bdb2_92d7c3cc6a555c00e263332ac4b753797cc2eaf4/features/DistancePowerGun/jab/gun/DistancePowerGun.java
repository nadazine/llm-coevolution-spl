package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void execute() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(3.0, 2000.0 / enemy.distance);
            bot.setFire(power);
        }
    }
}