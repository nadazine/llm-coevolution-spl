package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class TimeBasedRandomMovement extends Movement {

    public TimeBasedRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement time-based random movement logic here
        long time = System.currentTimeMillis() % 1000;
        bot.ahead(time);
        bot.turnRight(time);
    }

}