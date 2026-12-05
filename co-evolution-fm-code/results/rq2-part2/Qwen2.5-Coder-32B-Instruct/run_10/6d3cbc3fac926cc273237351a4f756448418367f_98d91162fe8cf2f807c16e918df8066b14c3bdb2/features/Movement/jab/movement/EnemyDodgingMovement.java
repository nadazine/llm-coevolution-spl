package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class EnemyDodgingMovement extends Movement {

    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement enemy dodging movement logic
        bot.setAhead(100);
        bot.setTurnRight(bot.enemy.bearing);
    }

}