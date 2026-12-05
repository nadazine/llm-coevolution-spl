package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class VerticalMirrorMovement extends Movement {

    public VerticalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement vertical mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(180);
    }

}