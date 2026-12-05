package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancingMovement extends Movement {

    public DistancingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement distancing movement logic here
        if (bot.enemy != null) {
            double bearing = robot.getBearingRadians() + bot.enemy.bearingRadians;
            robot.setBack(400 * Math.sin(bearing));
        }
    }
}