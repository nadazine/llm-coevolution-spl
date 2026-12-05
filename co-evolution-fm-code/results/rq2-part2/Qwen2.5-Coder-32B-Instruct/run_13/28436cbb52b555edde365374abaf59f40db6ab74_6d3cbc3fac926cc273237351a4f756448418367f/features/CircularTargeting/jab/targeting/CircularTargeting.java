package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class CircularTargeting extends Targeting {

    public CircularTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement circular targeting logic
        // Example: Calculate and set the target position in a circular pattern
        bot.setTarget(bot.enemy.x + 100 * Math.cos(bot.getRoundTime()), bot.enemy.y + 100 * Math.sin(bot.getRoundTime()));
    }

}