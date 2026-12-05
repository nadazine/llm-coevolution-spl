package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class RelativeMirrorMovement extends Movement {
    public RelativeMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement relative mirror movement logic here
        getBot().turnRight(180);
        getBot().ahead(100);
    }
}