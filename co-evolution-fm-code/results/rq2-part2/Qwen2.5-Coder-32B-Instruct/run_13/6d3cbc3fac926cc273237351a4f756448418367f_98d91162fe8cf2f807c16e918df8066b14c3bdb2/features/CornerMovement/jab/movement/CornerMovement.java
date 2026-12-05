package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class CornerMovement extends Movement {

    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement corner movement logic here
        bot.turnRight(90);
        bot.ahead(bot.battleFieldWidth);
        bot.turnRight(90);
        bot.ahead(bot.battleFieldHeight);
    }

}