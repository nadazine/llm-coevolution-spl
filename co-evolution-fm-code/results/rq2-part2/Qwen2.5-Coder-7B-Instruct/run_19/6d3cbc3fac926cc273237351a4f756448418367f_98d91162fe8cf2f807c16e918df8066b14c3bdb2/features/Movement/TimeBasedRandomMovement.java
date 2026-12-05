package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class TimeBasedRandomMovement implements Movement {
    private BotInfo botInfo;

    public TimeBasedRandomMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of TimeBasedRandomMovement
    }
}