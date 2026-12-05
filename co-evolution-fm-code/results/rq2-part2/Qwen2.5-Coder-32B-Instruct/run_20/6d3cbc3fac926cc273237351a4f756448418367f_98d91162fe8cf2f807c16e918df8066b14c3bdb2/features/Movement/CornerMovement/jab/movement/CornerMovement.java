package jab.movement;

import robocode.AdvancedRobot;

public class CornerMovement extends Movement {

    public CornerMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement corner movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
        bot.execute();
    }
}