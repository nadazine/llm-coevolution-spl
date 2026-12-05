package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class LinearTargeting extends Targeting {
    public LinearTargeting(Module bot) {
        super(bot);
    }
    public void target() {
        if (bot.enemy != null) {
            module.turnTo(bot.enemy.bearing);
            module.fire(1.0);
        }
    }
}