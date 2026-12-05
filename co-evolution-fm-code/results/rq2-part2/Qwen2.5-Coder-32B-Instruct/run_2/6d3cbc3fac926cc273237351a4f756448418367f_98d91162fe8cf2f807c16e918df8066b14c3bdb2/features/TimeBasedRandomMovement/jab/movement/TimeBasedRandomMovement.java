package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import java.util.Random;

public class TimeBasedRandomMovement extends Movement {
    private Random random = new Random();

    public TimeBasedRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement time-based random movement logic here
        double angle = random.nextDouble() * 360;
        double distance = random.nextDouble() * 100;
        getBot().turnRight(angle);
        getBot().ahead(distance);
    }
}