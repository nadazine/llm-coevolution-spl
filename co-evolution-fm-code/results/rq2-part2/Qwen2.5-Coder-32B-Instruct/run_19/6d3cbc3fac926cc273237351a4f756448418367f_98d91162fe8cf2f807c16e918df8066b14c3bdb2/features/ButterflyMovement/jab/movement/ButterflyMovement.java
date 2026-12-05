package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class ButterflyMovement extends Movement {
    private int direction = 1;

    public ButterflyMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
        robot.setTurnRight(direction * 90);
        direction *= -1;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(e.getDistance() + 140);
        robot.setTurnRight(e.getBearing() + 90);
    }
}