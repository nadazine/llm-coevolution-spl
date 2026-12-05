package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    public void move() {
        // No movement logic
    }

}