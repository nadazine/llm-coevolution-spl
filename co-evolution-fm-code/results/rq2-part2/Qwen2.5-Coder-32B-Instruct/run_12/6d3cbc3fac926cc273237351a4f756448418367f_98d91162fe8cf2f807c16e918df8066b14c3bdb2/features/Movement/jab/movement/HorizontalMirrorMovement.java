package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class HorizontalMirrorMovement extends BaseMovement {
    public HorizontalMirrorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Horizontal mirroring of enemy actions
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            double mirrorX = 2 * robocode.util.Utils.getBattleFieldWidth() / 2 - bot.enemy.x;
            double angle = robocode.util.Utils.normalRelativeAngleDegrees(Math.toDegrees(Math.atan2(bot.enemy.y - robot.getY(), mirrorX - robot.getX())) - robot.getHeading());
            robot.setTurnRight(angle);
            robot.setAhead(100);
        }
    }
}