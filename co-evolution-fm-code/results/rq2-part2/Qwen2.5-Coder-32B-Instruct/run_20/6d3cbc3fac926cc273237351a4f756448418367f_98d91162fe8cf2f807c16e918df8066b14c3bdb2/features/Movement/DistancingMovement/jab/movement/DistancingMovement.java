package jab.movement;

import robocode.AdvancedRobot;

public class DistancingMovement extends Movement {

    public DistancingMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement distancing movement logic
        bot.setAhead(100);
        bot.setTurnRight(180);
        bot.execute();
    }
}