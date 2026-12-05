package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class RaikoMovement extends Movement {

    public RaikoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement Raiko movement logic
        bot.setAhead(100);
    }

}