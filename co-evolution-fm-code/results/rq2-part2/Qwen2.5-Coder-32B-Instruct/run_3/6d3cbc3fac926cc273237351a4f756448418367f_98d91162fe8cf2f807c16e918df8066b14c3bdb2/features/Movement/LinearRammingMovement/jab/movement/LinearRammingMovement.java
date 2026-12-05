package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class LinearRammingMovement extends Movement {

    public LinearRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        double distance = e.getDistance();
        double bearing = e.getBearingRadians();
        double heading = e.getHeadingRadians();
        double predictX = robot.getX() + Math.cos(heading) * distance;
        double predictY = robot.getY() + Math.sin(heading) * distance;
        robot.setTurnRightRadians(Math.atan2(predictY - robot.getY(), predictX - robot.getX()));
        robot.setAhead(distance * 1.2);
    }
}