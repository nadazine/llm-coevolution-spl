package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class DistancingMovement extends Movement {

    public DistancingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement distancing movement logic
        bot.setAhead(-100);
    }

}