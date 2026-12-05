package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class VerticalMirrorMovement implements Movement {

    private Module bot;

    public VerticalMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Vertical mirror movement logic here
    }

}