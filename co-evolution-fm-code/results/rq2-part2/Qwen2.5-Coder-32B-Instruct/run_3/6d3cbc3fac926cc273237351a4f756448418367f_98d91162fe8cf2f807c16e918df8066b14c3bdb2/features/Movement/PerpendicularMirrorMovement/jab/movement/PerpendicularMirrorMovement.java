package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PerpendicularMirrorMovement extends Movement {

    private double previous угол;

    public PerpendicularMirrorMovement(Module bot) {
        super(bot);
        previous угол = bot.robot.getHeadingRadians();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        AdvancedRobot robot = bot.robot;
        double angle = event.getBearing() + event.getHeading() - 90;
        robot.setTurnLeft(angle);
        robot.setAhead(100);
        previous угол = robot.getHeadingRadians();
    }
}