package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.HitWallEvent;
import robocode.ScannedRobotEvent;

public class CornerMovement extends Movement {
    private int corner = 0;

    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        AdvancedRobot robot = bot.robot;
        corner += 1;
        if (corner >= 4) {
            corner = 0;
        }
        switch(corner) {
            case 0:
                robot.setTurnRight(90);
                robot.setAhead(100);
                break;
            case 1:
                robot.setTurnRight(90);
                robot.setAhead(100);
                break;
            case 2:
                robot.setTurnRight(90);
                robot.setAhead(100);
                break;
            case 3:
                robot.setTurnRight(90);
                robot.setAhead(100);
                break;
        }
    }
}