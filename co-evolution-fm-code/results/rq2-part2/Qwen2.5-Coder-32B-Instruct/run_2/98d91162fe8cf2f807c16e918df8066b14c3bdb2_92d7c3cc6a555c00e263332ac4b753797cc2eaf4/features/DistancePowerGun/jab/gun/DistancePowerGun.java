package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class DistancePowerGun extends Module {

    public DistancePowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double bulletPower = Math.min(3, 180 / e.getDistance());
        bot.fireBullet(bulletPower);
    }
}