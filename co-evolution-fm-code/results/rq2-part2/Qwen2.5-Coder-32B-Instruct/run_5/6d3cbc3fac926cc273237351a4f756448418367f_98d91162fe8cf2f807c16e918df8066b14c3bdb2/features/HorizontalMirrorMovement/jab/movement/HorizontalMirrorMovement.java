package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class HorizontalMirrorMovement extends Movement {
    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double horizontalMirror = bot.enemy.bearing - 180;
        robot.turnRight(horizontalMirror);
        robot.ahead(100);
    }
}