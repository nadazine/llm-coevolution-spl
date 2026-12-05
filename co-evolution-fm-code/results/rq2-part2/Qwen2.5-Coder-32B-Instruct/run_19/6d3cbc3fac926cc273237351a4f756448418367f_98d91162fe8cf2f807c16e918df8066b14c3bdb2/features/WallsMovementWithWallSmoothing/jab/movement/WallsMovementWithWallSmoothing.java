package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;

public class WallsMovementWithWallSmoothing extends Movement {
    private double lastWallHitHeading;

    public WallsMovementWithWallSmoothing(Module bot) {
        super(bot);
        this.lastWallHitHeading = 0;
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.ahead(100);
    }

    @Override
    public void onHitWall(HitWallEvent event) {
        AdvancedRobot robot = bot.robot;
        if (lastWallHitHeading != robot.getHeading()) {
            robot.back(100);
            robot.turnRight(120);
            lastWallHitHeading = robot.getHeading();
        } else {
            robot.turnLeft(60);
        }
    }
}