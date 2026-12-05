package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class TimeBasedRandomMovement implements Movement {

    private Module bot;

    public TimeBasedRandomMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Time-based random movement logic here
    }

}