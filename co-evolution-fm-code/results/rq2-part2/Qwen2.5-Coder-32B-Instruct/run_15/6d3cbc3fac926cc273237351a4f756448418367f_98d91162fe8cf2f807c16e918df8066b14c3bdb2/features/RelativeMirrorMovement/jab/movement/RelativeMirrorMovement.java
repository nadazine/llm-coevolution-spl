package jab.movement;
import robocode.AdvancedRobot;
class RelativeMirrorMovement {
    private AdvancedRobot robot;

    public RelativeMirrorMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnGunRight(robot.getHeading() - robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(50);
        robot.execute();
    }
}