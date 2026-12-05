package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class OscillatorMovement extends BaseMovement {
    public OscillatorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Oscillating movement
        AdvancedRobot robot = bot.robot;
        double oscillationAmplitude = 50;
        double oscillationFrequency = 2;
        double oscillationPhase = robot.getTime() * oscillationFrequency;
        robot.setAhead(oscillationAmplitude * Math.sin(oscillationPhase));
        robot.setTurnRight(10);
    }
}