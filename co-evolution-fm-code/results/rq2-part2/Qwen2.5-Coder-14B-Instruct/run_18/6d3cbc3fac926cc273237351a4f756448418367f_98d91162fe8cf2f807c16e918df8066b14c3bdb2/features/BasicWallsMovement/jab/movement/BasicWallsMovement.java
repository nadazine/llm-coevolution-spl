package jab.movement;

import jab.ModuleBot;

public class BasicWallsMovement implements Movement {

    ModuleBot bot;

    public BasicWallsMovement(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic logic for moving within walls
    }
}