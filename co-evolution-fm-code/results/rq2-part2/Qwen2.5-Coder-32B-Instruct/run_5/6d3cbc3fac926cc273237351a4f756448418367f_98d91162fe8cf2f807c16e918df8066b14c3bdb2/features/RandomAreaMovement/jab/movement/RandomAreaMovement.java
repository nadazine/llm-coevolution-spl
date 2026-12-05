package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import java.util.Random;
public class RandomAreaMovement extends Movement {
    private final Random random = new Random();
    private double nextTurnAngle = 0;
    public RandomAreaMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        if (random.nextDouble() < 0.5) {
            nextTurnAngle += random.nextDouble() * 360;
        }
        robot.turnRight(nextTurnAngle);
        robot.ahead(random.nextDouble() * 300);
    }
}