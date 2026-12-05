package jab.movement;

import robocode.AdvancedRobot;

public class PointReflectionMirrorMovement extends Movement {

    public PointReflectionMirrorMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement point reflection mirror movement logic
        bot.setAhead(-100);
        bot.setTurnRight(180);
        bot.execute();
    }
}