package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class AreaTargeting extends Targeting {
    public AreaTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Target a specific area relative to the bot
        // Placeholder implementation
        bot.direction = bot.getTarget_heading() + 45;
    }
}