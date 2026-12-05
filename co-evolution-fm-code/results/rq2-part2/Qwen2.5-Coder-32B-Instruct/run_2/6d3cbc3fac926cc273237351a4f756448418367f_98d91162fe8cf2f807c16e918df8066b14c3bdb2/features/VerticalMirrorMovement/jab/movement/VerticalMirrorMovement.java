package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class VerticalMirrorMovement extends Movement {
    public VerticalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement vertical mirror movement logic here
        getBot().turnRight(90);
        getBot().turnRight(180);
        getBot().ahead(100);
    }
}