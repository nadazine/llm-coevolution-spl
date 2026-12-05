package jab.movement;

import jab.module.Module;

public class BasicWallsMovement implements Movement {
    Module bot;

    public BasicWallsMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for BasicWallsMovement
        bot.setDirection(0);
    }
}