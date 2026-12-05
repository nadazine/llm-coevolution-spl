package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class OscillatorMovement extends Movement {

    public OscillatorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement oscillator movement logic here
        bot.turnRight(10);
        bot.ahead(50);
        bot.turnLeft(20);
        bot.ahead(50);
    }

}