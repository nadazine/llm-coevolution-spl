package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class BasicRandomMovement implements Movement {
    private BotInfo botInfo;

    public BasicRandomMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of BasicRandomMovement
    }
}