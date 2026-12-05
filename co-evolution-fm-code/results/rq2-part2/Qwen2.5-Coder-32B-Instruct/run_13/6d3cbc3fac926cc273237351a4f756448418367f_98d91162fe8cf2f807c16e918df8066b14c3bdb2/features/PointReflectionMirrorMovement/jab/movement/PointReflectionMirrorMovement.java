package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class PointReflectionMirrorMovement extends Movement {

    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement point reflection mirror movement logic here
        bot.turnRight(bot.absoluteBearing + 180);
        bot.ahead(100);
    }

}