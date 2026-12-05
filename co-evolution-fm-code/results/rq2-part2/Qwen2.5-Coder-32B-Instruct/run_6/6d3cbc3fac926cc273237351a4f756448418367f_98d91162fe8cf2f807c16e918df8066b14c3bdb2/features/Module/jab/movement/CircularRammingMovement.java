package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class CircularRammingMovement implements Movement {

    private Module bot;

    public CircularRammingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Circular ramming movement logic here
    }
}