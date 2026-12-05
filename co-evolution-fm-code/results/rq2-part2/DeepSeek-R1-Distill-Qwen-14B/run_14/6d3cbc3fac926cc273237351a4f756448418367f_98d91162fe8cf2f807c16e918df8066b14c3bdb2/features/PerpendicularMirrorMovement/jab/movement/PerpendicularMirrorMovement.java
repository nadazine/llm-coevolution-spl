package jab.movement;

import jab.module.Module;

public class PerpendicularMirrorMovement implements Movement {
    Module bot;

    public PerpendicularMirrorMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for PerpendicularMirrorMovement
        bot.setDirection(90);
    }
}