package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class NoMovement implements Movement {
    private BotInfo botInfo;

    public NoMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of NoMovement
    }
}