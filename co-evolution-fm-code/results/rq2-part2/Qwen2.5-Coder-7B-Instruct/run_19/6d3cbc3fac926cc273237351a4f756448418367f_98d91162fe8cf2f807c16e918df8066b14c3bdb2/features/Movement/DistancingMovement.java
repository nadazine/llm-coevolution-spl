package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class DistancingMovement implements Movement {
    private BotInfo botInfo;

    public DistancingMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of DistancingMovement
    }
}