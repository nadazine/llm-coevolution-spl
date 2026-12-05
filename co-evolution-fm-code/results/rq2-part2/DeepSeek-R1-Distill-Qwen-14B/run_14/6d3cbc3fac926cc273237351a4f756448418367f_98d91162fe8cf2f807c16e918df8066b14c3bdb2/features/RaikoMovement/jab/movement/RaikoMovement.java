package jab.movement;

import jab.module.Module;

public class RaikoMovement implements Movement {
    Module bot;

    public RaikoMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for RaikoMovement
        bot.setDirection(0);
    }
}