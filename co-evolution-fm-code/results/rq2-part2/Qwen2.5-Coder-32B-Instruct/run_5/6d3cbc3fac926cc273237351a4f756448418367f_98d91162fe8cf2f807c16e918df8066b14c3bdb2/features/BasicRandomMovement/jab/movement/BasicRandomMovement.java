package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import java.util.Random;
public class BasicRandomMovement extends Movement {
    private final Random random = new Random();
    public BasicRandomMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        if (random.nextInt(2) == 0) {
            robot.turnGunRight(90);
        } else {
            robot.turnGunLeft(90);
        }
        robot.ahead(random.nextInt(300));
    }
}