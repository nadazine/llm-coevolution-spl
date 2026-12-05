package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class LinearRammingMovement extends Movement {

    public LinearRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement linear ramming movement logic here
        if (bot.scannedRobot) {
            bot.turnRight(bot.absoluteBearing);
            bot.ahead(100);
        }
    }

}