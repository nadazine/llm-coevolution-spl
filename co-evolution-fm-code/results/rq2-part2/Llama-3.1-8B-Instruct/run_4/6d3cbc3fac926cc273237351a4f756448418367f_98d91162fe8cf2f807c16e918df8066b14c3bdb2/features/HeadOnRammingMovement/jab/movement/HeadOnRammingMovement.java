package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class HeadOnRammingMovement implements Movement {

    private Module bot;

    public HeadOnRammingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Head-on ramming movement logic here
    }

}