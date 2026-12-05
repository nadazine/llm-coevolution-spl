package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class BasicPerpendicularMovement implements Movement {

    private Module bot;

    public BasicPerpendicularMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic perpendicular movement logic here
    }

}