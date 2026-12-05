package jab.movement;

import robocode.AdvancedRobot;

public class RelativeMirrorMovement extends Movement {

    public RelativeMirrorMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement relative mirror movement logic
        bot.setAhead(bot.getX());
        bot.setTurnRight(180);
        bot.execute();
    }
}