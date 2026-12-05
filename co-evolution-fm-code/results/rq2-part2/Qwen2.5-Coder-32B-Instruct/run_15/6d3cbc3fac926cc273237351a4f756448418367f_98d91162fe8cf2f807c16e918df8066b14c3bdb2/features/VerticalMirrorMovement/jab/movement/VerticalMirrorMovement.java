package jab.movement;
import robocode.AdvancedRobot;
class VerticalMirrorMovement {
    private AdvancedRobot robot;

    public VerticalMirrorMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnGunRight(robot.getHeading() - robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(50);
        robot.execute();
    }
}