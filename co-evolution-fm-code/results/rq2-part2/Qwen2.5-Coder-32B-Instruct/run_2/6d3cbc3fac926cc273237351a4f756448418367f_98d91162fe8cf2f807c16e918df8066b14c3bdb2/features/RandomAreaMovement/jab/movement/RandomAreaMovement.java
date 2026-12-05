package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;
import java.util.Random;

public class RandomAreaMovement extends Movement {
    private Random random = new Random();

    public RandomAreaMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement random area movement logic here
        double x = random.nextDouble() * getBot().getBattleFieldWidth();
        double y = random.nextDouble() * getBot().getBattleFieldHeight();
        getBot().turnRadarRight(360);
        getBot().turnGunRight(getBot().bearingTo(x, y));
        getBot().ahead(getBot().distanceTo(x, y));
    }
}