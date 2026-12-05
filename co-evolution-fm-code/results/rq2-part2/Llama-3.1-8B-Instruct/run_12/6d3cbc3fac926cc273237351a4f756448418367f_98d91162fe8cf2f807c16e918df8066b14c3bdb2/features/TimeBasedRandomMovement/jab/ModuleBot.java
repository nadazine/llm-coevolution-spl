package jab;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class ModuleBot extends Module {
    Movement movement = new TimeBasedRandomMovement();
}

package jab.movement;
import java.util.Random;
import jab.module.BotInfo;
import jab.module.Module;

public class TimeBasedRandomMovement implements Movement {

    @Override
    public void move(Module bot) {
        Random random = new Random();
        // move the bot randomly based on the current botInfo and time
    }
}