package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class RelativeMirrorMovement extends Movement {

    public RelativeMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement relative mirror movement logic here
        bot.turnRight(bot.absoluteBearing + 90 * (Math.random() > 0.5 ? 1 : -1));
        bot.ahead(100);
    }

}