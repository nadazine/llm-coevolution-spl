package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class GuessFactorTargeting extends Targeting {
    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        double guessFactor = bot.radar.getGuessFactor();
        // Implement targeting logic based on guess factor
    }
}