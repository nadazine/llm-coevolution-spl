package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new AntiGravityMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class AntiGravityMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot as if it's in anti-gravity
    }
}