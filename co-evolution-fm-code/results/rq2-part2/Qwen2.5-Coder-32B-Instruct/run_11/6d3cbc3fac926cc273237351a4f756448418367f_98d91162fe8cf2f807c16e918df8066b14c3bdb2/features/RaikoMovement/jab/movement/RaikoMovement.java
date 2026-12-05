package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class RaikoMovement extends Movement {

    public RaikoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement Raiko movement logic here
        robot.setAhead(100);
        robot.turnRight(45);
    }
}