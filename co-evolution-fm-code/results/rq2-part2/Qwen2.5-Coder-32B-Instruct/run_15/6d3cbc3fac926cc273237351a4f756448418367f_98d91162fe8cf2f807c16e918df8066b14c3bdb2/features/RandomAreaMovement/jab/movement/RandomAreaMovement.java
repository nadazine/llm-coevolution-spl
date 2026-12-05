package jab.movement;
import robocode.AdvancedRobot;
class RandomAreaMovement {
    private AdvancedRobot robot;

    public RandomAreaMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        int x = (int) (Math.random() * 800);
        int y = (int) (Math.random() * 600);
        robot.setTurnGunRight(robot.angleTo(x, y));
        robot.setAhead(robot.distanceTo(x, y));
        robot.execute();
    }
}