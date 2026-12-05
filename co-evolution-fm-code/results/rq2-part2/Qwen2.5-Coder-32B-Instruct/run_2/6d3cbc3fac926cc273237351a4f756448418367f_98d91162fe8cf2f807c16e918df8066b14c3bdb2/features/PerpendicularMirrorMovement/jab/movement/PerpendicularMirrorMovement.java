package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PerpendicularMirrorMovement extends Movement {
    public PerpendicularMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement perpendicular mirror movement logic here
        getBot().turnRight(90);
        getBot().ahead(100);
    }
}