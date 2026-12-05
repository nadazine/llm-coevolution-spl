package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class PerpendicularMirrorMovement extends Movement {

    public PerpendicularMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular mirror movement logic here
        bot.turnRight(bot.absoluteBearing + 90);
        bot.ahead(100);
    }

}