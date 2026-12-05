package jab.movement;
import robocode.AdvancedRobot;
class AntiGravityMovement {
    private AdvancedRobot robot;

    public AntiGravityMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(90);
        robot.setAhead(100);
        robot.execute();
    }
}