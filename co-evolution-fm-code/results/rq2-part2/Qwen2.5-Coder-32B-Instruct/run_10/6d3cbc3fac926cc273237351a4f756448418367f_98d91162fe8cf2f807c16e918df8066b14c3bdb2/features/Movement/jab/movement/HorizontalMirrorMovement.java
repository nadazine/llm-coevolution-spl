package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class HorizontalMirrorMovement extends Movement {

    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement horizontal mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(180);
    }

}