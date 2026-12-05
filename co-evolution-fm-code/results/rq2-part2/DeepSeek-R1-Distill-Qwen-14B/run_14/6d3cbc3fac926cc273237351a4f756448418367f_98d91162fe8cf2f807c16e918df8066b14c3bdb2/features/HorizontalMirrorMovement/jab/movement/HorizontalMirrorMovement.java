package jab.movement;

import jab.module.Module;

public class HorizontalMirrorMovement implements Movement {
    Module bot;

    public HorizontalMirrorMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for HorizontalMirrorMovement
        bot.setDirection(180);
    }
}