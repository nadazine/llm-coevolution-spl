package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;

public class AreaTargeting extends Targeting {
    public AreaTargeting(Module bot) {
        super(bot);
    }

    public void aim() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            // Calculate area for targeting and set gun angle accordingly
        }
    }
}