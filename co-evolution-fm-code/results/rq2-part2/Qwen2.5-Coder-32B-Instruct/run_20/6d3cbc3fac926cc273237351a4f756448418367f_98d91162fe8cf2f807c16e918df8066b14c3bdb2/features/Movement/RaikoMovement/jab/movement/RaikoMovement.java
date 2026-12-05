package jab.movement;

import robocode.AdvancedRobot;

public class RaikoMovement extends Movement {

    public RaikoMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement Raiko movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
        bot.execute();
    }
}