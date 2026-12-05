package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class FireWhenEnemyCloseGun extends Module {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        if (e.getDistance() < 200) {
            bot.fireBullet(3);
        }
    }
}