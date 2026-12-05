package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class BasicPerpendicularMovement extends Movement {

    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic perpendicular movement logic here
        bot.turnRight(90);
        bot.ahead(100);
    }

}}