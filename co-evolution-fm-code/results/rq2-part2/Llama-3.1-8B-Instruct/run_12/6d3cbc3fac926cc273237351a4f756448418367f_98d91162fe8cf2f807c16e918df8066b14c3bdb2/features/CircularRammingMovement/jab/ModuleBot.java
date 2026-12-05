package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new CircularRammingMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class CircularRammingMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot in a circular motion towards the enemy
    }
}