package jab.movement;
import robocode.AdvancedRobot;
class CornerMovement {
    private AdvancedRobot robot;
    int corner = 0;

    public CornerMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        if (corner == 0) {
            robot.setTurnRight(-90);
            robot.setAhead(100);
            corner = 1;
        } else if (corner == 1) {
            robot.setTurnLeft(-90);
            robot.setAhead(100);
            corner = 2;
        } else if (corner == 2) {
            robot.setTurnRight(-90);
            robot.setAhead(100);
            corner = 3;
        } else {
            robot.setTurnLeft(-90);
            robot.setAhead(100);
            corner = 0;
        }
        robot.execute();
    }
}