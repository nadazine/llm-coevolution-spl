package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class ButterflyMovement extends Movement {
    public ButterflyMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement butterfly movement logic here
        getBot().turnRight(20);
        getBot().ahead(100);
        getBot().turnLeft(40);
        getBot().ahead(100);
    }
}