package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PointReflectionMirrorMovement extends Movement {

    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        AdvancedRobot robot = bot.robot;
        double centerX = 500;
        double centerY = 500;
        double rr = 1000;
        double direction = 1.0;
        double theta = event.getBearingRadians() + Math.PI/2;
        double.dx = Math.sin(theta);
        double dy = Math.cos(theta);

        double x = 2 * centerX - event.getX();
        double y = 2 * centerY - event.getY();

        robot.setTurnRightRadians(Math.atan2(y - robot.getY(), x - robot.getX()));
        robot.setAhead(rr * direction);
    }

}