package jab.movement;
import jab.module.Movement;
import robocode.AdvancedRobot;

public class NoMovement extends Movement {
    public NoMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // No movement implemented
    }
}