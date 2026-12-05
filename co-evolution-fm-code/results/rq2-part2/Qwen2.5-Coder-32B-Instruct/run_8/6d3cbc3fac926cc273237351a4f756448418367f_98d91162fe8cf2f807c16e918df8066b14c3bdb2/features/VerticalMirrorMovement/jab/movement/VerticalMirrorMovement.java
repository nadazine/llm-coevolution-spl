package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class VerticalMirrorMovement extends Movement {

    public VerticalMirrorMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement vertical mirror movement logic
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