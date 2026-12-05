package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class BasicWallsMovement extends BaseMovement {
    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Basic avoidance of walls logic
        AdvancedRobot robot = bot.robot;
        double wallBuffer = 100;
        if (robot.getX() < wallBuffer) robot.turnRight(90);
        if (robot.getY() < wallBuffer) robot.turnRight(90);
        if (robot.getX() > robocode.util.Utils.getBattleFieldWidth() - wallBuffer) robot.turnRight(90);
        if (robot.getY() > robocode.util.Utils.getBattleFieldHeight() - wallBuffer) robot.turnRight(90);
        robot.ahead(100);
    }
}