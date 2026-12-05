package jab.gun;

import robocode.RobotStatus;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        // Implement the logic for firing power based on distance to enemy.
        double power = 2.0 - (bot.enemy.distance / 200);
        bot.fire(power);
    }
}