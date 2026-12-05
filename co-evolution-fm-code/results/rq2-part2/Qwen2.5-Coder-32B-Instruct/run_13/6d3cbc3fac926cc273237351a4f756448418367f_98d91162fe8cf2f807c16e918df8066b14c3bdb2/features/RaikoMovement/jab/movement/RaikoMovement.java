package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class RaikoMovement extends Movement {

    public RaikoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement raiko movement logic here
        bot.turnRight(10);
        bot.ahead(100);
    }

}