package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HorizontalMirrorMovement extends Movement {

    public HorizontalMirrorMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement horizontal mirror movement logic
        bot.setAhead(100);
        bot.setTurnRight(180);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading() + 180);
        bot.setAhead(100);
        bot.execute();
    }
}