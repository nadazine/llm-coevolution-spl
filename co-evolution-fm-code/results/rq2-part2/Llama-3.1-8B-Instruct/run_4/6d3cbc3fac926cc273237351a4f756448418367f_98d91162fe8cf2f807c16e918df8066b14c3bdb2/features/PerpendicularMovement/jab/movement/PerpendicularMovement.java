package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class PerpendicularMovement implements Movement {

    private Module bot;

    public PerpendicularMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Perpendicular movement logic here
    }

}