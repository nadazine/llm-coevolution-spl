package jab.movement;

import jab.module.Module;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    public void move() {
        // do nothing
    }

}