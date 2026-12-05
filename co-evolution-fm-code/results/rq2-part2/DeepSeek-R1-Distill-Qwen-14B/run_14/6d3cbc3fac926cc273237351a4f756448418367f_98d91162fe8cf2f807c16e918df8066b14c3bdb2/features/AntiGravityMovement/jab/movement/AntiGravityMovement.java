package jab.movement;

import jab.module.Module;

public class AntiGravityMovement implements Movement {
    Module bot;

    public AntiGravityMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for AntiGravityMovement
        bot.setDirection(0);
    }
}