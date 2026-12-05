package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class DistancingMovement implements Movement {

    private Module bot;

    public DistancingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Distancing movement logic here
    }
}