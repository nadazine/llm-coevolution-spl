package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new StopAndGoMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class StopAndGoMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot in a stop-and-go pattern
    }
}