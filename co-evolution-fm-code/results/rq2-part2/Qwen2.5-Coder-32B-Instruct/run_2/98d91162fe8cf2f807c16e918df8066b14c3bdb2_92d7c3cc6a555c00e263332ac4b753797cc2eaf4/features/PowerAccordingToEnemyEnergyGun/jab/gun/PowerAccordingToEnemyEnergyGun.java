package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnemyEnergyGun extends Module {

    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double bulletPower = Math.min(3, e.getEnergy() / 20);
        bot.fireBullet(bulletPower);
    }
}