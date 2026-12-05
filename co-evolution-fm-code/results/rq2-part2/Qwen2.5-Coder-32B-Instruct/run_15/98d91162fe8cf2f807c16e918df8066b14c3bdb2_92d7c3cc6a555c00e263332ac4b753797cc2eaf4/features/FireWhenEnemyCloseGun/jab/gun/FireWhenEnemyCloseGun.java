package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(AdvancedRobot bot) {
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
        if (bot.getDistance(bot.getEnemy()) < 200) {
            bot.fire(1);
        }
    }

}