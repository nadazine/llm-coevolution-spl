package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class BasicRandomMovement extends Movement {

    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic random movement logic here
        bot.ahead(Math.random() * 100);
        bot.turnRight(Math.random() * 360);
    }

}