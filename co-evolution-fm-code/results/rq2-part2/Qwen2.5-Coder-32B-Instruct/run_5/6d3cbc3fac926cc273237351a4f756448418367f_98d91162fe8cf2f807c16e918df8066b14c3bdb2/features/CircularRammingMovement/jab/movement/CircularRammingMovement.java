package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class CircularRammingMovement extends Movement {
    private double previousOffset = 0;
    public CircularRammingMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double angle = Math.toRadians(bot.enemy.bearing);
        double offset = Math.tan(angle);
        robot.turnRight(offset - previousOffset);
        previousOffset = offset;
        robot.ahead(bot.enemy.distance);
    }
}