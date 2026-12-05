package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class AntiGravityMovement extends BaseMovement {
    public AntiGravityMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Anti-gravity movement away from enemies
        AdvancedRobot robot = bot.robot;
        double sumX = robot.getX();
        double sumY = robot.getY();
        int count = 1;
        for (BotInfo e : bot.botsInfo.values()) {
            if (!e.teammate) {
                sumX -= e.x;
                sumY -= e.y;
                count++;
            }
        }
        double centerX = sumX / count;
        double centerY = sumY / count;
        double angle = robocode.util.Utils.normalRelativeAngleDegrees(Math.toDegrees(Math.atan2(centerY - robot.getY(), centerX - robot.getX())) - robot.getHeading());
        robot.setTurnRight(angle);
        robot.setAhead(100);
    }
}