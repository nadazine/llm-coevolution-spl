package jab.movement;

import jab.module.Module;

public class VerticalMirrorMovement implements Movement {
    Module bot;

    public VerticalMirrorMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for VerticalMirrorMovement
        bot.setDirection(90);
    }
}