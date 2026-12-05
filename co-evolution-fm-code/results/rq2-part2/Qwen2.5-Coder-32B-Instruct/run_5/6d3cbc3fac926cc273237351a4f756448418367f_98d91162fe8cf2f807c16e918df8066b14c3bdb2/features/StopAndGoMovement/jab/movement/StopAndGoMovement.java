package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
imports java.util.Random;
public class StopAndGoMovement extends Movement {
    private boolean moving = true;
    private final Random random = new Random();
    public StopAndGoMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        if (random.nextDouble() < 0.1) {
            moving = !moving;
        }
        if (moving) {
            robot.ahead(100);
        } else {
            robot.stop();
        }
    }
}