package jab.movement;

import robocode.AdvancedRobot;
import java.util.Random;

public class TimeBasedRandomMovement extends Movement {

    private Random random = new Random();

    public TimeBasedRandomMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement time-based random movement logic
        bot.turnRight(random.nextInt((int) (bot.getTime() % 360)));
        bot.ahead(random.nextInt(200));
    }
}