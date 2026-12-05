package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class RelativeMirrorMovement extends Movement {
    public RelativeMirrorMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double bearing = bot.enemy.bearing;
        robot.setTurnRight(bearing);
        robot.setAhead(100);
        robot.setTurnRight(bearing);
        robot.setAhead(100);
    }
}