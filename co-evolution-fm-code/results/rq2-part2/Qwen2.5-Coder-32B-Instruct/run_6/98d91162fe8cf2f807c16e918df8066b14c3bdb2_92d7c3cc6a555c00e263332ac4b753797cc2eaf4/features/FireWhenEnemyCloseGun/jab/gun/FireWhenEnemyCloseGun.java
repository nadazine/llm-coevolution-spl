package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {
    public FireWhenEnemyCloseGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        if (e.getDistance() < 150) {
            bot.fire(3);
        }
    }
}