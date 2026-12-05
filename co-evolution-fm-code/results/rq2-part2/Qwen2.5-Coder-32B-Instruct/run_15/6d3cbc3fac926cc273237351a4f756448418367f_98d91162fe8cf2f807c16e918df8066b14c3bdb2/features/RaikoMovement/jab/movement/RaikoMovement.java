package jab.movement;
import robocode.AdvancedRobot;
class RaikoMovement {
    private AdvancedRobot robot;

    public RaikoMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(30);
        robot.setAhead(100);
        robot.execute();
    }
}