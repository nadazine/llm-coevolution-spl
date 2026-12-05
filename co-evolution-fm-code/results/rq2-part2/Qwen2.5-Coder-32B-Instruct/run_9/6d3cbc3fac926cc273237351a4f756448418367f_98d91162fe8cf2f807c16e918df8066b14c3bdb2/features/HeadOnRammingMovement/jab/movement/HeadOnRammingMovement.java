package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class HeadOnRammingMovement extends Movement {
    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double bearing = bot.enemy.bearing;
        robot.setTurnRight((bot.enemy.bearing + 90) % 360);
        robot.setAhead(100);
    }
}