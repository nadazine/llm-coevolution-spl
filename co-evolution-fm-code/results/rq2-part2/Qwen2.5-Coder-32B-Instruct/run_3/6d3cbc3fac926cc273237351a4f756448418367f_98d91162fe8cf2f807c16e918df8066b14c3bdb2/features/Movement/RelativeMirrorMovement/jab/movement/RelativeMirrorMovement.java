package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class RelativeMirrorMovement extends Movement {
    private double lastBearing;

    public RelativeMirrorMovement(Module bot) {
        super(bot);
        lastBearing = 0;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        double angleDiff = e.getBearingRadians() - lastBearing;
        robot.setTurnRightRadians(robot.getHeadingRadians() - e.getBearingRadians() - angleDiff);
        robot.setAhead(e.getDistance());
        lastBearing = e.getBearingRadians();
    }
}