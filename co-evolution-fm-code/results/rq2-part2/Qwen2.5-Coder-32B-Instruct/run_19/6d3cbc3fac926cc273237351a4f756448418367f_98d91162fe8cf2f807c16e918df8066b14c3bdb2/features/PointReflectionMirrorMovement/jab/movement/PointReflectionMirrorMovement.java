package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PointReflectionMirrorMovement extends Movement {
    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.turnRight(-e.getBearing() * 2);
    }
}