package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PerpendicularMovement extends Movement {

    public PerpendicularMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
        bot.setAhead(100);
        bot.setTurnRight(90);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading() + 90);
        bot.setAhead(100);
        bot.execute();
    }
}