package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class LinearRammingMovement extends Movement {

    public LinearRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement linear ramming movement logic
        bot.setAhead(bot.enemy.distance);
    }

}