package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class CircularRammingMovement extends Movement {

    private double theta = 0;

    public CircularRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        theta += 0.05;
        AdvancedRobot robot = bot.robot;
        double distance = e.getDistance();
        double angle = 360 * theta;
        double radians = Math.toRadians(angle);
        double x = e.getX() + distance * Math.cos(radians);
        double y = e.getY() + distance * Math.sin(radians);
        robot.setTurnRightRadians(Math.toRadians(robot.getHeading()-Math.toDegrees(Math.atan2(robot.getY()-y, robot.getX()-x))));
        robot.setAhead(distance);
    }
}