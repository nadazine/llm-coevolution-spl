package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class StopAndGoMovement implements Movement {

    private Module bot;

    public StopAndGoMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Stop and go movement logic here
    }
}