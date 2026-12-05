package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class MinimumRiskMovement implements Movement {

    private Module bot;

    public MinimumRiskMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Minimum risk movement logic here
    }
}