package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class RaikoMovement implements Movement {

    private Module bot;

    public RaikoMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Raiko movement logic here
    }
}