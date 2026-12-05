package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;

public class PowerAccordingToEnemyEnergyGun extends Gun {

    public PowerAccordingToEnemyEnergyGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void run() {
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot() {
        BotInfo enemy = bot.getBotInfo(bot.getEnemy());
        double power = Math.min(enemy.energy, 3);
        bot.fire(power);
    }
}