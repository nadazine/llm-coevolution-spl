package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;

public class HorizontalMirrorMovement implements Movement {
    private BotInfo botInfo;

    public HorizontalMirrorMovement(BotInfo botInfo) {
        this.botInfo = botInfo;
    }

    @Override
    public void move() {
        //Implementation of HorizontalMirrorMovement
    }
}