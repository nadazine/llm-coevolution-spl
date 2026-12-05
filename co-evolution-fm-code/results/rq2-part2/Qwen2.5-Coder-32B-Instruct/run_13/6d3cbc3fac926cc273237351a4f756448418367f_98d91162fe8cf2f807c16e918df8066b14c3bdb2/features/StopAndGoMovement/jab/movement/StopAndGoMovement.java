package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class StopAndGoMovement extends Movement {

    public StopAndGoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement stop and go movement logic here
        bot.setTurnRight(90);
        bot.setAhead(100);
        bot.execute();
        bot.setAhead(0);
        bot.execute();
    }

}