package jab.movement;

import robocode.AdvancedRobot;

public class PerpendicularMirrorMovement extends Movement {

    public PerpendicularMirrorMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(-90);
        bot.execute();
    }
}