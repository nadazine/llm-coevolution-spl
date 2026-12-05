package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class BasicRandomMovement extends Movement {
    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic random movement logic here
        getBot().turnRadarRight(360);
        getBot().ahead(100 * Math.random());
        getBot().turnRight(90 * Math.random());
    }
}