package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class CornerMovement extends Movement {

    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement corner movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
    }

}