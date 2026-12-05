package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class PointReflectionMirrorMovement extends Movement {
    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement point reflection mirror movement logic here
        getBot().turnRight(180);
        getBot().ahead(100);
    }
}