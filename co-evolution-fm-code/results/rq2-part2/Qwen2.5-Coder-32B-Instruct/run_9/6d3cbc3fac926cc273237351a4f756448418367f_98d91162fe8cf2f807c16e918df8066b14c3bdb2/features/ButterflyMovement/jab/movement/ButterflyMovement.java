package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class ButterflyMovement extends Movement {
    private double angle = 0;
    
    public ButterflyMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setTurnRight(angle);
        angle += 10;
        double distance = 300 + 100 * Math.sin(angle / 50);
        robot.setAhead(distance);
    }
}