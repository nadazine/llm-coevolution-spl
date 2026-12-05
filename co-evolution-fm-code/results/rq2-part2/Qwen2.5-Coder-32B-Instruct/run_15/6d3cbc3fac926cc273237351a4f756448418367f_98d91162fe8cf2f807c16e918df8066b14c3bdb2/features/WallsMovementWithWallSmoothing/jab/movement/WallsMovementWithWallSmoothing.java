package jab.movement;
import robocode.AdvancedRobot;
import robocode.HitWallEvent;

class WallsMovementWithWallSmoothing {
    private AdvancedRobot robot;

    public WallsMovementWithWallSmoothing(AdvancedRobot robot) {
        this.robot = robot;
    }

    public void move() {
        robot.maxVelocity();
        robot.setAhead(100);
        robot.execute();
    }

    public void onHitWall(HitWallEvent event) {
        robot.setBack(50);
        robot.execute();
    }
}