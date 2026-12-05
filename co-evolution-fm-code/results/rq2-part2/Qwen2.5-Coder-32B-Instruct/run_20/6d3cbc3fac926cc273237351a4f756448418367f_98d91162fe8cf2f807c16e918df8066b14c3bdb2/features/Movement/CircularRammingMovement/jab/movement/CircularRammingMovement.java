package jab.movement;

import robocode.AdvancedRobot;

public class CircularRammingMovement extends Movement {

    public CircularRammingMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement circular ramming movement logic
        bot.setTurnRight(10);
        bot.setAhead(100);
        bot.execute();
    }
}