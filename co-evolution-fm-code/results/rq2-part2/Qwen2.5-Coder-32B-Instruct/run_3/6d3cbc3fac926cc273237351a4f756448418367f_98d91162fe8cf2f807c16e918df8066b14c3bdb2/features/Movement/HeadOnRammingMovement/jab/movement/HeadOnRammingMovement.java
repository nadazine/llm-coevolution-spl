package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HeadOnRammingMovement extends Movement {

    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        double bearing = e.getBearingRadians();
        robot.setTurnRightRadians(bearing);
        robot.setAhead(e.getDistance() + 50);
    }
}