package jab.movement;

import jab.module.Module;
import jab.module.BotInfo;
import jab.module.Movement;

public class WallsMovementWithWallSmoothing implements Movement {

    private Module bot;

    public WallsMovementWithWallSmoothing(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Walls movement with wall smoothing logic here
    }

}