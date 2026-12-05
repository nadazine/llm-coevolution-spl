package jab.movement;

import robocode.AdvancedRobot;

public class BasicPerpendicularMovement extends Movement {

    public BasicPerpendicularMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic perpendicular movement logic
        bot.setAhead(100);
        bot.setTurnRight(-90);
        bot.execute();
    }
}