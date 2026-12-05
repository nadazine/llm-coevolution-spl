package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new EnemyDodgingMovement();
}

package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;

public class EnemyDodgingMovement implements Movement {

    @Override
    public void move(Module bot) {
        // move the bot in an enemy-dodge pattern
    }
}