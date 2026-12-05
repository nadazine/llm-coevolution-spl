package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PatternMatchingGun extends Targeting {
    public PatternMatchingGun(Module bot) {
        super(bot);
    }

    public void target() {
        // Use pattern matching in gun targeting
        // Placeholder implementation
        bot.gunDirection = bot.getTarget_heading();
    }
}