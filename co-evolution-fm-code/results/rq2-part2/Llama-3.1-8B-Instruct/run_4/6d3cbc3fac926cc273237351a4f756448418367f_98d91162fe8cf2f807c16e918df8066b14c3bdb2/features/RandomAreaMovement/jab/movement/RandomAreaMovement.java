package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class RandomAreaMovement implements Movement {

    private Module bot;

    public RandomAreaMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Random area movement logic here
    }

}