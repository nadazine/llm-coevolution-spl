package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class AntiGravityMovement extends Movement {
    private double xAccel, yAccel;

    public AntiGravityMovement(Module bot) {
        super(bot);
        xAccel = 0;
        yAccel = 0;
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double turnRight = robot.getHeading() - 90 - Math.toDegrees(Math.atan2(yAccel, xAccel));
        robot.turnRight(turnRight);
        robot.ahead(100);
        xAccel = yAccel = 0;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double angleToEnemy = e.getBearingRadians();
        double distance = e.getDistance();
        xAccel += Math.sin(angleToEnemy) / (distance * distance);
        yAccel += Math.cos(angleToEnemy) / (distance * distance);
    }
}