package jab.movement;

import jab.module.Module;

public class MinimumRiskMovement implements Movement {
    Module bot;

    public MinimumRiskMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for MinimumRiskMovement
        // Example: Stay near wall
        bot.setDirection(90);
    }
}