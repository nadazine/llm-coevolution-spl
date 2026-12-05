package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HorizontalMirrorMovement extends Movement {
    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double bearing = bot.enemy.bearing;
        if (bearing > 0) {
            robot.setTurnRight(90);
        } else {
            robot.setTurnLeft(90);
        }
        robot.setAhead(100);
    }
}