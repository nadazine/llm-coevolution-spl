package jab.movement;

import robocode.AdvancedRobot;
import java.util.Random;

public class RandomAreaMovement extends Movement {

    private Random random = new Random();

    public RandomAreaMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement random area movement logic
        double x = random.nextDouble() * bot.getBattleFieldWidth();
        double y = random.nextDouble() * bot.getBattleFieldHeight();
        bot.turnRight(bot.getHeading() + random.nextDouble() * 360);
        bot.setAhead(x - bot.getX());
        bot.setTurnRightRadians(Math.toRadians(y - bot.getY()));
        bot.execute();
    }
}