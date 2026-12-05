package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import java.util.Random;

public class TimeBasedRandomMovement extends Movement {

    private Random random = new Random(System.currentTimeMillis());

    public TimeBasedRandomMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement time-based random movement logic
        bot.setAhead(100 * (random.nextDouble() * 2 - 1));
        bot.setTurnRight(360 * random.nextDouble());
        bot.execute();
    }
}