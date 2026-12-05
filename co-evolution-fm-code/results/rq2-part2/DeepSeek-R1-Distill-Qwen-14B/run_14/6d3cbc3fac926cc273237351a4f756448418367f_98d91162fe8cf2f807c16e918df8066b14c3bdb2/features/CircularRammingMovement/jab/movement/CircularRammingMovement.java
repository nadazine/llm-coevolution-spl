package jab.movement;

import jab.module.Module;

public class CircularRammingMovement implements Movement {
    Module bot;

    public CircularRammingMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for CircularRammingMovement
        bot.setDirection(0);
        bot.setMaxVelocity(8);
    }
}