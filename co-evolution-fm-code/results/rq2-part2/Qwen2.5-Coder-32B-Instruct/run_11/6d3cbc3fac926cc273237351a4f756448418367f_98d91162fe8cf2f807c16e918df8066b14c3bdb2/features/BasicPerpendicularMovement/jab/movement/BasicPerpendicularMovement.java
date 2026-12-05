package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicPerpendicularMovement extends Movement {

    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement basic perpendicular movement logic here
        robot.setAhead(100);
        robot.turnRight(90);
    }
}