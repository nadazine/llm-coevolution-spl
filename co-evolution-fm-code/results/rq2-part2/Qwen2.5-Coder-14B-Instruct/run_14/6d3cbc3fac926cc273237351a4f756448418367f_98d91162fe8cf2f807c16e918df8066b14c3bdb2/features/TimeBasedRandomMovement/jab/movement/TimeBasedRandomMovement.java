package jab.movement;

import jab.ModuleBot;

public class TimeBasedRandomMovement implements Movement {

    private ModuleBot bot;

    public TimeBasedRandomMovement(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Implement time-based random movement logic
    }
}