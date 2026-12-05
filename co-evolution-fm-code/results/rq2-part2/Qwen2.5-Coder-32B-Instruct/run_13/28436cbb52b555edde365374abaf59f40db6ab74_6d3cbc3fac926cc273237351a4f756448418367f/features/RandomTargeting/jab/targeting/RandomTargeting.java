package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;
import java.awt.Point;

public class RandomTargeting extends Targeting {

    public RandomTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement random targeting logic
        // Example: Set a random target position
        int randomX = (int) (Math.random() * bot.getBattleFieldWidth());
        int randomY = (int) (Math.random() * bot.getBattleFieldHeight());
        bot.setTarget(new Point(randomX, randomY));
    }

}