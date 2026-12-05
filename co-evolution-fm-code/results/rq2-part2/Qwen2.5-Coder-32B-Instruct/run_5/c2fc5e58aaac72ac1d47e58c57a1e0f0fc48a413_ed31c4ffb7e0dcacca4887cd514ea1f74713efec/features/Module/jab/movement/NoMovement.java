package jab.movement;

import jab.module.Module;

public class NoMovement extends Movement {

    public NoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // No movement logic here
    }

}