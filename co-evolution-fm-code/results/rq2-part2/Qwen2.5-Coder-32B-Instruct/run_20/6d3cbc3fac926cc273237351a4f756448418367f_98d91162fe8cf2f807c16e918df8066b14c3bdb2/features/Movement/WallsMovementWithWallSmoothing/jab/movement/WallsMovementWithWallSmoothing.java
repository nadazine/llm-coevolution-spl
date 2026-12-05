package jab.movement;

import robocode.AdvancedRobot;

public class WallsMovementWithWallSmoothing extends Movement {

    public WallsMovementWithWallSmoothing(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement walls movement with wall smoothing logic
        double x = bot.getX();
        double y = bot.getY();
        if (x < 100 || x > bot.getBattleFieldWidth() - 100) {
            bot.turnRight(180);
        }
        if (y < 100 || y > bot.getBattleFieldHeight() - 100) {
            bot.turnRight(180);
        }
        bot.ahead(100);
    }
}