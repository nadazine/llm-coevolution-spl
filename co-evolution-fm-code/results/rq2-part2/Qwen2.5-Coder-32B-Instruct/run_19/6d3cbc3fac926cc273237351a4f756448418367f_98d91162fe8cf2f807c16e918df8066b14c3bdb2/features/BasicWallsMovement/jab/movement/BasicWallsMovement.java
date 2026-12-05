package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;

public class BasicWallsMovement extends Movement {
    public BasicWallsMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setUpDateSensors();
        robot.ahead(100);
    }

    @Override
    public void onHitWall(HitWallEvent event) {
        AdvancedRobot robot = bot.robot;
        robot.back(50);
        robot.turnRight(90);
    }
}