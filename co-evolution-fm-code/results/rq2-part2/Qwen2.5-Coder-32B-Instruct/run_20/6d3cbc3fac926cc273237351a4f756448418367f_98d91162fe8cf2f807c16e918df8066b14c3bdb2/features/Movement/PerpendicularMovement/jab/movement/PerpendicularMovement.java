package jab.movement;

import robocode.AdvancedRobot;

public class PerpendicularMovement extends Movement {

    public PerpendicularMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular movement logic
        bot.setAhead(100);
        bot.setTurnRight(-90);
        bot.execute();
    }
}