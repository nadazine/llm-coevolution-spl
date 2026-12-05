package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;

public class CircularRammingMovement extends Movement {
    public CircularRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
        robot.turnRight(10);
    }
}