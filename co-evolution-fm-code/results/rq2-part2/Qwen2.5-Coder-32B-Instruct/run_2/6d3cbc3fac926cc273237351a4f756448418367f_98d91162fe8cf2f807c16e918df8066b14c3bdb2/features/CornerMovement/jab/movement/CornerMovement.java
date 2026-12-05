package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class CornerMovement extends Movement {
    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement corner movement logic here
        getBot().turnRight(225);
        getBot().ahead(100);
    }
}