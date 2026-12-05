package jab.movement;

import jab.module.Module;

public class RelativeMirrorMovement implements Movement {
    Module bot;

    public RelativeMirrorMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for RelativeMirrorMovement
        bot.setDirection(0);
    }
}