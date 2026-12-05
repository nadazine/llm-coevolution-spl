package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class MinimumRiskMovement extends Movement {

    public MinimumRiskMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement minimum risk movement logic here
        bot.turnRight(10);
        bot.ahead(100);
    }

}