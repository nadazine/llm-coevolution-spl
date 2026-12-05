package jab.movement;

import jab.module.Module;

public class TimeBasedRandomMovement implements Movement {
    Module bot;

    public TimeBasedRandomMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for TimeBasedRandomMovement
        double timeFactor = Math.sin(System.currentTimeMillis() / 1000.0);
        bot.setDirection(timeFactor * 180);
    }
}