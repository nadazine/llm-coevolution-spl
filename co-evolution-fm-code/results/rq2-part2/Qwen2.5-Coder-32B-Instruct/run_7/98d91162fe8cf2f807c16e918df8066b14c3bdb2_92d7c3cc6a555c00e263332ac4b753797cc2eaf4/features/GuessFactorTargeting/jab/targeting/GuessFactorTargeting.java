package jab.targeting;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import javolution.util.FastList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        if (!e.teammate) {
            double guessFactor = 0;
            // Implement Guess Factor targeting logic here
            bot.setTurnGunRightRadians(Math.atan2(e.y - bot.y, e.x - bot.x) - bot.getGunHeadingRadians() + guessFactor);
            bot.fire(bot.getEnergy());
        }
    }
}