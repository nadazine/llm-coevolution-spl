package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class BasicPerpendicularMovement implements Movement {

    private Module bot;

    public BasicPerpendicularMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic perpendicular movement logic here
    }
}