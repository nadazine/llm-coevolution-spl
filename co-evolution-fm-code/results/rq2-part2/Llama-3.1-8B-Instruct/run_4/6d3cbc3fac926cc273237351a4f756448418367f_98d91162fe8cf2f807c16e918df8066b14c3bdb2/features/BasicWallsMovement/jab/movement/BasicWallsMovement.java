package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class BasicWallsMovement implements Movement {

    private Module bot;

    public BasicWallsMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic walls movement logic here
    }

}