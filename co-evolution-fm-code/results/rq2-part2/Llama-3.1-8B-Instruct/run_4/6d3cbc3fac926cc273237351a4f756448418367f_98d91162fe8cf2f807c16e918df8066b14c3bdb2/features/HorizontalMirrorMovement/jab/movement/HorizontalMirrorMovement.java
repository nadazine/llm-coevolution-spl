package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class HorizontalMirrorMovement implements Movement {

    private Module bot;

    public HorizontalMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Horizontal mirror movement logic here
    }

}