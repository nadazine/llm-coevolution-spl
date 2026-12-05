package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class BasicWallsMovement implements Movement {

    private Module bot;

    public BasicWallsMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic wall adherence movement logic here
    }
}