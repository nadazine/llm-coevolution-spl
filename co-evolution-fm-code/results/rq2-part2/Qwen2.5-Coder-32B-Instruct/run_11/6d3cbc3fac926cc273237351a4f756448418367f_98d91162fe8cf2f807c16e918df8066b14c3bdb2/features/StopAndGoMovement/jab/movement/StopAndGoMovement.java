package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class StopAndGoMovement extends Movement {

    public StopAndGoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement stop-and-go movement logic here
        robot.setAhead(100);
        robot.setAhead(-100);
    }
}