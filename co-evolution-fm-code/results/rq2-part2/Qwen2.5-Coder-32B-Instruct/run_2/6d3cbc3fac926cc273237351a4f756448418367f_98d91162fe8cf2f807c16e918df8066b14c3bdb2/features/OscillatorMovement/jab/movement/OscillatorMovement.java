package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class OscillatorMovement extends Movement {
    public OscillatorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement oscillator movement logic here
        getBot().setTurnLeft(10);
        getBot().setAhead(200);
        getBot().execute();
    }
}