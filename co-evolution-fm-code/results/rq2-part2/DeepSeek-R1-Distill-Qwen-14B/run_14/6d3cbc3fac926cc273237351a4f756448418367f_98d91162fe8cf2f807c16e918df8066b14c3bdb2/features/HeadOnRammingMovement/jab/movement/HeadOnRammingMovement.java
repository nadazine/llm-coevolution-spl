package jab.movement;

import jab.module.Module;

public class HeadOnRammingMovement implements Movement {
    Module bot;

    public HeadOnRammingMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for HeadOnRammingMovement
        bot.setDirection(0);
        bot.setMaxVelocity(8);
    }
}