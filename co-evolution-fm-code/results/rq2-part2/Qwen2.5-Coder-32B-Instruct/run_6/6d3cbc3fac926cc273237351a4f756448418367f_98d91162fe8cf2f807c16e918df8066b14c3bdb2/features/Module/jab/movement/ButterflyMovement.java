package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class ButterflyMovement implements Movement {

    private Module bot;

    public ButterflyMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Butterfly movement logic here
    }
}