package jab.movement;

import jab.module.Module;

public class BasicPerpendicularMovement implements Movement {
    Module bot;

    public BasicPerpendicularMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for BasicPerpendicularMovement
        bot.setDirection(90);
    }
}