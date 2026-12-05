package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class StopAndGoMovement implements Movement {
    private BotInfo botInfo;

    public StopAndGoMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of StopAndGoMovement
    }
}