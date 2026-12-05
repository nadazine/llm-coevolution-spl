package jab.gun;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class FireWhenEnemyCloseGun extends Module {

    public FireWhenEnemyCloseGun(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        if (e.getDistance() < 200) {
            bot.setFire(3);
        }
    }
}