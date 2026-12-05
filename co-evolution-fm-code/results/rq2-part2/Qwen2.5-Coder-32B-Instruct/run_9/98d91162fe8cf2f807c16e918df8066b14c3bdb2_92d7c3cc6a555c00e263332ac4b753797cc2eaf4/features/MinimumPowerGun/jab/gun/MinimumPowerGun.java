package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;

public class MinimumPowerGun extends Gun {

    public MinimumPowerGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void execute() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            bot.setFire(0.1);
        }
    }
}