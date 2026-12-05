package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class BasicWallsMovement extends Movement {

    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic walls movement logic here
        bot.ahead(100);
    }

}