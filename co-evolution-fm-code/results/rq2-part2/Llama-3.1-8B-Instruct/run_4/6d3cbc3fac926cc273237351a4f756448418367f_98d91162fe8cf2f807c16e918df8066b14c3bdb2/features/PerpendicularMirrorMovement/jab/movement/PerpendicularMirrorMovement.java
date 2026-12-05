package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class PerpendicularMirrorMovement implements Movement {

    private Module bot;

    public PerpendicularMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Perpendicular mirror movement logic here
    }

}