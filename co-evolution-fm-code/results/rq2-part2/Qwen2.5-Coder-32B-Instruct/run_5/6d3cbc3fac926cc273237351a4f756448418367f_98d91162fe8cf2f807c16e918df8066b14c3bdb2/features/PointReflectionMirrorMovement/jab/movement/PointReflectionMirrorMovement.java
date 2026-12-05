package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class PointReflectionMirrorMovement extends Movement {
    public PointReflectionMirrorMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double pointReflect = bot.enemy.bearing + 180;
        robot.turnRight(pointReflect);
        robot.ahead(100);
    }
}