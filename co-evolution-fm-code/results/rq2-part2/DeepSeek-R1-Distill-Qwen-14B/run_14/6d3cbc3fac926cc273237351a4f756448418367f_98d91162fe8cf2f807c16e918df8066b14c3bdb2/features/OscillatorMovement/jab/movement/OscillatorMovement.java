package jab.movement;

import jab.module.Module;

public class OscillatorMovement implements Movement {
    Module bot;

    public OscillatorMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for OscillatorMovement
        double angle = Math.sin(System.currentTimeMillis() / 1000.0) * 180;
        bot.setDirection(angle);
    }
}