package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Random;

public class StopAndGoMovement extends Movement {

    private Random random = new Random();

    public StopAndGoMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement stop-and-go movement logic
        if (random.nextDouble() > 0.8) {
            bot.setAhead(100);
        } else {
            bot.setBack(100);
        }
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}