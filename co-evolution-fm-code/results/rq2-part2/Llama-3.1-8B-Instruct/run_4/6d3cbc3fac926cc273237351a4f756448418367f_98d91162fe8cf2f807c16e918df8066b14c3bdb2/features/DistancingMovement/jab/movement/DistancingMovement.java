package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class DistancingMovement implements Movement {

    private Module bot;

    public DistancingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Distancing movement logic here
    }

}