package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class MinimumRiskMovement extends Movement {
    public MinimumRiskMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement minimum risk movement logic here
        getBot().turnRight(90);
        getBot().ahead(100);
    }
}