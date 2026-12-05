package jab.movement;

import robocode.AdvancedRobot;

public class VerticalMirrorMovement extends Movement {

    public VerticalMirrorMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement vertical mirror movement logic
        bot.setAhead(bot.getBattleFieldHeight() - bot.getY());
        bot.setTurnRight(180);
        bot.execute();
    }
}