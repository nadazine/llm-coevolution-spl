package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class BasicPerpendicularMovement extends Movement {
    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double perpendicular = bot.enemy.bearing + 90;
        robot.turnRight(perpendicular);
        robot.ahead(100);
    }
}