package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class EnemyDodgingMovement extends Movement {

    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement enemy dodging movement logic here
        if (bot.scannedRobot) {
            bot.turnRight(bot.absoluteBearing + 90);
            bot.ahead(100);
        }
    }

}