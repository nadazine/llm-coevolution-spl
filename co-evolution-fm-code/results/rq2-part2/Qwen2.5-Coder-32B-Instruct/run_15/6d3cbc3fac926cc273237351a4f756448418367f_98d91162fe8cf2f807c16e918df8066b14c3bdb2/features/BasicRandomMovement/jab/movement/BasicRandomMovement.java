package jab.movement;
import robocode.AdvancedRobot;
class BasicRandomMovement {
    private AdvancedRobot robot;

    public BasicRandomMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(Math.random() * 360);
        robot.setAhead(100);
        robot.execute();
    }
}