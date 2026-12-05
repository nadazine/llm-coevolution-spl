package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

public class OscillatorMovement extends Movement {

    private double turnAngle = 90;

    public OscillatorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement oscillator movement logic
        bot.setAhead(100);
        bot.setTurnRight(turnAngle);
        turnAngle *= -1;
    }

}