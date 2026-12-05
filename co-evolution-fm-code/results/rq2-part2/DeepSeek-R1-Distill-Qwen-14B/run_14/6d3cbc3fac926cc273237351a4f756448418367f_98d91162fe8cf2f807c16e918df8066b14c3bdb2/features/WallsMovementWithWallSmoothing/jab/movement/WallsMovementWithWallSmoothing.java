package jab.movement;

import jab.module.Module;

public class WallsMovementWithWallSmoothing implements Movement {
    Module bot;

    public WallsMovementWithWallSmoothing(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for WallsMovementWithWallSmoothing
        bot.setDirection(180);
    }
}