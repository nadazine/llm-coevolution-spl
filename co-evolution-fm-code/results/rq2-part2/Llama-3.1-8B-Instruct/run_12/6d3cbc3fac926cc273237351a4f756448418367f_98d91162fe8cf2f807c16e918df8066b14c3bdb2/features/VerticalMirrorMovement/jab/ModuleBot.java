package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new VerticalMirrorMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class VerticalMirrorMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot in a vertical mirror pattern
    }
}