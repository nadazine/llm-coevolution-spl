package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class PerpendicularMirrorMovement extends Movement {

    public PerpendicularMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
    }

}