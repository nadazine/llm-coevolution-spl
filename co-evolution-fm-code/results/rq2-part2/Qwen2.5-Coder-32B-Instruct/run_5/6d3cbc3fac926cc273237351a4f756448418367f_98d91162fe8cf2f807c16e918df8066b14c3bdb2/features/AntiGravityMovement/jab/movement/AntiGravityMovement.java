package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
public class AntiGravityMovement extends Movement {
    public AntiGravityMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        robot.turnRight(robot.getHeading() * -1);
        robot.ahead(100);
    }
}