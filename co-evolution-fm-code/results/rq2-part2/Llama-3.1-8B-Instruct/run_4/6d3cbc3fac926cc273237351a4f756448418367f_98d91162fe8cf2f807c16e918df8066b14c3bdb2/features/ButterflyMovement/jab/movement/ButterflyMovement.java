package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class ButterflyMovement implements Movement {

    private Module bot;

    public ButterflyMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Butterfly movement logic here
    }

}