package jab.movement;

import robocode.AdvancedRobot;

public class StopAndGoMovement extends Movement {

    public StopAndGoMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement stop-and-go movement logic
        bot.setAhead(100);
        bot.execute();
        bot.setAhead(-100);
        bot.execute();
    }
}