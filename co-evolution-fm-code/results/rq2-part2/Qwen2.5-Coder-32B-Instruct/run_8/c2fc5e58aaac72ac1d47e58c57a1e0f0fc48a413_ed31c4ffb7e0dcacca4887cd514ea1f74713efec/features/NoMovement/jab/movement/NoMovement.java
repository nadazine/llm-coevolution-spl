package jab.movement;

import jab.Module;

public class NoMovement extends Movement {
    public NoMovement(Module bot) {
        super(bot);
    }

    public void move() {
        // No movement logic here
    }
}