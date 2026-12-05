package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        double guessFactor = 0.5; // Example guess factor
        for (BotInfo enemy : bot.botsInfo.values()) {
            if (!enemy.teammate) {
                bot.angle = bot.getHeadingRadians() - Math.random() * Math.PI;
                if (Math.random() < guessFactor) {
                    bot.angle += (Math.random() - 0.5) * 2 * Math.PI * guessFactor;
                }
                break;
            }
        }
    }
}