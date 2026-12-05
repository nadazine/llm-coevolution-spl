package jab.targeting;

import jab.module.BotInfo;
import jab.module.Gun;
import jab.module.Targeting;
import robocode.AdvancedRobot;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(AdvancedRobot bot, Gun gun) {
        super(bot, gun);
    }

    @Override
    public void run() {
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot() {
        BotInfo enemy = bot.getBotInfo(bot.getEnemy());
        double guessFactor = Math.sin((bot.getTime() % (2 * Math.PI)));
        bot.setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(gun.getGunHeadingRadians() - enemy.heading + guessFactor));
        gun.onScannedRobot();
    }
}