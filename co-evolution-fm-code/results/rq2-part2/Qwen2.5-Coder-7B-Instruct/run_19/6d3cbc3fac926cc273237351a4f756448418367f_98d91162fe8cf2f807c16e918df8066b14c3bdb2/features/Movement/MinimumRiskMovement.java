package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class MinimumRiskMovement implements Movement {
    private BotInfo botInfo;

    public MinimumRiskMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of MinimumRiskMovement
    }
}