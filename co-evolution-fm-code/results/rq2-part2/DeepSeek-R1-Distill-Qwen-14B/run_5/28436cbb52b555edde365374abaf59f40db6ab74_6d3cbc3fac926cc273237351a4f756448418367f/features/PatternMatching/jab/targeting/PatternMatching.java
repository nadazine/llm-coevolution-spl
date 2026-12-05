package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PatternMatching extends Targeting {
    public PatternMatching(Module bot) {
        super(bot);
    }

    public void target() {
        // Match enemy's pattern to predict target
        // Placeholder implementation
        bot.direction = bot.getTarget_heading();
    }
}