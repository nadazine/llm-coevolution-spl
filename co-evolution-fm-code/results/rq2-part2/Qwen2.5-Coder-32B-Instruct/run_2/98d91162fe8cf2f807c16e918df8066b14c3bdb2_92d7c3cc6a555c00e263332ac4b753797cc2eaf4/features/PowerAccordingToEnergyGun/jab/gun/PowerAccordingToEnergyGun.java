package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class PowerAccordingToEnergyGun extends Module {

    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double bulletPower = Math.min(3, bot.getEnergy() / 15);
        bot.fireBullet(bulletPower);
    }
}