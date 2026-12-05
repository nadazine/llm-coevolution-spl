package jab.movement;
import robocode.AdvancedRobot;
class TimeBasedRandomMovement {
    private AdvancedRobot robot;

    public TimeBasedRandomMovement(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        long time = System.currentTimeMillis();
        robot.setTurnRight((time % 360));
        robot.setAhead(100);
        robot.execute();
    }
}