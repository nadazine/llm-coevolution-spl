package jab.movement;
import robocode.AdvancedRobot;
class HorizontalMirrorMovement {
    private AdvancedRobot robot;

    public HorizontalMirrorMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnGunRight(robot.getHeading() - robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(50);
        robot.execute();
    }
}