package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HorizontalMirrorMovement extends Movement {
    public HorizontalMirrorMovement(Module bot) {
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
        robot.turnRight(-e.getBearing() + 90);
    }
}