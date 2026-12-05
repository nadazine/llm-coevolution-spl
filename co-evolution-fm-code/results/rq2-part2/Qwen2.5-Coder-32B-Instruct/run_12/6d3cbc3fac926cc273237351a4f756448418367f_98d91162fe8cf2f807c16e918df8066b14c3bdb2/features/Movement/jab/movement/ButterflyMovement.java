package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class ButterflyMovement extends BaseMovement {
    public ButterflyMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Butterfly-like movement
        AdvancedRobot robot = bot.robot;
        double phase = Math.PI / 4 * robot.getTime();
        double xComponent = 100 * Math.sin(phase);
        double yComponent = 100 * Math.cos(phase);
        robot.setAhead(xComponent);
        robot.setTurnLeft(yComponent);
    }
}