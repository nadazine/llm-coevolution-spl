package jab.movement;

import jab.module.Module;

public class MinimumRiskMovement {
    private Module bot;

    public MinimumRiskMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Simplified minimum risk movement for demonstration
        bot.setTurnBodyRight(360);
        bot.setMaxVelocity(8);
        bot.setFlagMoveForward(true);
    }
}