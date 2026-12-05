package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new KeyboardMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class KeyboardMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot based on user input via keyboard
    }
}