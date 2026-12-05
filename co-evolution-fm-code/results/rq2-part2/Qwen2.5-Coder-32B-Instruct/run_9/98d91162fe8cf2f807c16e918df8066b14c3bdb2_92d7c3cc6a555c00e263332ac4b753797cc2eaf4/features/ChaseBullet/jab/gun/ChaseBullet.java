package jab.gun;

import jab.module.BotInfo;
import jab.module.Gun;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class ChaseBullet extends Gun {

    public ChaseBullet(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void execute() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            bot.setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngleRadians(bot.enemy.absoluteBearingRadians - bot.getGunHeadingRadians()));
            bot.setFire(2);
        }
    }
}