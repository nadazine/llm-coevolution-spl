package jab.movement;

import jab.module.Module;

public class NoMovement implements Movement {
    Module bot;

    public NoMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // No movement
    }
}