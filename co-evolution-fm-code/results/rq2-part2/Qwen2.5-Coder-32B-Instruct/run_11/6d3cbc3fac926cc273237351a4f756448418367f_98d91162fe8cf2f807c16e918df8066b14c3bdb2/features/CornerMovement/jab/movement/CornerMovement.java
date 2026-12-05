package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class CornerMovement extends Movement {

    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement corner movement logic here
        robot.setAhead(100);
        robot.turnRight(45);
    }
}