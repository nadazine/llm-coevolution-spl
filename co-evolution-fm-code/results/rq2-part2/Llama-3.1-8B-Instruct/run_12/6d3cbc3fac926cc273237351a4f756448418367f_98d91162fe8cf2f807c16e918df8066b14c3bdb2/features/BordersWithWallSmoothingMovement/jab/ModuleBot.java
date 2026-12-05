package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new WallsMovementWithWallSmoothing();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class WallsMovementWithWallSmoothing implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot using a wall following algorithm with smoothing
    }
}