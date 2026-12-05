package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class LinearRammingMovement extends Movement {

    public LinearRammingMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement linear ramming movement logic
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.setAhead(100);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.setAhead(150);
        bot.execute();
    }
}