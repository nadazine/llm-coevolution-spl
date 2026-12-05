package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class LinearRammingMovement extends Movement {
    public LinearRammingMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        robot.turnRight(bot.enemy.bearing);
        robot.ahead(bot.enemy.distance);
    }
}