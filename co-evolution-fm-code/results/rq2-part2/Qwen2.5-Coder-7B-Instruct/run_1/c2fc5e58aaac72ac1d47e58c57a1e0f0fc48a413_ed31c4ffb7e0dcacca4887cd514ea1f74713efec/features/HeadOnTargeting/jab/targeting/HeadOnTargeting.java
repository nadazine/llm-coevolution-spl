package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class HeadOnTargeting extends Targeting {
    public HeadOnTargeting(Module bot) {
        super(bot);
    }
    public void target() {
        if (bot.enemy != null) {
            module.turnTo(bot.enemy.bearing);
        }
    }
}