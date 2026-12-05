package jab.movement;

import robocode.AdvancedRobot;

public class OscillatorMovement extends Movement {

    public OscillatorMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement oscillator movement logic
        bot.setAhead(100);
        bot.setTurnRight(45);
        bot.execute();
    }
}