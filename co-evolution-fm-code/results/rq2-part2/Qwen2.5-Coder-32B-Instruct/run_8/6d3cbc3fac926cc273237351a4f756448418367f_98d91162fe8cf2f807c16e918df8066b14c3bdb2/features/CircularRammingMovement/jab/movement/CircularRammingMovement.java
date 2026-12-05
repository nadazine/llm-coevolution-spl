package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class CircularRammingMovement extends Movement {

    private double angle = 0;

    public CircularRammingMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement circular ramming movement logic
        bot.setTurnRight(angle);
        bot.setAhead(100);
        bot.execute();
        angle += 90;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.setAhead(150);
        bot.execute();
    }
}