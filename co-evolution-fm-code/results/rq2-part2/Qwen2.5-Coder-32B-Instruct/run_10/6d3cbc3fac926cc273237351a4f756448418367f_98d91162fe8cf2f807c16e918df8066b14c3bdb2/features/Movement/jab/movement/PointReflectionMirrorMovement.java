package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class PointReflectionMirrorMovement extends Movement {

    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement point reflection mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(180);
    }

}