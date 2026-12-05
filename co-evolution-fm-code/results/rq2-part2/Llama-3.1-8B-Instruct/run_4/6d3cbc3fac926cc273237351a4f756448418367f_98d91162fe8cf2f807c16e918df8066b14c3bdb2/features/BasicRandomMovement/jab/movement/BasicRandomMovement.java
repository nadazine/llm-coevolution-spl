package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class BasicRandomMovement implements Movement {

    private Module bot;

    public BasicRandomMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic random movement logic here
    }

}