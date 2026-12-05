package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PerpendicularMovement extends Movement {
    public PerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular movement logic here
        getBot().turnRight(90);
        getBot().ahead(100);
    }
}