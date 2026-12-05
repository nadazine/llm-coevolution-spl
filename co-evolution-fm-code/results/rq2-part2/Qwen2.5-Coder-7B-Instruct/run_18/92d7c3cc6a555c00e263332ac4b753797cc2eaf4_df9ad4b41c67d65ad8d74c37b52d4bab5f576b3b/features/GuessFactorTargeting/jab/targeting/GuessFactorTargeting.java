package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class GuessFactorTargeting {
    private Module bot;

    public GuessFactorTargeting(Module bot) {
        this.bot = bot;
    }

    public void target() {
        double maxGuessFactor = 0;
        BotInfo selected = null;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate && Math.abs(e.guessFactor) > maxGuessFactor) {
                maxGuessFactor = Math.abs(e.guessFactor);
                selected = e;
            }
        }
        bot.enemy = selected;
    }
}