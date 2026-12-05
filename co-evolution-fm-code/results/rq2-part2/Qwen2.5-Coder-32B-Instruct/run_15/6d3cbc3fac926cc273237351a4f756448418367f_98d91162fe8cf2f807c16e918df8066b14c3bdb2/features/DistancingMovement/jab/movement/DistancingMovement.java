package jab.movement;
import robocode.AdvancedRobot;
class DistancingMovement {
    private AdvancedRobot robot;

    public DistancingMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(90);
        robot.setAhead(100);
        robot.execute();
    }
}