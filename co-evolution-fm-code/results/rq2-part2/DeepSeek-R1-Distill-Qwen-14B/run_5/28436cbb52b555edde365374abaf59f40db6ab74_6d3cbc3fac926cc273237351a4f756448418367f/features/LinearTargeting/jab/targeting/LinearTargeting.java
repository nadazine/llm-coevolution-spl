package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class LinearTargeting extends Targeting {
    public LinearTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        bot.direction = bot.getTarget_heading();
    }
}