package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class HeadOnRammingMovement extends Movement {

    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement head-on ramming movement logic
        bot.setAhead(bot.enemy.distance);
    }

}