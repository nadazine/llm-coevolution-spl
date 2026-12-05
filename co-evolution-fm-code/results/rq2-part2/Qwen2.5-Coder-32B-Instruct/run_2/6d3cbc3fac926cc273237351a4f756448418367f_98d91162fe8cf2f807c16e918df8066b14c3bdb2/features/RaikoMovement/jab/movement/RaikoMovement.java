package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class RaikoMovement extends Movement {
    public RaikoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement Raiko movement logic here
        getBot().turnRight(45);
        getBot().ahead(100);
    }
}