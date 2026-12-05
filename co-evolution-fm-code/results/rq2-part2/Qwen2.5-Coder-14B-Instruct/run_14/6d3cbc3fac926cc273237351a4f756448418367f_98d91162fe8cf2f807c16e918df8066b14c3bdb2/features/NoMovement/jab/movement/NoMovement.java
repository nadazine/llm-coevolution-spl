package jab.movement;

import jab.ModuleBot;

public class NoMovement implements Movement {

    private ModuleBot bot;

    public NoMovement(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Implement no movement logic
    }
}