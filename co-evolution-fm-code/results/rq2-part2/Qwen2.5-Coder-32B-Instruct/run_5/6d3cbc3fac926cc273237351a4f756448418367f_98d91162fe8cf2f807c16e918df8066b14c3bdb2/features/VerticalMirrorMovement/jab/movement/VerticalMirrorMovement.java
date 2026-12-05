package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class VerticalMirrorMovement extends Movement {
    public VerticalMirrorMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double verticalMirror = bot.enemy.bearing + 90;
        robot.turnRight(verticalMirror);
        robot.ahead(100);
    }
}