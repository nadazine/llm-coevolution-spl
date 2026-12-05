package jab.movement;

import jab.ModuleBot;

public class KeyboardMovement implements Movement {

    private ModuleBot bot;

    public KeyboardMovement(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Implement keyboard movement logic
    }
}