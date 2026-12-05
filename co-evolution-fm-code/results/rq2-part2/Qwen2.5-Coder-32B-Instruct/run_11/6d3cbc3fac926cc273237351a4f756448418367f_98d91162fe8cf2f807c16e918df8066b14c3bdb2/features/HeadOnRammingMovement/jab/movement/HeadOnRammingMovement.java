package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HeadOnRammingMovement extends Movement {

    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement head-on ramming movement logic here
        if (bot.enemy != null) {
            double bearing = robot.getBearingRadians() + bot.enemy.bearingRadians;
            robot.setAhead(400 * Math.sin(bearing));
        }
    }
}