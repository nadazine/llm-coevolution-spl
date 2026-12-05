package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitWallEvent;

public class MinimumRiskMovement extends Movement {
    public MinimumRiskMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.setTurnRight(e.getBearing() + 90);
        robot.setAhead(100);
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.turnRight(180);
        robot.ahead(100);
    }
}