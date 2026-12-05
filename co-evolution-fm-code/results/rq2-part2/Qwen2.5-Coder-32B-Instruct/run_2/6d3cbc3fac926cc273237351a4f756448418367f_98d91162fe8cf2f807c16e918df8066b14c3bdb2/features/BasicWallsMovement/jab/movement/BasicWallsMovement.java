package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class BasicWallsMovement extends Movement {
    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic wall avoidance logic here
        getBot().ahead(100);
        getBot().turnRight(10);
    }
}