package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new PointReflectionMirrorMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class PointReflectionMirrorMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot in a point-reflection mirror pattern
    }
}