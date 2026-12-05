package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class LinearRammingMovement extends Movement {
    public LinearRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement linear ramming movement logic here
        getBot().turnRadarRight(360);
        getBot().turnRight(getBot().getHeading() - getBot().getRadarHeading());
        getBot().setTurnRadarRight(360);
        getBot().ahead(100);
    }
}