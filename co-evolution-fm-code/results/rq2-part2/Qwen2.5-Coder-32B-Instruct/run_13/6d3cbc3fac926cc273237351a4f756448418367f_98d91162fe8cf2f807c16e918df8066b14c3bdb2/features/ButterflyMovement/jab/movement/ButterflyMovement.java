package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class ButterflyMovement extends Movement {

    public ButterflyMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement butterfly movement logic here
        bot.turnRight(10);
        bot.ahead(100);
        bot.turnLeft(20);
        bot.ahead(50);
        bot.turnRight(30);
        bot.ahead(75);
    }

}