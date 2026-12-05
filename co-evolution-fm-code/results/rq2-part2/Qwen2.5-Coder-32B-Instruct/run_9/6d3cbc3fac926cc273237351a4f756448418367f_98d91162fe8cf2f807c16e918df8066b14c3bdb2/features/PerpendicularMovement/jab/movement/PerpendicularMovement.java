package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PerpendicularMovement extends Movement {
    public PerpendicularMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double bearing = bot.enemy.bearing;
        robot.setTurnRight((bearing + 90 - Math.atan2(robot.getVelocity(), robot.getDistanceRate())) % 360);
        robot.setAhead(100);
    }
}