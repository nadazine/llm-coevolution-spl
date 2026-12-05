package jab.movement;

import jab.module.Module;

public class LinearRammingMovement implements Movement {
    Module bot;

    public LinearRammingMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for LinearRammingMovement
        bot.setDirection(0);
        bot.setMaxVelocity(10);
    }
}