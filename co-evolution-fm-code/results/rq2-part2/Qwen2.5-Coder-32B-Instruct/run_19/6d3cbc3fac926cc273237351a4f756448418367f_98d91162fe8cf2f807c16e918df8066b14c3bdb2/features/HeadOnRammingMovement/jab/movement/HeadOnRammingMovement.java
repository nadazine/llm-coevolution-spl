package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;

public class HeadOnRammingMovement extends Movement {
    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Always go forward towards the wall or last scanned enemy
        robot.ahead(100);
    }
}