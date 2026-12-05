package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class CircularRammingMovement extends Movement {
    public CircularRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement circular ramming movement logic here
        getBot().turnRight(getBot().getHeading() - getBot().getRadarHeading());
        getBot().setTurnRadarRight(360);
        getBot().setTurnGunRight(getBot().getRadarHeading() - getBot().getGunHeading());
        getBot().setAhead(400);
    }
}