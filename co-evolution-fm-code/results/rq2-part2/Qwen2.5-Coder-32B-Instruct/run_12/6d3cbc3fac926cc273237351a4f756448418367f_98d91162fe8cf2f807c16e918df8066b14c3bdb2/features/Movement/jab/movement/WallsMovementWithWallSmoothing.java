package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class WallsMovementWithWallSmoothing extends BaseMovement {
    public WallsMovementWithWallSmoothing(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Advanced avoidance of walls logic with smoothing
        AdvancedRobot robot = bot.robot;
        double wallBuffer = 100;
        double smoothFactor = 5;
        if (robot.getX() < wallBuffer) robot.turnRight(90 / smoothFactor);
        if (robot.getY() < wallBuffer) robot.turnRight(90 / smoothFactor);
        if (robot.getX() > robocode.util.Utils.getBattleFieldWidth() - wallBuffer) robot.turnRight(90 / smoothFactor);
        if (robot.getY() > robocode.util.Utils.getBattleFieldHeight() - wallBuffer) robot.turnRight(90 / smoothFactor);
        robot.ahead(100);
    }
}