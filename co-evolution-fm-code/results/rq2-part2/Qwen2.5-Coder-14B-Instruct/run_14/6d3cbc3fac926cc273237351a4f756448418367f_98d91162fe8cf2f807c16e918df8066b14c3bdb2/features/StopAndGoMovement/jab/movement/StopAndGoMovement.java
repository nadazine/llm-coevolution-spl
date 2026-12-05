package jab.movement;

import jab.ModuleBot;

public class StopAndGoMovement implements Movement {

    private ModuleBot bot;

    public StopAndGoMovement(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Implement stop-and-go movement logic
    }
}