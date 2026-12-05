package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
public class ButterflyMovement extends Movement {
    private double butterflyAngle = 0;
    private double butterflyStep = 15;
    public ButterflyMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        butterflyAngle += butterflyStep;
        robot.turnRight(Math.sin(Math.toRadians(butterflyAngle)) * 100);
        robot.ahead(100);
    }
}