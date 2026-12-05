package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class PerpendicularMovement extends Movement {

    public PerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular movement logic here
        bot.turnRight(90);
        bot.ahead(100);
    }

}