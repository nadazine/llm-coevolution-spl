package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PerpendicularMovement implements Movement {

    private Module bot;

    public PerpendicularMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Perpendicular movement logic here
    }
}