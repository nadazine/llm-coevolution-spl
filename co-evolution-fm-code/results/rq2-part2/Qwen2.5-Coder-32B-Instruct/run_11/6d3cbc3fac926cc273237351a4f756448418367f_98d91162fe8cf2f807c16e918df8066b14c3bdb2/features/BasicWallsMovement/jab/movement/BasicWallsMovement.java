package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicWallsMovement extends Movement {

    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement basic walls movement logic here
        robot.ahead(100);
    }
}