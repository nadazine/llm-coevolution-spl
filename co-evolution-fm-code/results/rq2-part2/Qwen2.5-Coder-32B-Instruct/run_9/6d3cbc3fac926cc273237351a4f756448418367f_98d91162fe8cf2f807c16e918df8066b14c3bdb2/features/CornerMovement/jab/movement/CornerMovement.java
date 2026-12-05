package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class CornerMovement extends Movement {
    private int corner = 0;
    
    public CornerMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        double targetX = 0;
        double targetY = 0;
        switch(corner) {
            case 0: targetX = 50; targetY = 50; break;
            case 1: targetX = 50; targetY = robot.getBattleFieldHeight() - 50; break;
            case 2: targetX = robot.getBattleFieldWidth() - 50; targetY = robot.getBattleFieldHeight() - 50; break;
            case 3: targetX = robot.getBattleFieldWidth() - 50; targetY = 50; break;
        }
        double deltaX = targetX - robot.getX(), deltaY = targetY - robot.getY();
        double angle = Math.toDegrees(Math.atan2(deltaY, deltaX) - robot.getHeadingRadians());
        robot.setTurnRight(angle);
        robot.setAhead(Math.sqrt(deltaX * deltaX + deltaY * deltaY));
        if (Math.abs(deltaX) < 25 && Math.abs(deltaY) < 25) {
            corner = (corner + 1) % 4;
        }
    }
}