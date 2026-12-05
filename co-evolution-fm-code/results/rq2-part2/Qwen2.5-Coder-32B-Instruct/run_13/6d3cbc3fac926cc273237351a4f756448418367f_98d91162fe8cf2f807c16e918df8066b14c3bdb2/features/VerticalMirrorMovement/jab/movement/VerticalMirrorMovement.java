package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class VerticalMirrorMovement extends Movement {

    public VerticalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement vertical mirror movement logic here
        bot.turnRight(Math.abs(bot.absoluteBearing - 90));
        bot.ahead(100);
    }

}