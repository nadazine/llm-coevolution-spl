package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class CornerMovement extends BaseMovement {
    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Movement to corners
        AdvancedRobot robot = bot.robot;
        double centerX = robocode.util.Utils.getBattleFieldWidth() / 2;
        double centerY = robocode.util.Utils.getBattleFieldHeight() / 2;
        double distance = Math.sqrt(Math.pow(robot.getX() - centerX, 2) + Math.pow(robot.getY() - centerY, 2));
        if (distance > 100) {
            robot.setTurnRight(Math.signum(robot.getX() - centerX) * 90);
            robot.setAhead(Math.signum(robot.getY() - centerY) * 100);
        } else {
            robot.setAhead(Math.random() > 0.5 ? 100 : -100);
        }
    }
}