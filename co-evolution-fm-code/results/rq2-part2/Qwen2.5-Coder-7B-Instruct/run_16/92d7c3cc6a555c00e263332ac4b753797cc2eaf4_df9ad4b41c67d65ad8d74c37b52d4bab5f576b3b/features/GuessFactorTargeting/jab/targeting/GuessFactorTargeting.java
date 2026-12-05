package jab.targeting;

import jab.module.BotInfo;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Simple targeting logic based on guess factor
        double bestGuessFactor = 0.0;
        BotInfo target = null;
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (!botInfo.teammate && botInfo.guessFactor > bestGuessFactor) {
                bestGuessFactor = botInfo.guessFactor;
                target = botInfo;
            }
        }
        bot.enemy = target;
    }
}