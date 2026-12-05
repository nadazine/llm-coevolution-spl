package jab.movement;
import robocode.AdvancedRobot;
class ButterflyMovement {
    private AdvancedRobot robot;
    private int direction = 1;

    public ButterflyMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(30 * direction);
        robot.setAhead(100);
        robot.execute();
        direction *= -1;
    }
}