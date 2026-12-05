package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class DistancingMovement extends Movement {
    public DistancingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement distancing movement logic here
        getBot().turnRight(90);
        getBot().ahead(100);
    }
}