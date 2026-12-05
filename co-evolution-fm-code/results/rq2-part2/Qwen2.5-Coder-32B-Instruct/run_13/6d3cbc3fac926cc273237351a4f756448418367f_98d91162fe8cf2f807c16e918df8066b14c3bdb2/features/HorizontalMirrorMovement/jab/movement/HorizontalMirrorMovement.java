package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class HorizontalMirrorMovement extends Movement {

    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement horizontal mirror movement logic here
        bot.turnRight(Math.abs(bot.absoluteBearing));
        bot.ahead(100);
    }

}