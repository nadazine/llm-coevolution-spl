package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class WallsMovementWithWallSmoothing extends Movement {

    public WallsMovementWithWallSmoothing(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement walls movement with wall smoothing logic
        bot.setAhead(100);
    }

}