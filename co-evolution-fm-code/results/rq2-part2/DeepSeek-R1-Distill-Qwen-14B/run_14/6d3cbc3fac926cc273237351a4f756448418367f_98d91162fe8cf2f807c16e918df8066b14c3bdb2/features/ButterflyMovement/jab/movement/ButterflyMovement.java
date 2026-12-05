package jab.movement;

import jab.module.Module;

public class ButterflyMovement implements Movement {
    Module bot;

    public ButterflyMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for ButterflyMovement
        bot.setDirection(0);
        bot.setMaxVelocity(6);
    }
}