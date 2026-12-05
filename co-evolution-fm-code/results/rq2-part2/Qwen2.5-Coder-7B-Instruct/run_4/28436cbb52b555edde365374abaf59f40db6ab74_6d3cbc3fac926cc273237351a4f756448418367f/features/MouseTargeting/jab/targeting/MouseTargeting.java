package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class MouseTargeting extends Targeting {

    public MouseTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        if (bot.targetDir != bot.heading) {
            bot.turnLeft(bot.targetDir - bot.heading);
        }
    }
}