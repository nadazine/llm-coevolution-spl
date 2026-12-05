package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class AngularTargeting extends Targeting {
    public AngularTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Target based on angular velocity
        bot.direction = bot.getTarget_heading() + bot.getTarget.angularVelocity;
    }
}