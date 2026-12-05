package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class AreaTargeting extends Targeting {

    public AreaTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement area targeting logic
        // Example: Aim in a specific area of the battlefield
        bot.setFire(bot.MAX_BULLET_POWER);
    }

}