package jab.movement;
import robocode.AdvancedRobot;
class CircularRammingMovement {
    private AdvancedRobot robot;

    public CircularRammingMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setAhead(100);
        robot.setTurnLeft(90);
        robot.execute();
    }
}