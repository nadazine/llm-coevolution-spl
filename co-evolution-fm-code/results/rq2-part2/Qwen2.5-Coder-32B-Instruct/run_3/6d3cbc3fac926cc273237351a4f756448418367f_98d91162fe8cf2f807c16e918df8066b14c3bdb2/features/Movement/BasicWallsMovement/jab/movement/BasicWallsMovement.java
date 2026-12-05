package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;

public class BasicWallsMovement extends Movement {

    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
    }
}