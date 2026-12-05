package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.HitWallEvent;
import robocode.ScannedRobotEvent;

public class PerpendicularMirrorMovement extends Movement {
    public PerpendicularMirrorMovement(Module bot) {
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
        robot.setTurnRight(-e.getBearing());
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.turnRight(180);
        robot.ahead(100);
    }
}