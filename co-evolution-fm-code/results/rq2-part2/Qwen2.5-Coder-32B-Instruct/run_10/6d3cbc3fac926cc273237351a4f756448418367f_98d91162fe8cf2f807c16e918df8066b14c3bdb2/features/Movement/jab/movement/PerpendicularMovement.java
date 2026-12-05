package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class PerpendicularMovement extends Movement {

    public PerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
    }

}