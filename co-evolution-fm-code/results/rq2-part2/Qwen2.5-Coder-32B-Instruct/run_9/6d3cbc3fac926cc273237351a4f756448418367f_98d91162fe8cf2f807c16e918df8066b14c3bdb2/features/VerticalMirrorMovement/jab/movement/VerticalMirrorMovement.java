package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class VerticalMirrorMovement extends Movement {
    public VerticalMirrorMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double bearing = bot.enemy.bearing;
        if (bearing < 90 || bearing > 180) {
            robot.setTurnRight(180);
        }
        robot.setAhead(100);
    }
}