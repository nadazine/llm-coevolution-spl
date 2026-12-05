package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class HeadOnRammingMovement extends Movement {

    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement head-on ramming movement logic here
        if (bot.scannedRobot) {
            bot.turnRight(bot.absoluteBearing);
            bot.ahead(100);
        }
    }

}