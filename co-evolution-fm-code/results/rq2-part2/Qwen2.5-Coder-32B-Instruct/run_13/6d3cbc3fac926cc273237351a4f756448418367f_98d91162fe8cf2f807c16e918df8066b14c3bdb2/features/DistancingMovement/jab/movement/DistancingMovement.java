package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class DistancingMovement extends Movement {

    public DistancingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement distancing movement logic here
        if (bot.scannedRobot) {
            bot.turnRight(bot.absoluteBearing + 180);
            bot.ahead(100);
        }
    }

}