package jab.movement;

import robocode.AdvancedRobot;

public class ButterflyMovement extends Movement {

    public ButterflyMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement butterfly movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
        bot.execute();
    }
}