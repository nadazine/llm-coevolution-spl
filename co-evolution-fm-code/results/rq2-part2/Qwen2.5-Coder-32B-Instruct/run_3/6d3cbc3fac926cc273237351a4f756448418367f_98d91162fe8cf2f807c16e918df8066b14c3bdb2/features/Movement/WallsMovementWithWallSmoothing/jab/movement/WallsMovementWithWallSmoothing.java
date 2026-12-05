package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class WallsMovementWithWallSmoothing extends Movement {

    public WallsMovementWithWallSmoothing(Module bot) {
        super(bot);
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
        robot.setTurnRight(90);
    }
}