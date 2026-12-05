package jab.movement;

import jab.module.Module;

public class DistancingMovement implements Movement {
    Module bot;

    public DistancingMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for DistancingMovement
        if (bot.distanceToEnemy < 100) {
            bot.setDirection(180);
        } else {
            bot.setDirection(0);
        }
    }
}