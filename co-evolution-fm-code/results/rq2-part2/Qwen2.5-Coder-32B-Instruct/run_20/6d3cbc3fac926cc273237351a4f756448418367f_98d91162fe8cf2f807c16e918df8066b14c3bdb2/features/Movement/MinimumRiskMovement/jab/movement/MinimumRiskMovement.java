package jab.movement;

import robocode.AdvancedRobot;

public class MinimumRiskMovement extends Movement {

    public MinimumRiskMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement minimum risk movement logic
        bot.setAhead(100);
        bot.setTurnRight(120);
        bot.execute();
    }
}