package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class VerticalMirrorMovement extends BaseMovement {
    public VerticalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Vertical mirroring of enemy actions
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double mirrorY = 2 * robocode.util.Utils.getBattleFieldHeight() / 2 - bot.enemy.y;
            double angle = robocode.util.Utils.normalRelativeAngleDegrees(Math.toDegrees(Math.atan2(mirrorY - robot.getY(), bot.enemy.x - robot.getX())) - robot.getHeading());
            robot.setTurnRight(angle);
            robot.setAhead(100);
        }
    }
}