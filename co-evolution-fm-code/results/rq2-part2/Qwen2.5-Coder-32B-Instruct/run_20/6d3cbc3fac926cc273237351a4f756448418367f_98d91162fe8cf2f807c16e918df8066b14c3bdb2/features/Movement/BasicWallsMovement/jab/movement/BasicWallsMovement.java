package jab.movement;

import robocode.AdvancedRobot;

public class BasicWallsMovement extends Movement {

    public BasicWallsMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic walls movement logic
        if (bot.getX() < 50 || bot.getX() > bot.getBattleFieldWidth() - 50) {
            bot.turnRight(180);
        }
        if (bot.getY() < 50 || bot.getY() > bot.getBattleFieldHeight() - 50) {
            bot.turnRight(180);
        }
        bot.ahead(100);
    }
}