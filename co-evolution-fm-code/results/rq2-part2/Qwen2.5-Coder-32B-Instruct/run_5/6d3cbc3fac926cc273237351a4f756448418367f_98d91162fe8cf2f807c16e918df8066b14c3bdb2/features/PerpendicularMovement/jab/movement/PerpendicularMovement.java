package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class PerpendicularMovement extends Movement {
    private double perpendicularAngle = 0;
    public PerpendicularMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        perpendicularAngle = bot.enemy.bearing + 90;
        robot.turnRight(perpendicularAngle);
        robot.ahead(100);
    }
}