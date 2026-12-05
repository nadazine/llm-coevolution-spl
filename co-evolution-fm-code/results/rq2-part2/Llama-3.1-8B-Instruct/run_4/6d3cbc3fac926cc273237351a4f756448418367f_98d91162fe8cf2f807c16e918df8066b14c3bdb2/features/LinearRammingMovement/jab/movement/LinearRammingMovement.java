package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class LinearRammingMovement implements Movement {

    private Module bot;

    public LinearRammingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Linear ramming movement logic here
    }

}