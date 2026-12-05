package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class RelativeMirrorMovement implements Movement {

    private Module bot;

    public RelativeMirrorMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Relative mirror movement logic here
    }
}