package jab.movement;
import robocode.AdvancedRobot;
class HeadOnRammingMovement {
    private AdvancedRobot robot;

    public HeadOnRammingMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnRight(-robot.getHeading() + robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(100);
        robot.execute();
    }
}