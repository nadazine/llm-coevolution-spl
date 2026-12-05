package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class CornerMovement implements Movement {

    private Module bot;

    public CornerMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Corner movement logic here
    }

}