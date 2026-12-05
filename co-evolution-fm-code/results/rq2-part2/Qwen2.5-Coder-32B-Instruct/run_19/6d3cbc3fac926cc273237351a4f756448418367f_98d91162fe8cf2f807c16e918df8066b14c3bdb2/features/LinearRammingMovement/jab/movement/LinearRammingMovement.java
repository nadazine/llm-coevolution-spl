package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class LinearRammingMovement extends Movement {
    public LinearRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(1000);
        robot.setTurnRight(10);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(e.getDistance() + 140);
        robot.setTurnRight(e.getBearing() + 90);
    }
}