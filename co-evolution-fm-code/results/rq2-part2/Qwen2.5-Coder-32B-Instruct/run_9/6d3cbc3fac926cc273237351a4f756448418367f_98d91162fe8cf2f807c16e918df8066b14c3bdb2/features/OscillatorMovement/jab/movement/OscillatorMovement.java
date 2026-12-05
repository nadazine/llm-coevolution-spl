package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class OscillatorMovement extends Movement {
    private final double oscillationAmplitude = 100;
    private final double oscillationFrequency = 5;
    private double oscillationPhase = 0;
    
    public OscillatorMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double x = oscillationAmplitude * Math.sin(oscillationPhase);
        robot.setTurnRight(x);
        oscillationPhase += oscillationFrequency;
        robot.setAhead(100);
    }
}