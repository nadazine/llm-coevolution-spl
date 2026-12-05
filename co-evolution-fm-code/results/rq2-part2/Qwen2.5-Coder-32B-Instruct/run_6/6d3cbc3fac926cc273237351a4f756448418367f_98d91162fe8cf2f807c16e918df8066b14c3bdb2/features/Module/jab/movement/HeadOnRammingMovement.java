package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class HeadOnRammingMovement implements Movement {

    private Module bot;

    public HeadOnRammingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Head-on ramming movement logic here
    }
}