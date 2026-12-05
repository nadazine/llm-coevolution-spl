package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class HeadOnTargeting extends Targeting {
    public HeadOnTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        bot.direction = bot.getTarget_heading();
    }
}