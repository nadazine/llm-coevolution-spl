package jab.movement;

import jab.module.Module;

public class PerpendicularMovement implements Movement {
    Module bot;

    public PerpendicularMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for PerpendicularMovement
        bot.setDirection(90);
    }
}