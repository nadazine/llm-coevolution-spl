package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class OscillatorMovement extends Movement {
    private double oscillationAngle = 20;
    private double oscillationDirection = 1;
    public OscillatorMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        robot.turnRight(oscillationAngle);
        oscillationAngle += oscillationDirection;
        if (oscillationAngle > 90 || oscillationAngle < -90) {
            oscillationDirection *= -1;
        }
        robot.ahead(100);
    }
}