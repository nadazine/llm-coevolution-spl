package jab.movement;
import robocode.AdvancedRobot;
class StopAndGoMovement {
    private AdvancedRobot robot;

    public StopAndGoMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(90);
        robot.setAhead(100);
        robot.setBack(100);
        robot.execute();
    }
}