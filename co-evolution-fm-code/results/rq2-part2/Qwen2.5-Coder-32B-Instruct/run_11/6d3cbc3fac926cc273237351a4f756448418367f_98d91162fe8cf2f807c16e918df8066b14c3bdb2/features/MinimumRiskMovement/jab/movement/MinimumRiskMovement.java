package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class MinimumRiskMovement extends Movement {

    public MinimumRiskMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement minimum risk movement logic here
        robot.setAhead(100);
        robot.turnRight(30);
    }
}