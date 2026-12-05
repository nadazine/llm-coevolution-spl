package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void execute() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double power = Math.min(3.0, enemy.energy / 40);
            bot.setFire(power);
        }
    }
}