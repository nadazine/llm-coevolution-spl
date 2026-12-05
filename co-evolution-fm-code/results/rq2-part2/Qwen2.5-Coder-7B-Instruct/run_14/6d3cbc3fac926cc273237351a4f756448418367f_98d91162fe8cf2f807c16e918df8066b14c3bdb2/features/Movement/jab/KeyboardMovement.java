package jab.movement;

import jab.module.Module;
import jab.module.Movement;

class KeyboardMovement implements Movement {
    private Module bot;

    public KeyboardMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Implementation for keyboard movement
    }
}