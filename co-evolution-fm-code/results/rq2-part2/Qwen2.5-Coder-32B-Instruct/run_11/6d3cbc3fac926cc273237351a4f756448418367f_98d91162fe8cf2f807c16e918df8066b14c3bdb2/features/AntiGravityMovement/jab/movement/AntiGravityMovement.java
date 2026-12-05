package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class AntiGravityMovement extends Movement {

    public AntiGravityMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement anti-gravity movement logic here
        if (bot.enemy != null) {
            double bearing = robot.getBearingRadians() + bot.enemy.bearingRadians;
            robot.setAhead(100);
            robot.turnRight(bearing + Math.PI);
        }
    }
}