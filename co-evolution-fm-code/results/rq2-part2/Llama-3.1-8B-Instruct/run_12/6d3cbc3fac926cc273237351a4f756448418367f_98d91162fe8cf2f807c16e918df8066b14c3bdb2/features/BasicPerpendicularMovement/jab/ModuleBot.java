package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new BasicPerpendicularMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class BasicPerpendicularMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot in a perpendicular pattern
    }
}