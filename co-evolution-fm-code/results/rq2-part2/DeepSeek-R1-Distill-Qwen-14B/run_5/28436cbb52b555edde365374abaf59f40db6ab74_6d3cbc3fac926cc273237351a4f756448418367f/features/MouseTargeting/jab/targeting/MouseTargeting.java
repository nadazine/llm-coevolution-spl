package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class MouseTargeting extends Targeting {
    public MouseTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Target based on mouse position
        bot.direction = bot.mouseX * 2 - bot.x;
    }
}