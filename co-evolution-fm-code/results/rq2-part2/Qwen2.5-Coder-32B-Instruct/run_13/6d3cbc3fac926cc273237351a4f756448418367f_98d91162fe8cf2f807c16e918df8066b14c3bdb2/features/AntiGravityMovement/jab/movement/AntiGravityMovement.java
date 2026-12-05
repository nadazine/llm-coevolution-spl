package jab.movement;

import jab.module.Module;
import jab.module.Movement;

public class AntiGravityMovement extends Movement {

    public AntiGravityMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement anti-gravity movement logic here
        bot.turnRight(-bot.absoluteBearing);
        bot.ahead(100);
    }

}