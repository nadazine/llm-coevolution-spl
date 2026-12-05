package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class LinearRammingMovement implements Movement {

    private Module bot;

    public LinearRammingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Linear ramming movement logic here
    }
}