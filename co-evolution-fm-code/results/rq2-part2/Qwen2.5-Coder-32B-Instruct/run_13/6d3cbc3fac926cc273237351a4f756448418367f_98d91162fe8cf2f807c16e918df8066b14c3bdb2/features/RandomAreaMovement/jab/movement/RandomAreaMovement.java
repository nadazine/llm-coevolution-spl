package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class RandomAreaMovement extends Movement {

    public RandomAreaMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement random area movement logic here
        bot.setRandomTarget();
        bot.moveToTarget();
    }

}