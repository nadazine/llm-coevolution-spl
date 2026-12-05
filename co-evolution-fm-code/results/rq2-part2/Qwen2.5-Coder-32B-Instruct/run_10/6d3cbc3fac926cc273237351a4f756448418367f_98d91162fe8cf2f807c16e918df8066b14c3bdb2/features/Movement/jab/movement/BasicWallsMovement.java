package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class BasicWallsMovement extends Movement {

    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic walls movement logic
        bot.setAhead(100);
    }

}