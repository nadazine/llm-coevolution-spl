package jab.movement;
import robocode.AdvancedRobot;
class MinimumRiskMovement {
    private AdvancedRobot robot;

    public MinimumRiskMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(30);
        robot.setAhead(100);
        robot.execute();
    }
}