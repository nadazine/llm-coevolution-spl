package jab.movement;

import jab.ModuleBot;

public class TimeBasedRandomMovement implements Movement {

    ModuleBot bot;

    public TimeBasedRandomMovement(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Logic for time-based random movement
    }
}