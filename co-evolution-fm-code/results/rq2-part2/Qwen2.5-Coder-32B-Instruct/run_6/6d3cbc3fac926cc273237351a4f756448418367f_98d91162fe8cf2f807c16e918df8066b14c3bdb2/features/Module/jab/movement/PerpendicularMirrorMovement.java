package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PerpendicularMirrorMovement implements Movement {

    private Module bot;

    public PerpendicularMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Perpendicular mirror movement logic here
    }
}