package jab.movement;

import jab.module.Module;

public class BasicRandomMovement implements Movement {
    Module bot;

    public BasicRandomMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for BasicRandomMovement
        bot.setDirection(Math.random() * 360);
    }
}