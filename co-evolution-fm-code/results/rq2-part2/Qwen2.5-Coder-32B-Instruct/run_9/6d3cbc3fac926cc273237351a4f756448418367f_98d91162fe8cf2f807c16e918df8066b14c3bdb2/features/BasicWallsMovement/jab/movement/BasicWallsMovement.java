package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicWallsMovement extends Movement {
    public BasicWallsMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double x = robot.getX();
        double y = robot.getY();
        if (x < robot.getBattleFieldWidth() / 2) {
            robot.setTurnRight(90);
        } else {
            robot.setTurnLeft(90);
        }
        robot.ahead(100);
    }
}