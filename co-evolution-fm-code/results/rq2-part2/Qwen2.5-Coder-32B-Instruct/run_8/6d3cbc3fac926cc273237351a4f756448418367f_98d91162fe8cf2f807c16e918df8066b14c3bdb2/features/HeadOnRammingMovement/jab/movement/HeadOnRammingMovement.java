package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HeadOnRammingMovement extends Movement {

    public HeadOnRammingMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement head-on ramming movement logic
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.setAhead(100);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}