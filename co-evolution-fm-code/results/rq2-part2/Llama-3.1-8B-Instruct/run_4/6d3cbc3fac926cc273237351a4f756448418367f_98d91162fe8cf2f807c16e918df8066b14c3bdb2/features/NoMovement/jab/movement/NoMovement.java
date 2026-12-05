package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class NoMovement implements Movement {

    private Module bot;

    public NoMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // No movement logic here
    }

}