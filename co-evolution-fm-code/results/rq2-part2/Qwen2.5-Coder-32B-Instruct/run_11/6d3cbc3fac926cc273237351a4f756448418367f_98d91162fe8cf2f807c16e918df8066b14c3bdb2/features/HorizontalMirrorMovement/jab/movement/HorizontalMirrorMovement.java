package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HorizontalMirrorMovement extends Movement {

    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement horizontal mirror movement logic here
        robot.setAhead(100);
        robot.turnRight(-90);
    }
}