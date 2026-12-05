package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class LinearRammingMovement extends Movement {

    public LinearRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement linear ramming movement logic here
        if (bot.enemy != null) {
            double bearing = bot.enemy.bearingRadians;
            robot.setAhead(400 * Math.sin(bearing));
        }
    }
}