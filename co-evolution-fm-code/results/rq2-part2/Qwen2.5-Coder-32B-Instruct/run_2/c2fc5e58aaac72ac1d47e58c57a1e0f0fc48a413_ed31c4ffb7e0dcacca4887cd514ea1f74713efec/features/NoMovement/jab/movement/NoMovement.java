package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // No movement logic
    }

}