package jab.movement;
import robocode.AdvancedRobot;
class PointReflectionMirrorMovement {
    private AdvancedRobot robot;

    public PointReflectionMirrorMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnGunRight(robot.getHeading() - robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(50);
        robot.execute();
    }
}