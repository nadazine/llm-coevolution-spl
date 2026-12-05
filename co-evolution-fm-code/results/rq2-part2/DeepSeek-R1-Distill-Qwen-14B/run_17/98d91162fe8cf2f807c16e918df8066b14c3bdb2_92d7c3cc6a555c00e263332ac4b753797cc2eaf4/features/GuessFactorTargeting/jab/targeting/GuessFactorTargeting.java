package jab.targeting;

import jab.module.BotInfo;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {
    private double guessFactor = 0.5;

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        if (bot.radarInfo != null && bot.radarInfo.lastEnemy != null) {
            bot.guessFactor = bot.radarInfo.lastEnemy.guessFactor;
        }
    }
}