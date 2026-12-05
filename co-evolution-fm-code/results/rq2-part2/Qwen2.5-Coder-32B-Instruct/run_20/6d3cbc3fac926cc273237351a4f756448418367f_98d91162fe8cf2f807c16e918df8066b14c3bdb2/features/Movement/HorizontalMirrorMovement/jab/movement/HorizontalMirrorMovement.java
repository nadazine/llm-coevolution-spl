package jab.movement;

import robocode.AdvancedRobot;

public class HorizontalMirrorMovement extends Movement {

    public HorizontalMirrorMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement horizontal mirror movement logic
        bot.setAhead(bot.getBattleFieldWidth() - bot.getX());
        bot.setTurnRight(180);
        bot.execute();
    }
}