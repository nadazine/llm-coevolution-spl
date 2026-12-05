package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class AntiGravityMovement extends Movement {
    public AntiGravityMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement anti-gravity movement logic here
        getBot().turnRight(10);
        getBot().ahead(100);
    }
}