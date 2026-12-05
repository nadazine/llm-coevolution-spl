package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HorizontalMirrorMovement extends Movement {

    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        AdvancedRobot robot = bot.robot;
        double robotX = robot.getX();
        double robotY = robot.getY();
        double enemyX = event.getX();
        double enemyY = event.getY();
        double mirrorX = robotX + 2 * (robotX - enemyX);
        double mirrorY = robotY;

        double turnAngle = Math.toDegrees(Math.atan2(mirrorY - robotY, mirrorX - robotX)) - robot.getHeading();
        robot.setTurnRight(turnAngle);
        robot.setAhead(100);
    }
}