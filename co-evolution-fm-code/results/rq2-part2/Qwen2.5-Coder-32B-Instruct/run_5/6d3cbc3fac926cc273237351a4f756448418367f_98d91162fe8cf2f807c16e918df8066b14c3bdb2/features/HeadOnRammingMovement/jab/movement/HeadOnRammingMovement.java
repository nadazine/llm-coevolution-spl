package jab.movement;
import jab.module.BotInfo;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class HeadOnRammingMovement extends Movement {
    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        robot.turnGunRight(robot.getHeading() - robot.getGunHeading() + bot.enemy.bearing);
        robot.ahead(bot.enemy.distance);
    }
}