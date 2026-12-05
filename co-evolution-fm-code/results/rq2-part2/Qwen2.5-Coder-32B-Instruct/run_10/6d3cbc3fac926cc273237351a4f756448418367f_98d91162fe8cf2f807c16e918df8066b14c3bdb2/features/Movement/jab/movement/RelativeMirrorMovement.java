package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class RelativeMirrorMovement extends Movement {

    public RelativeMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement relative mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
    }

}