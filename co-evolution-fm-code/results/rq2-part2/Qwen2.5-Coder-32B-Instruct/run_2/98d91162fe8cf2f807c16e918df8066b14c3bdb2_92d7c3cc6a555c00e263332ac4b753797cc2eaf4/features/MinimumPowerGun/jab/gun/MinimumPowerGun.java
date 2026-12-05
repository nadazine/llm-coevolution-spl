package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class MinimumPowerGun extends Module {

    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.fireBullet(1);
    }
}