package jab.movement;

import jab.module.Module;

public class StopAndGoMovement implements Movement {
    Module bot;

    public StopAndGoMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for StopAndGoMovement
        if (Math.random() < 0.5) {
            bot.setDirection(0);
        } else {
            bot.setDirection(180);
        }
    }
}