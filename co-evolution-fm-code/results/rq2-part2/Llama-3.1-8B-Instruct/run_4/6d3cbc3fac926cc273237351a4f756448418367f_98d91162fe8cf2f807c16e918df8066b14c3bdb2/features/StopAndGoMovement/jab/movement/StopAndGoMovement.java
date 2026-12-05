package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class StopAndGoMovement implements Movement {

    private Module bot;

    public StopAndGoMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Stop and go movement logic here
    }

}