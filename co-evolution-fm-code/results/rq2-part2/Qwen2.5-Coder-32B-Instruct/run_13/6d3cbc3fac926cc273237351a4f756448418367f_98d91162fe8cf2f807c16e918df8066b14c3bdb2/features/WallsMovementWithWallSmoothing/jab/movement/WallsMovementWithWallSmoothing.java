package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class WallsMovementWithWallSmoothing extends Movement {

    public WallsMovementWithWallSmoothing(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement walls movement with wall smoothing logic here
        bot.ahead(100);
        bot.turnRight(10);
    }

}