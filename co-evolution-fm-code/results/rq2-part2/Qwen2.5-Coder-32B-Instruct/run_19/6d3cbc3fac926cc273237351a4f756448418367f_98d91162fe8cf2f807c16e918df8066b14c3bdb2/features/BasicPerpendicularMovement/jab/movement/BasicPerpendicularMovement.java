package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class BasicPerpendicularMovement extends Movement {
    private int direction = 1;

    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
        robot.setTurnRight(direction * 90);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        direction *= -1;
    }
}