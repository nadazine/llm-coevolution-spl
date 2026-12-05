package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        BotInfo enemy = getBotInfo(e.getName());
        if (enemy.distance < 150) {
            bot.setFire(3);
        }
    }

    @Override
    public void onTick() {
        // Additional logic if needed
    }
}