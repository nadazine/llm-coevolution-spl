package jab.movement;
import robocode.AdvancedRobot;
class BasicPerpendicularMovement {
    private AdvancedRobot robot;

    public BasicPerpendicularMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnGunRight(robot.getHeading() - robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(50);
        robot.execute();
    }
}