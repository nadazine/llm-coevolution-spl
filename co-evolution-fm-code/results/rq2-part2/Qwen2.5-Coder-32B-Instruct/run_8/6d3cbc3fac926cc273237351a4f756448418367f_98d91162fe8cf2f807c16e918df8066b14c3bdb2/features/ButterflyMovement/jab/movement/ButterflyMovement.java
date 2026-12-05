package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class ButterflyMovement extends Movement {

    private double distance = 100;
    private int direction = 1;

    public ButterflyMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement butterfly movement logic
        bot.setAhead(distance * direction);
        bot.setTurnRight(30);
        bot.execute();
        direction *= -1;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}