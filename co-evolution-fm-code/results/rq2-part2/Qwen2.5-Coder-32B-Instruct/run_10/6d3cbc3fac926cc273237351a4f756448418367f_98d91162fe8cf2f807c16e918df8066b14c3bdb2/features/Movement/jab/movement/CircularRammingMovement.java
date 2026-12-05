package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class CircularRammingMovement extends Movement {

    public CircularRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement circular ramming movement logic
        bot.setAhead(bot.enemy.distance);
        bot.setTurnRight(90);
    }

}