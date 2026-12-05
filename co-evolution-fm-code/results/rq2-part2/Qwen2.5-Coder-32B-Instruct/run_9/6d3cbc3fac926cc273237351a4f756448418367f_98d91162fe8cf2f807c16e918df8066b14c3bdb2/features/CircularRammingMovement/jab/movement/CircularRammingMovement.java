package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class CircularRammingMovement extends Movement {
    private final int radius = 300;
    private double angle = 0;
    
    public CircularRammingMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setTurnRight(angle);
        angle += 10;
        robot.setAhead(radius);
    }
}