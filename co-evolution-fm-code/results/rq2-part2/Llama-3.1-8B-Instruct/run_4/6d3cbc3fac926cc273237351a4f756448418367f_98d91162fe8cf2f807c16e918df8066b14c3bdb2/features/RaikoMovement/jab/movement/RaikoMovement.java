package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class RaikoMovement implements Movement {

    private Module bot;

    public RaikoMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Raiko movement logic here
    }

}