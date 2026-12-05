package jab.movement;
import robocode.AdvancedRobot;
class LinearRammingMovement {
    private AdvancedRobot robot;

    public LinearRammingMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.setTurnLeft(-robot.getHeading() + robot.getHeadingRadians() / Math.PI * 180);
        robot.setAhead(100);
        robot.execute();
    }
}