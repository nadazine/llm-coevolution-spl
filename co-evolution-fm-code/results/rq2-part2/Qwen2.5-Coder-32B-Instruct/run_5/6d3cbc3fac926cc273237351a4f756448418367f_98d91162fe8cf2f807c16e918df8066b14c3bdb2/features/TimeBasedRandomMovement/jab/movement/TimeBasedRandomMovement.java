package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import java.util.Random;
public class TimeBasedRandomMovement extends Movement {
    private final Random random = new Random();
    public TimeBasedRandomMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        long time = robot.getTime();
        robot.turnGunRight(random.nextInt(30) + time);
        robot.ahead(random.nextInt(300) + time);
    }
}