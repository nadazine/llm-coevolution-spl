package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class StopAndGoMovement extends Movement {
    public StopAndGoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement stop and go movement logic here
        getBot().turnLeft(Math.random() * 360);
        getBot().ahead(100);
        getBot().turnLeft(180);
        getBot().ahead(100);
    }
}