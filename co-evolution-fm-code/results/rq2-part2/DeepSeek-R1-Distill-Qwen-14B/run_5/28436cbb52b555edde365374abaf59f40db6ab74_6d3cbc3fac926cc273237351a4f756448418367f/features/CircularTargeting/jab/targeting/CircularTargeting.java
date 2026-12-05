package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class CircularTargeting extends Targeting {
    public CircularTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implementation for circular targeting strategy
        bot.direction = bot.getTarget_heading() + 180;
    }
}