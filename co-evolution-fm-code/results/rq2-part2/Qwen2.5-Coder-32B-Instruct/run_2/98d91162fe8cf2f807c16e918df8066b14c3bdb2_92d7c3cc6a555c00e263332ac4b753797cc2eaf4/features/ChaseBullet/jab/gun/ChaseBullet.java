package jab.gun;

import jab.module.BotInfo;
import jab.module.Module;
import robocode.ScannedRobotEvent;

public class ChaseBullet extends Module {

    public ChaseBullet(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        if (bot.getOthers() == 1) {
            bot.setTurnGunRightRadians(bot.getHeadingRadians() + e.getBearingRadians() - bot.getGunHeadingRadians());
            bot.fireBullet(1);
        }
    }
}