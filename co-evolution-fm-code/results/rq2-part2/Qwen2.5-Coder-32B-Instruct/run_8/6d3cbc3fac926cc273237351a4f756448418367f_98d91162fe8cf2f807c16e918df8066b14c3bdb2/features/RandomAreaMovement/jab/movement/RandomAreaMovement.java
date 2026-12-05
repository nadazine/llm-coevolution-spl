package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Random;

public class RandomAreaMovement extends Movement {

    private Random random = new Random();

    public RandomAreaMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement random area movement logic
        bot.setAhead(100 * (random.nextDouble() * 2 - 1));
        bot.setTurnRight(360 * random.nextDouble());
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}