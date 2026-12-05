package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class PatternMatchingGun extends Targeting {
    public PatternMatchingGun(Module bot) {
        super(bot);
    }

    public void aim() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            // Apply pattern matching to aim
        }
    }
}