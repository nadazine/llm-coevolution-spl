package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class EnemyDodgingMovement extends Movement {
    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double bearing = bot.enemy.bearing;
            if (bearing < 90 || bearing > 270) {
                robot.setTurnRight(180);
            }
        }
        robot.setAhead(100);
    }
}