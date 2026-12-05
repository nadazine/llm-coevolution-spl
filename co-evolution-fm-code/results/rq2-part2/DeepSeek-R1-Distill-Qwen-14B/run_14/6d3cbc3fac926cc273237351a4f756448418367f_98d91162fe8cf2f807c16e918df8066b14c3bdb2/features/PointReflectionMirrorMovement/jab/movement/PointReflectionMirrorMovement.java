package jab.movement;

import jab.module.Module;

public class PointReflectionMirrorMovement implements Movement {
    Module bot;

    public PointReflectionMirrorMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for PointReflectionMirrorMovement
        bot.setDirection(180);
    }
}