package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class BasicRandomMovement implements Movement {

    private Module bot;

    public BasicRandomMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Basic random movement logic here
    }
}