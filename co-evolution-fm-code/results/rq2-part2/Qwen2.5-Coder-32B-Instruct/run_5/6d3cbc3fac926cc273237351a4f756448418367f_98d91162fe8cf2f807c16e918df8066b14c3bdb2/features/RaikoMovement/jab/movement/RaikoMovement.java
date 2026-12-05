package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
public class RaikoMovement extends Movement {
    private double raikoAngle = 0;
    public RaikoMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        raikoAngle += 10;
        robot.turnRight(raikoAngle);
        robot.ahead(100);
    }
}