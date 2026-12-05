package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class RelativeMirrorMovement extends Movement {
    public RelativeMirrorMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double mirrorAngle = bot.enemy.bearing + (180 - robot.getHeading());
        robot.turnRight(mirrorAngle);
        robot.ahead(100);
    }
}