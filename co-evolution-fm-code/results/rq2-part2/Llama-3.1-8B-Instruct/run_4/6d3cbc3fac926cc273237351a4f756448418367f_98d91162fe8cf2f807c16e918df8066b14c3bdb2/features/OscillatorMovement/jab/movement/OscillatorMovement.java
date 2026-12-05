package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class OscillatorMovement implements Movement {

    private Module bot;

    public OscillatorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Oscillator movement logic here
    }

}