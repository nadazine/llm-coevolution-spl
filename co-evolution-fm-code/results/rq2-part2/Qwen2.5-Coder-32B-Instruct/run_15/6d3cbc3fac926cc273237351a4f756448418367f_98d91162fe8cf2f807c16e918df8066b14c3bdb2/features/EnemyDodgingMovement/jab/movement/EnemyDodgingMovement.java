package jab.movement;
import robocode.AdvancedRobot;
class EnemyDodgingMovement {
    private AdvancedRobot robot;

    public EnemyDodgingMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        double angle = Math.random() * 360;
        robot.setTurnRight(angle);
        robot.setAhead(100);
        robot.execute();
    }
}