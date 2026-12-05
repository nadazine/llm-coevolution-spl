package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;

public class CornerMovement extends Movement {

    private int corner = 0;

    public CornerMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement corner movement logic
        double width = bot.getBattleFieldWidth();
        double height = bot.getBattleFieldHeight();
        double[][] corners = { {0, 0}, {width, 0}, {width, height}, {0, height} };

        double targetX = corners[corner][0];
        double targetY = corners[corner][1];

        double angle = Math.toDegrees(Math.atan2(targetY - bot.getY(), targetX - bot.getX()));
        angle = angle - bot.getHeading();

        bot.setTurnRight(angle);
        bot.setAhead(100);
        bot.execute();

        if (Math.abs(bot.getX() - targetX) < 10 && Math.abs(bot.getY() - targetY) < 10) {
            corner = (corner + 1) % 4;
        }
    }
}