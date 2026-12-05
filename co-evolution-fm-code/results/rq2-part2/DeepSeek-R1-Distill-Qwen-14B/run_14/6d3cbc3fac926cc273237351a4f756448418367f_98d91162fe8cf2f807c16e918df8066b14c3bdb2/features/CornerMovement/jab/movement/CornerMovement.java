package jab.movement;

import jab.module.Module;

public class CornerMovement implements Movement {
    Module bot;

    public CornerMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for CornerMovement
        if (bot.getMapPosition().x < 10) {
            bot.setDirection(0);
        } else if (bot.getMapPosition().x > 1390) {
            bot.setDirection(180);
        }
    }
}