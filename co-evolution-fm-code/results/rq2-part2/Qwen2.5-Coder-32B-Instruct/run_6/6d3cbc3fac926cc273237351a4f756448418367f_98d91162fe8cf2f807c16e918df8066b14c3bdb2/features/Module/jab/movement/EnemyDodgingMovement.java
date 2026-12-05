package jab.movement;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class EnemyDodgingMovement implements Movement {

    private Module bot;

    public EnemyDodgingMovement(Module bot) {
        this.bot = bot;
    }

    @Override
    public void move() {
        // Enemy dodging movement logic here
    }
}