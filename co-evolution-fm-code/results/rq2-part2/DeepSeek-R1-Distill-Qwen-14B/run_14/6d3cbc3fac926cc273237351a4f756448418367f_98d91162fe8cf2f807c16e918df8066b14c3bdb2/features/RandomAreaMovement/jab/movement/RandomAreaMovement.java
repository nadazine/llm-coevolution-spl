package jab.movement;

import jab.module.Module;

public class RandomAreaMovement implements Movement {
    Module bot;

    public RandomAreaMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for RandomAreaMovement
        bot.setDirection(Math.random() * 180 + 180);
    }
}