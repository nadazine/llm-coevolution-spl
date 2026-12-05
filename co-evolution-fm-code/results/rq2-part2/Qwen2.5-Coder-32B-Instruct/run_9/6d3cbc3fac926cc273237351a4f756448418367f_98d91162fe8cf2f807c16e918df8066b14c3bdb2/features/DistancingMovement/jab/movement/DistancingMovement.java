package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancingMovement extends Movement {
    private int distanceThreshold = 200;
    
    public DistancingMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null && bot.enemy.distance < distanceThreshold) {
            robot.setTurnRight((bot.enemy.bearing + 180) % 360);
            distanceThreshold = 300;
        }
        robot.setAhead(100);
    }
}