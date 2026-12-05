package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class WallsMovementWithWallSmoothing extends Movement {
    public WallsMovementWithWallSmoothing(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double x = robot.getX();
        double y = robot.getY();
        if(x < 50 || x > (robot.getBattleFieldWidth() - 50)) {
            robot.setTurnRight(30);
        }
        if(y < 50 || y > (robot.getBattleFieldHeight() - 50)) {
            robot.setTurnLeft(30);
        }
        robot.ahead(100);
    }
}