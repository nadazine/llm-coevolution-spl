package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new HeadOnRammingMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class HeadOnRammingMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot head-on towards the enemy
    }
}