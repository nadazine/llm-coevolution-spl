package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class CircularRammingMovement implements Movement {

    private Module bot;

    public CircularRammingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Circular ramming movement logic here
    }

}