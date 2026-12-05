package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class AntiGravityMovement extends Movement {

    public AntiGravityMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement anti-gravity movement logic
        bot.setAhead(100);
    }

}