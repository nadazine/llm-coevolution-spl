package jab.gun;

import jab.module.Gun;
import jab.module.BotInfo;
import robocode.HitRobotEvent;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        if (e.getDistance() < 200) {
            fire(3);
        }
    }

    @Override
    public void onHitRobot(HitRobotEvent event) {
        // Optional behavior on hitting an enemy
    }
}