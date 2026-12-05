package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class PointReflectionMirrorMovement extends Movement {
    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double bearing = bot.enemy.bearing;
        robot.setTurnRight((bearing + 180) % 360);
        robot.setAhead(100);
    }
}