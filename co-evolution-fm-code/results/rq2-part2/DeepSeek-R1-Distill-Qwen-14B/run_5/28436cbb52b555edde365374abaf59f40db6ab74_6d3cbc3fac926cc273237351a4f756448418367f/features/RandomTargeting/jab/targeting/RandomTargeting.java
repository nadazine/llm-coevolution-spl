package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class RandomTargeting extends Targeting {
    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Randomly select a target direction
        double randomAngle = Math.random() * 360;
        bot.direction = randomAngle;
    }
}