package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class BasicPerpendicularMovement extends Movement {
    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic perpendicular movement logic here
        getBot().turnRight(90);
        getBot().ahead(100);
    }
}