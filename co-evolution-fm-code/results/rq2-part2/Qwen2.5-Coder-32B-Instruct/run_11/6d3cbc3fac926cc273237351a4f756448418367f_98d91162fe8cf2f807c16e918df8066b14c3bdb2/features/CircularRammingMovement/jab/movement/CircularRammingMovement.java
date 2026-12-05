package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class CircularRammingMovement extends Movement {

    public CircularRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement circular ramming movement logic here
        if (bot.enemy != null) {
            double bearing = robot.getBearingRadians() + bot.enemy.bearingRadians;
            robot.setAhead(400 * Math.sin(bearing));
            robot.turnRight(90);
        }
    }
}